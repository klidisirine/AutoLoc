package tn.esprit.tpautoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.dto.ClientRequestDto;
import tn.esprit.tpautoloc.dto.ClientResponseDto;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(target = "nom", ignore = true)
    Client toEntity(ClientRequestDto dto);

    ClientResponseDto toResponseDto(Client client);
}