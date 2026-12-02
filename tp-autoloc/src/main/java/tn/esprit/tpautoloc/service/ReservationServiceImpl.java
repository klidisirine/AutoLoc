package tn.esprit.tpautoloc.service;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;
import tn.esprit.tpautoloc.repository.IReservationRepository;
import tn.esprit.tpautoloc.dto.ReservationResponseDto;
import tn.esprit.tpautoloc.mapper.ReservationMapper;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;
    @Override
    public Reservation create(Reservation entite) {
        if (entite.getIdReservation() != null) {
            throw new IllegalArgumentException(
                    "Une nouvelle réservation ne doit pas avoir d'identifiant");
        }
        verifier(entite);
        return reservationRepository.save(entite);
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation update(Long id, Reservation entite) {
        verifier(entite);
        Reservation existant = findById(id);
        existant.setDateDebut(entite.getDateDebut());
        existant.setDateFin(entite.getDateFin());
        existant.setStatut(entite.getStatut());
        return reservationRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    private void verifier(Reservation entite) {
        if (entite.getDateDebut() != null && entite.getDateFin() != null
                && entite.getDateFin().isBefore(entite.getDateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin ne peut pas précéder la date de début");
        }
    }
    @Override
    public List<ReservationResponseDto> consulterToutes() {
        List<Reservation> reservations = reservationRepository.findAll();
        return reservationMapper.toResponseDtoList(reservations);
    }

    @Override
    public List<ReservationResponseDto> consulterParClient(Long idClient) {
        List<Reservation> reservations = reservationRepository.findByClientIdClient(idClient);
        return reservationMapper.toResponseDtoList(reservations);
    }
    @Override
    public List<Reservation> debutApres(LocalDate date) {  // implémentation
        return reservationRepository.findByDateDebutAfter(date);
    }
}