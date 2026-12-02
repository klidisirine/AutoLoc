package tn.esprit.tpautoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.dto.ClientRequestDto;
import tn.esprit.tpautoloc.dto.ClientResponseDto;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;
import tn.esprit.tpautoloc.mapper.ClientMapper;
import tn.esprit.tpautoloc.repository.IClientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private final IClientRepository clientRepository;
    private final ClientMapper clientMapper;


    @Override
    public Client create(Client entite) {
        if (entite.getIdClient() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau client ne doit pas avoir d'identifiant");
        }
        verifier(entite);
        return clientRepository.save(entite);
    }

    @Override
    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client update(Long id, Client entite) {
        verifier(entite);
        Client existant = findById(id);
        existant.setNom(entite.getNom());
        existant.setPrenom(entite.getPrenom());
        existant.setEmail(entite.getEmail());
        existant.setTelephone(entite.getTelephone());
        existant.setNumPermis(entite.getNumPermis());
        existant.setDateInscription(entite.getDateInscription());
        return clientRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client", id);
        }
        clientRepository.deleteById(id);
    }

    private void verifier(Client entite) {
        if (entite.getNom() == null || entite.getNom().isBlank()
                || entite.getPrenom() == null || entite.getPrenom().isBlank()
                || entite.getEmail() == null || entite.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom, le prénom et l'e-mail du client sont obligatoires");
        }
    }
    @Override
    public ClientResponseDto ajouter(ClientRequestDto dto) {
        // Étape 1 : convertir le DTO en entité
        Client client = clientMapper.toEntity(dto);

        // Étape 2 : enregistrer l'entité en base de données
        Client clientSauvegarde = clientRepository.save(client);

        // Étape 3 : convertir l'entité sauvegardée en DTO de réponse
        ClientResponseDto reponse = clientMapper.toResponseDto(clientSauvegarde);

        // Étape 4 : retourner la réponse
        return reponse;
    }
    @Override
    public ClientResponseDto consulter(Long id) {
        return clientRepository.findById(id)
                .map(clientMapper::toResponseDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client introuvable : " + id));
    }
}