package br.edu.kokin.dto;

import br.edu.kokin.enums.Species;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PetDTO {

    @NotBlank(message = "Pet's name cannot be null or empty")
    private String name;

    @NotBlank(message = "Specie's cannot be null or empty")
    private Species species;
}
