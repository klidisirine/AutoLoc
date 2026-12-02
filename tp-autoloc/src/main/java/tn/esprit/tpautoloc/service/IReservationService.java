package tn.esprit.tpautoloc.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.dto.ReservationResponseDto;


public interface IReservationService {

    Reservation create(Reservation entite);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation entite);

    void deleteById(Long id);

    List<ReservationResponseDto> consulterToutes();

    List<ReservationResponseDto> consulterParClient(Long idClient);
    List<Reservation> debutApres(LocalDate date);          // interface

}