package br.com.reserva.sala.domain.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservaResponseDTO {

    private Long id;
    private String salaId;
    private String usuarioId;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String status;


}
