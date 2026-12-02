package tn.esprit.tpautoloc.dto;

import java.time.LocalDate;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;

public record ReservationResponseDto(
        Long id,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        String clientNom,
        String clientPrenom,
        String vehiculeMarque,
        String vehiculeModele,
        String vehiculeImmatriculation
) {}