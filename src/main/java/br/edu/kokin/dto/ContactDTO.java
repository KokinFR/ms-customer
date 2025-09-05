package br.edu.kokin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ContactDTO {

    @NotBlank(message = "Phone cannot be null or empty")
    @Size(min = 11, max = 11)
    private String phoneNumber;

    private String phone;
}
