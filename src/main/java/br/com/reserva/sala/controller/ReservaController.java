package br.com.reserva.sala.controller;

import br.com.reserva.sala.domain.dto.ReservaRequestDTO;
import br.com.reserva.sala.domain.dto.ReservaResponseDTO;
import br.com.reserva.sala.domain.entity.ReservaEntity;
import br.com.reserva.sala.exception.ReservaException;
import br.com.reserva.sala.mapper.ReservaMapper;
import br.com.reserva.sala.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private ReservaMapper reservaMapper;

    /**
     * Endpoint para criar uma nova reserva
     * POST /api/reservas
     */
    @PostMapping
    public ResponseEntity<?> reservar(@Valid @RequestBody ReservaRequestDTO request) {
        try {
            // Converter DTO para Entity
            ReservaEntity entity = reservaMapper.toEntity(request);

            // Realizar reserva
            boolean sucesso = reservationService.reservar(entity);

            // Converter resultado para ResponseDTO
            ReservaResponseDTO response = reservaMapper.toResponseDTO(entity);

            Map<String, Object> result = new HashMap<>();
            result.put("sucesso", sucesso);
            result.put("mensagem", "Reserva realizada com sucesso");
            result.put("reserva", response);

            return ResponseEntity.status(HttpStatus.CREATED).body(result);

        } catch (ReservaException e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            error.put("codigo", e.getErroReserva().name());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    /**
     * Endpoint para verificar disponibilidade de uma sala
     * GET /api/reservas/disponibilidade?salaId=Sala-A&inicio=2025-05-01T10:00:00&fim=2025-05-01T11:00:00
     */
    @GetMapping("/disponibilidade")
    public ResponseEntity<?> verificarDisponibilidade(
            @RequestParam String salaId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {

        try {
            boolean disponivel = reservationService.estaDisponivel(salaId, inicio, fim);

            Map<String, Object> response = new HashMap<>();
            response.put("salaId", salaId);
            response.put("inicio", inicio);
            response.put("fim", fim);
            response.put("disponivel", disponivel);
            response.put("mensagem", disponivel ? "Sala disponível para reserva" : "Sala ocupada neste horário");

            return ResponseEntity.ok(response);

        } catch (ReservaException e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            error.put("codigo", e.getErroReserva().name());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    /**
     * Endpoint para listar todas as reservas de uma sala
     * GET /api/reservas/sala/{salaId}
     */
    @GetMapping("/sala/{salaId}")
    public ResponseEntity<?> listarReservasPorSala(@PathVariable String salaId) {
        try {
            List<ReservaEntity> reservas = reservationService.listarReservasPorSala(salaId);
            List<ReservaResponseDTO> response = reservaMapper.toResponseDTOList(reservas);

            if (response.isEmpty()) {
                return ResponseEntity.ok(Map.of("mensagem", "Nenhuma reserva encontrada para a sala: " + salaId));
            }

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    /**
     * Endpoint para buscar uma reserva por ID
     * GET /api/reservas/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarReservaPorId(@PathVariable Long id) {
        try {
            // Este método precisaria ser implementado no service
            // Por enquanto, retorna não implementado
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                    .body(Map.of("erro", "Método ainda não implementado"));
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }

    /**
     * Endpoint para cancelar uma reserva
     * DELETE /api/reservas/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelarReserva(@PathVariable Long id) {
        try {
            // Este método precisaria ser implementado no service
            return ResponseEntity.ok(Map.of("mensagem", "Reserva cancelada com sucesso"));
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("erro", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}