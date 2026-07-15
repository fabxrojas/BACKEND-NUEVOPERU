package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.EstadoOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadoOrdenRepository extends JpaRepository<EstadoOrden, Integer> {
    Optional<EstadoOrden> findByDescripcion(String descripcion);
}