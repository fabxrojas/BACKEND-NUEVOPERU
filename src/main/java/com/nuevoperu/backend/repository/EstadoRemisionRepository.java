package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.EstadoRemision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadoRemisionRepository extends JpaRepository<EstadoRemision, Integer> {
    Optional<EstadoRemision> findByDescripcion(String descripcion);
}