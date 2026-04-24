package br.com.reserva.sala.repository;

import br.com.reserva.sala.domain.entity.ReservaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<ReservaEntity, Long> {

    // Buscar reservas por sala
    List<ReservaEntity> findBySalaIdOrderByInicioAsc(String salaId);

    // Verificar se existe conflito de horário na sala
    @Query("SELECT COUNT(r) > 0 FROM ReservaEntity r " +
            "WHERE r.salaId = :salaId " +
            "AND ((r.inicio BETWEEN :inicio AND :fim) " +
            "OR (r.fim BETWEEN :inicio AND :fim) " +
            "OR (r.inicio <= :inicio AND r.fim >= :fim))")
    boolean existsConflitoHorario(@Param("salaId") String salaId,
                                  @Param("inicio") LocalDateTime inicio,
                                  @Param("fim") LocalDateTime fim);
}
