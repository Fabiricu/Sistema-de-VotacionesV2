package com.mobydigital.moby.repository;

import com.mobydigital.moby.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VotoRepository extends JpaRepository<Voto, Long> {

    Long countByCandidatoId(Long candidatoId);
    Long countByCandidatoPartidoId(Long partidoId);

    @Query("SELECT v.candidato, COUNT(v) FROM Voto v GROUP BY v.candidato ORDER BY COUNT(v) DESC")
    List<Object[]> countVotosPorCandidato();

    @Query("SELECT v.candidato.partido, COUNT(v) FROM Voto v GROUP BY v.candidato.partido ORDER BY COUNT(v) DESC")
    List<Object[]> countVotosPorPartido();

    @Query("SELECT COUNT(v) FROM Voto v WHERE v.fechaEmision BETWEEN :startDate AND :endDate")
    Long countVotosEntreFechas(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT v FROM Voto v ORDER BY v.fechaEmision DESC")
    List<Voto> findAllOrderByFechaDesc();
}