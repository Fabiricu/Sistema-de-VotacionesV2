package com.mobydigital.moby.repository;

import com.mobydigital.moby.model.PartidoPolitico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PartidoPoliticoRepository extends JpaRepository<PartidoPolitico, Long> {

    Optional<PartidoPolitico> findByNombre(String nombre);
    Optional<PartidoPolitico> findBySigla(String sigla);
    List<PartidoPolitico> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT COUNT(p) FROM PartidoPolitico p")
    Long countTotalPartidos();

    boolean existsByNombre(String nombre);
    boolean existsBySigla(String sigla);
}