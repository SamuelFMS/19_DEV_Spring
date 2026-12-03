package com.fms.SalleDeReu;

import com.fms.SalleDeReu.dao.ReservationRepository;
import com.fms.SalleDeReu.dao.SalleReunionRepository;
import com.fms.SalleDeReu.entities.Reservation;
import com.fms.SalleDeReu.entities.SalleReunion;
import com.fms.SalleDeReu.utils.InputUtils;
import com.fms.SalleDeReu.utils.ListUtils;
import com.fms.SalleDeReu.utils.forms.EntierRowType;
import com.fms.SalleDeReu.utils.forms.Form;
import com.fms.SalleDeReu.utils.forms.ListRowType;
import com.fms.SalleDeReu.utils.forms.LocalDateRowType;
import com.fms.SalleDeReu.utils.forms.LocalTimeRowType;
import com.fms.SalleDeReu.utils.forms.TextRowType;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

@SpringBootApplication
public class SalleDeReuApplication implements CommandLineRunner {
	private final ReservationRepository reservationRepository;
	private final SalleReunionRepository salleReunionRepository;

	public SalleDeReuApplication(ReservationRepository reservationRepository, SalleReunionRepository salleReunionRepository) {
		this.reservationRepository = reservationRepository;
		this.salleReunionRepository = salleReunionRepository;
	}
	public static void main(String[] args) {
		SpringApplication.run(SalleDeReuApplication.class, args);
	}

	public void creerUneSalleReunion(Scanner scanner) {
		Form form = new Form(new TextRowType("nom salle","Nom de la salle a créer ?"),
				new EntierRowType("Capaciter", "Quel sera la capacité de la salle ?", 1, 2000));
		Map<String, Object> resultForm = form.create(scanner);
		SalleReunion newSalleReunion = new SalleReunion(0, (String) resultForm.get("nom salle"), (int) resultForm.get("Capaciter"), null);
		System.out.println(newSalleReunion);
		System.out.println("Etes vous sur de vouloir enregistrer cette salle");
		if(InputUtils.readBoolean(scanner)) {
			salleReunionRepository.save(newSalleReunion);
		}
	}


	public void supprimerUneSalleReunion(Scanner scanner) {
		SalleReunion salleReunion = getSalleReunion(scanner, salleReunionRepository.findAll());
		if(salleReunion != null) {
			System.out.println(salleReunion);
			System.out.println("Etes vous sur de vouloir supprimer la salle ?");
			if(InputUtils.readBoolean(scanner)) {
				List<Reservation> listReservation = reservationRepository.findBySalleReunion(salleReunion);
				if(!listReservation.isEmpty()) {
					System.out.println("Impossible de supprimer cette salle, il contient des réservations");

				} else{
					salleReunionRepository.delete(salleReunion);
				}
			}
		}
	}

	public void modifierUneSalleReunion(Scanner scanner) {
		SalleReunion salleReunion = getSalleReunion(scanner, salleReunionRepository.findAll());
		if(salleReunion != null) {
			Form editionForm = new Form(new TextRowType("Nom de la salle", "Nouveau nom de la salle", salleReunion.getName()),
					new EntierRowType("Capaciter", "Nouvelle capacité? ", salleReunion.getCapacity(), 1, 2000));
			Map<String, Object> resultEditionForm = editionForm.edit(scanner);
			if(!resultEditionForm.isEmpty()) {
				for(Map.Entry<String, Object> el:resultEditionForm.entrySet()) {
					switch(el.getKey()) {
						case "Nom de la salle":
							salleReunion.setName((String) el.getValue());
							break;
						case "Capaciter":
							salleReunion.setCapacity((Integer) el.getValue());
							break;
					}
				}
				salleReunionRepository.save(salleReunion);
			}
		}
	}

	private @Nullable SalleReunion getSalleReunion(Scanner scanner, List<SalleReunion> salleReunions) {
		Map<Integer,String> mapSalle = ListUtils.convertListToMap(salleReunions,
				salle -> {
					return Math.toIntExact(salle.getId());
				},
				SalleReunion::getName
		);
		mapSalle.put(0, "Aucune");
		Form choixSalle = new Form(new ListRowType("id_salle", "Choisissez une salle id ? ", mapSalle
		));
		int idSalle = (int)choixSalle.create(scanner).get("id_salle");
		return salleReunionRepository.findById((long) idSalle).orElse(null);
	}

