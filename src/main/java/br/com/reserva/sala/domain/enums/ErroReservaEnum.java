package br.com.reserva.sala.domain.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErroReservaEnum {

    DATA_INICIO_NO_PASSADO("A data de início não pode ser no passado"),
    DATA_FIM_ANTERIOR_INICIO("A data de fim deve ser posterior à data de início"),
    CONFLITO_HORARIO("Já existe uma reserva neste horário para esta sala"),
    SALA_NAO_ENCONTRADA("Sala não encontrada"),
    USUARIO_INVALIDO("Usuário inválido"),
    ERRO_GENERICO("Erro ao processar a reserva");

    private final String mensagem;


}