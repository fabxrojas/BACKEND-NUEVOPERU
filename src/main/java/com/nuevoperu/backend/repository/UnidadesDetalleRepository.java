package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.UnidadesDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnidadesDetalleRepository extends JpaRepository<UnidadesDetalle, Integer> {
    // Cambiado de Long a Integer
}