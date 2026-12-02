package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.dto.ClientRequestDto;
import tn.esprit.tpautoloc.dto.ClientResponseDto;
public interface IClientService {

    Client create(Client entite);

    Client findById(Long id);

    List<Client> findAll();

    Client update(Long id, Client entite);

    void deleteById(Long id);
    ClientResponseDto ajouter(ClientRequestDto dto);
    ClientResponseDto consulter(Long id);
}