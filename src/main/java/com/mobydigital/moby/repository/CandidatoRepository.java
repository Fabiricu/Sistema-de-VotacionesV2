package com.mobydigital.moby.repository;

import com.mobydigital.moby.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CandidatoRepository extends JpaRepository<Candidato, Long> {

    List<Candidato> findByPartidoId(Long partidoId);
    Optional<Candidato> findByNombreCompleto(String nombreCompleto);
    List<Candidato> findByNombreCompletoContainingIgnoreCase(String nombreCompleto);

    @Query("SELECT COUNT(c) FROM Candidato c WHERE c.partido.id = :partidoId")
    Long countByPartidoId(Long partidoId);

    @Query("SELECT c FROM Candidato c ORDER BY c.partido.nombre, c.nombreCompleto")
    List<Candidato> findAllOrderByPartidoAndNombre();

    boolean existsByNombreCompleto(String nombreCompleto);
}