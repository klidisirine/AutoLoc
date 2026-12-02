package tn.esprit.tpautoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.dto.ReservationResponseDto;
import tn.esprit.tpautoloc.service.IReservationService;

@RestController
@Tag(name = "Gestion des réservations")
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @Operation(description = "consulter toutes les réservations (DTO)")
    @GetMapping
    public List<ReservationResponseDto> consulterToutes() {
        return reservationService.consulterToutes();
    }

    @Operation(description = "consulter les réservations d'un client (DTO)")
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> consulterParClient(@PathVariable Long idClient) {
        return reservationService.consulterParClient(idClient);
    }

    @GetMapping("/{id}")
    public Reservation findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
    @GetMapping("/debut-apres")
    public List<Reservation> debutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.debutApres(date);
    }
}