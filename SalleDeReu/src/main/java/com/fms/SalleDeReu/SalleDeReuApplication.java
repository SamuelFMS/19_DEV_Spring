package com.fms.SalleDeReu;

import com.fms.SalleDeReu.dao.ReservationRepository;
import com.fms.SalleDeReu.dao.SalleReunionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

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

	@Override
	public void run(String... args) throws Exception {
		
	}
}
