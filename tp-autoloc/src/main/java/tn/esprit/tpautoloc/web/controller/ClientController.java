package tn.esprit.tpautoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.dto.ClientRequestDto;
import tn.esprit.tpautoloc.dto.ClientResponseDto;
import tn.esprit.tpautoloc.service.IClientService;

@RestController
@Tag(name = "Gestion de client")
@RequestMapping("/api/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @Operation(description = "lister clients")
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    @Operation(description = "ajouter client (DTO)")
    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouter(@Valid @RequestBody ClientRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.ajouter(dto));
    }

    @Operation(description = "consulter un client (DTO)")
    @GetMapping("/{id}")
    public ClientResponseDto consulter(@PathVariable Long id) {
        return clientService.consulter(id);
    }

    @Operation(description = "modifier clients")
    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody Client client) {
        return clientService.update(id, client);
    }

    @Operation(description = "supprimer client")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        clientService.deleteById(id);
    }
}