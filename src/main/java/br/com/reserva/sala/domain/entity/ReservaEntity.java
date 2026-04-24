package br.com.reserva.sala.domain.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "reservas",
        uniqueConstraints = @UniqueConstraint(columnNames = {"sala_id", "inicio", "fim"}))
public class ReservaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Sala é obrigatória")
    @Column(name = "sala_id", nullable = false)
    private String salaId;

    @NotBlank(message = "Usuário é obrigatório")
    @Column(name = "usuario_id", nullable = false)
    private String usuarioId;

    @NotNull(message = "Data de início é obrigatória")
    @Future(message = "Data de início deve ser no futuro")
    @Column(name = "inicio", nullable = false)
    private LocalDateTime inicio;

    @NotNull(message = "Data de fim é obrigatória")
    @Column(name = "fim", nullable = false)
    private LocalDateTime fim;

    // Método de negócio para verificar conflito
    public boolean conflitaCom(ReservaEntity outra) {
        if (!this.salaId.equals(outra.salaId)) {
            return false;
        }

        // Verifica sobreposição de horários
        boolean inicioDentro = this.inicio.isBefore(outra.fim) && this.inicio.isAfter(outra.inicio);
        boolean fimDentro = this.fim.isBefore(outra.fim) && this.fim.isAfter(outra.inicio);
        boolean contemOutra = this.inicio.isBefore(outra.inicio) && this.fim.isAfter(outra.fim);
        boolean estaContida = this.inicio.isAfter(outra.inicio) && this.fim.isBefore(outra.fim);
        boolean igualInicio = this.inicio.equals(outra.inicio);
        boolean igualFim = this.fim.equals(outra.fim);

        return inicioDentro || fimDentro || contemOutra || estaContida || igualInicio || igualFim;
    }
}
