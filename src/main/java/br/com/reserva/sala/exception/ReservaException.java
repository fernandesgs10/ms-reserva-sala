package br.com.reserva.sala.exception;

import br.com.reserva.sala.domain.enums.ErroReservaEnum;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ReservaException extends RuntimeException {

    private final ErroReservaEnum erroReserva;




}