	public void reserverUneSalleReunion(Scanner scanner) {
		Form selectionDateForm = new Form(new LocalDateRowType("date", "Quel date souhaitez vous ?"),
				new LocalTimeRowType("heure d'arriver", "Quel heure souhaitez vous reservez ?"),
				new LocalTimeRowType("heure de fin", "Quel heure souhaitez vous terminez ?"));
		Map<String, Object> resultat = selectionDateForm.create(scanner);
		LocalDate selectionDate = (LocalDate) resultat.get("date");
		LocalTime selectionHeure = (LocalTime) resultat.get("heure d'arriver");
		LocalTime selectionHeureFin = (LocalTime) resultat.get("heure de fin");
		System.out.println(resultat);
		SalleReunion salleReunion = getSalleReunion(scanner, salleReunionRepository.findAvailableRooms(selectionDate, selectionHeure, selectionHeureFin));
		if(salleReunion != null) {
			Reservation newReservation = new Reservation(0,selectionDate, selectionHeure, selectionHeureFin,salleReunion);
			System.out.println(newReservation);
			System.out.println("Souhaitez vous confirmer cette reservation ?");
			if(InputUtils.readBoolean(scanner)) {
				reservationRepository.save(newReservation);
			}
		}
	}

	public void supprimerUneReservation(Scanner scanner) {
		List<Reservation> mesReservations = reservationRepository.findAll();
		Map<Integer, String> mapReservations = ListUtils.convertListToMap(mesReservations, maReservation -> Math.toIntExact(maReservation.getId()), Reservation::toString);
		Form formChooseReservation = new Form(new ListRowType("reservation", "Quelle reservation souhaitez vous supprimer (ID)", mapReservations));
		int idReservation = (int) formChooseReservation.create(scanner).get("reservation");
		Reservation reservationToDelete =   reservationRepository.findById((long) idReservation).orElse(null);
		if(reservationToDelete != null) {
			System.out.println(reservationToDelete);
			System.out.println("Etes vous sur de vouloir supprimer ?");
			if(InputUtils.readBoolean(scanner)) {
				reservationRepository.delete(reservationToDelete);
			}
		}
	}

	public void afficherLesReservationsParSalleDeReunion(Scanner scanner){
		SalleReunion salleReunion = getSalleReunion(scanner, salleReunionRepository.findAll());
		if(salleReunion != null) {
			List<Reservation> maListeReservation = reservationRepository.findBySalleReunion(salleReunion);
			for(Reservation reservation : maListeReservation) {
				System.out.println(reservation);
			}
		}
	}

	public void afficherLesCreneauxParDate(Scanner scanner) {
		Form dateForm = new Form(new LocalDateRowType("date", "Pour quelle date souhaitez vous, voir les reservations ?"));
		LocalDate localDate = (LocalDate) dateForm.create(scanner).get("date");
		List<Reservation> maListeReservation = reservationRepository.findByDate(localDate);
		for(Reservation reservation : maListeReservation) {
			System.out.println(reservation);
		}
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner scanner = new Scanner(System.in);
		boolean continueProgram = true;

		/*salleReunionRepository.save(new SalleReunion(0,"Cap",8, null));
		salleReunionRepository.save(new SalleReunion(0,"Boussolle",24, null));*/

		while (continueProgram) {
			System.out.println("-- Gestion de Salle --");
			System.out.println("1- Creer une Salle de Reunion");
			System.out.println("2- Supprimer une Salle de Reunion");
			System.out.println("3- Modification Salle de Reunion");
			System.out.println("-- Gestion de Réunion --");
			System.out.println("4- Réserver une salle de Reunion");
			System.out.println("5- Supprimer une réservation");
			System.out.println("6- Afficher les reservations par Salle de Reunion");
			System.out.println("7- Afficher les reservations par date");
			System.out.println("-- Autres --");
			System.out.println("8- Stop");
			int choix = InputUtils.readInteger(scanner,1, 8);
			switch (choix) {
				case 1:
					creerUneSalleReunion(scanner);
					break;
				case 2:
					supprimerUneSalleReunion(scanner);
					break;
				case 3:
					modifierUneSalleReunion(scanner);
					break;
				case 4:
					reserverUneSalleReunion(scanner);
					break;
				case 5:
					supprimerUneReservation(scanner);
					break;
				case 6:
					afficherLesReservationsParSalleDeReunion(scanner);
					break;
				case 7:
					afficherLesCreneauxParDate(scanner);
					break;
				case 8:
					continueProgram = false;
					break;

			}
		}


	}
}
