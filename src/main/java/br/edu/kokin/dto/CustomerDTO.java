package br.edu.kokin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.validator.constraints.br.CPF;

import java.util.Set;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {

    @NotBlank(message = "Customer name cannot be nul or empty")
    @Size(min = 2, max = 60, message = "O nome do cliente deve estar entre 2 e 60 caracteres.")
    private String name;

    @CPF(message = "CPF cannot not valid")
    private String cpf;

    @Email(message = "Email cannot not valid")
    private String email;

    private ContactDTO contactDTO;

    private Set<PetDTO> petsDTO;

    private boolean active;
}

