package tn.esprit.tpautoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.tpautoloc.domain.Vehicule;
import tn.esprit.tpautoloc.domain.enums.StatutVehicule;

public interface IVehiculeService {

    Vehicule create(Vehicule entite);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule entite);

    void deleteById(Long id);
    // Affectation (@ManyToOne Vehicule -> Agence)
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    // Affectation / désaffectation (@ManyToMany Vehicule <-> Equipement)
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> parMarque(String marque);
    List<Vehicule> marqueContient(String texte);
    List<Vehicule> tarifSuperieur(BigDecimal tarif);
    List<Vehicule> parMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> disponiblesTriesParTarif();
}