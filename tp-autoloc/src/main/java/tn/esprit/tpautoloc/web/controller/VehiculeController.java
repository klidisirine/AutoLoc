package tn.esprit.tpautoloc.web.controller;

import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpautoloc.domain.Vehicule;
import tn.esprit.tpautoloc.domain.enums.StatutVehicule;
import tn.esprit.tpautoloc.service.IVehiculeService;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }
    @PutMapping("/{idVehicule}/affecter/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule,
                                     @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }
    @PutMapping("/{idVehicule}/equipements/{idEquipement}/affecter")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule,
                                       @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule,
                                          @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/recherche/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.parMarque(marque);
    }

    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> marqueContient(@RequestParam String texte) {
        return vehiculeService.marqueContient(texte);
    }

    @GetMapping("/recherche/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam BigDecimal tarif) {
        return vehiculeService.tarifSuperieur(tarif);
    }

    @GetMapping("/recherche/marque-statut")
    public List<Vehicule> parMarqueEtStatut(@RequestParam String marque,
                                            @RequestParam StatutVehicule statut) {
        return vehiculeService.parMarqueEtStatut(marque, statut);
    }

    @GetMapping("/recherche/disponibles-tries")
    public List<Vehicule> disponiblesTriesParTarif() {
        return vehiculeService.disponiblesTriesParTarif();
    }
}