package com.fms.SalleDeReu.dao;

import com.fms.SalleDeReu.entities.Reservation;
import com.fms.SalleDeReu.entities.SalleReunion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    public List<Reservation> findBySalleReunion(SalleReunion salleReunion);
    public List<Reservation> findByDate(LocalDate date);
}
