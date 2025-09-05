package br.edu.kokin.mapper;

import br.edu.kokin.domain.Contact;
import br.edu.kokin.dto.ContactDTO;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;

import java.util.Set;

@Mapper(componentModel = "spring")
@Component
public interface ContactMapper {

    Contact dtoToEntity(ContactDTO contactDTO);

    ContactDTO entityToDTO(Contact contact);
}
