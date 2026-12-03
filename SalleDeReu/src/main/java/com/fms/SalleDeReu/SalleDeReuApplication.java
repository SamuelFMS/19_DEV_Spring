package com.fms.SalleDeReu;

import com.fms.SalleDeReu.dao.ReservationRepository;
import com.fms.SalleDeReu.dao.SalleReunionRepository;
import com.fms.SalleDeReu.entities.SalleReunion;
import com.fms.SalleDeReu.utils.InputUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

	}

	public void supprimerUneSalleReunion(Scanner scanner) {}

	public void modifierUneSalleReunion(Scanner scanner) {}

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
