package br.edu.kokin.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class ErrorResponseDTO {

    private String uriPath;

    private LocalDateTime errorTime;

    private String errorMessage;

    private Integer httpErrorStatus;

    private  LocalDateTime localDateTime;
}
