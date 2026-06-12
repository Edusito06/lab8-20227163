package com.gtics.lab8.repository;

import com.gtics.lab8.entity.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    Optional<Equipo> findByTag(String tag);

    boolean existsByNombre(String nombre);

    boolean existsByTag(String tag);

    boolean existsByNombreAndIdNot(String nombre, Long id);

    boolean existsByTagAndIdNot(String tag, Long id);
}
