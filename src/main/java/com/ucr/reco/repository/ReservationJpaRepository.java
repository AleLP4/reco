package com.ucr.reco.repository;

import com.ucr.reco.model.Reservation;
import com.ucr.reco.model.dto.ReservationDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationJpaRepository extends JpaRepository<Reservation, Integer> {

    Reservation save(ReservationDTO reservation);

    List<Reservation> findAll();

    Reservation getById(Integer id);


}
