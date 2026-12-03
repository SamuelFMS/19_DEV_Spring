package com.fms.SalleDeReu.dao;

import com.fms.SalleDeReu.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
