package br.com.reserva.sala.service;

import br.com.reserva.sala.domain.entity.ReservaEntity;
import br.com.reserva.sala.domain.enums.ErroReservaEnum;
import br.com.reserva.sala.exception.ReservaException;
import br.com.reserva.sala.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Transactional
    public boolean reservar(ReservaEntity reserva) {
        validarReserva(reserva);

        if (!estaDisponivel(reserva.getSalaId(), reserva.getInicio(), reserva.getFim())) {
            throw new ReservaException(ErroReservaEnum.CONFLITO_HORARIO);
        }

        reservaRepository.save(reserva);
        return true;
    }

    public boolean estaDisponivel(String salaId, LocalDateTime inicio, LocalDateTime fim) {
        validarDatas(inicio, fim);
        validarDataNoFuturo(inicio);

        return !reservaRepository.existsConflitoHorario(salaId, inicio, fim);
    }


    public List<ReservaEntity> listarReservasPorSala(String salaId) {
        if (salaId == null || salaId.isBlank()) {
            throw new IllegalArgumentException("SalaId não pode ser nulo ou vazio");
        }

        return reservaRepository.findBySalaIdOrderByInicioAsc(salaId);
    }

    private void validarReserva(ReservaEntity reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException("Reserva não pode ser nula");
        }

        if (reserva.getSalaId() == null || reserva.getSalaId().isBlank()) {
            throw new IllegalArgumentException("SalaId é obrigatório");
        }

        if (reserva.getUsuarioId() == null || reserva.getUsuarioId().isBlank()) {
            throw new IllegalArgumentException("UsuarioId é obrigatório");
        }

        validarDatas(reserva.getInicio(), reserva.getFim());
        validarDataNoFuturo(reserva.getInicio());
    }

    private void validarDatas(LocalDateTime inicio, LocalDateTime fim) {
        if (inicio == null || fim == null) {
            throw new IllegalArgumentException("Datas de início e fim são obrigatórias");
        }

        if (inicio.isEqual(fim) || inicio.isAfter(fim)) {
            throw new ReservaException(ErroReservaEnum.DATA_FIM_ANTERIOR_INICIO);
        }
    }

    private void validarDataNoFuturo(LocalDateTime inicio) {
        if (inicio.isBefore(LocalDateTime.now())) {
            throw new ReservaException(ErroReservaEnum.DATA_INICIO_NO_PASSADO);
        }
    }
}
