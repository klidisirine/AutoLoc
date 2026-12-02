package tn.esprit.tpautoloc.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
public record ClientRequestDto(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        @NotBlank(message = "Le prénom est obligatoire") String prenom,
        @Email(message = "Email invalide") String email,   // facultatif
        String telephone                                    // facultatif
) {}
