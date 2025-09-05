package br.edu.kokin.mapper;

import br.edu.kokin.domain.Customer;
import br.edu.kokin.dto.CustomerDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomerMapper {

    private PetMapper petMapper;
    private  ContactMapper contactMapper;

    public Customer dtoToEntity(CustomerDTO customerDTO) {
        var customer = new Customer();
        customer.setCpf(customerDTO.getCpf());
        customer.setName(customerDTO.getName());
        customer.setEmail(customerDTO.getEmail());
        customer.setActive(true);
        customer.setContact(contactMapper.dtoToEntity(customerDTO.getContactDTO()));
        customer.setPets(petMapper.dtoToEntity(customerDTO.getPetsDTO()));
        return customer;
    }
}