package br.com.reserva.sala.domain.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaRequestDTO {

    @NotBlank(message = "Sala é obrigatória")
    private String salaId;

    @NotBlank(message = "Usuário é obrigatório")
    private String usuarioId;

    @NotNull(message = "Data de início é obrigatória")
    @Future(message = "Data de início deve ser no futuro")
    private LocalDateTime inicio;

    @NotNull(message = "Data de fim é obrigatória")
    private LocalDateTime fim;



}
