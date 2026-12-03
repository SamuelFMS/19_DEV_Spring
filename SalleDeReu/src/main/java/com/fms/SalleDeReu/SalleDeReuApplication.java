package com.fms.SalleDeReu;

import com.fms.SalleDeReu.dao.ReservationRepository;
import com.fms.SalleDeReu.dao.SalleReunionRepository;
import com.fms.SalleDeReu.entities.SalleReunion;
import com.fms.SalleDeReu.utils.InputUtils;
import com.fms.SalleDeReu.utils.ListUtils;
import com.fms.SalleDeReu.utils.forms.EntierRowType;
import com.fms.SalleDeReu.utils.forms.Form;
import com.fms.SalleDeReu.utils.forms.ListRowType;
import com.fms.SalleDeReu.utils.forms.TextRowType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.text.html.parser.Entity;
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
		List<SalleReunion> salleReunions = salleReunionRepository.findAll();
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
		SalleReunion salleReunion = salleReunionRepository.findById((long) idSalle).orElse(null);
		if(salleReunion != null) {
			System.out.println(salleReunion);
			System.out.println("Etes vous sur de vouloir supprimer la salle ?");
			if(InputUtils.readBoolean(scanner)) {
				salleReunionRepository.delete(salleReunion);
			}
		}
	}

	public void modifierUneSalleReunion(Scanner scanner) {
		List<SalleReunion> salleReunions = salleReunionRepository.findAll();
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
		SalleReunion salleReunion = salleReunionRepository.findById((long) idSalle).orElse(null);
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

	public void reserverUneSalleReunion(Scanner scanner) {}

	public void supprimerUneReservation(Scanner scanner) {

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
			System.out.println("-- Autres --");
			System.out.println("6- Stop");
			int choix = InputUtils.readInteger(scanner,1, 6);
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
					continueProgram = false;
					break;

			}
		}


	}
}
