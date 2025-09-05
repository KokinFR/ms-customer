package br.edu.kokin.mapper;

import br.edu.kokin.domain.Pet;
import br.edu.kokin.dto.PetDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

import java.util.Set;

@Mapper(componentModel = "spring")
@Component
public interface PetMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customers", ignore = true)
    Set<Pet> dtoToEntity(Set<PetDTO> petDTO);

    Set<PetDTO> entityToDTO(Set<Pet> pets);

}
