package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.DetalleGuia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleGuiaRepository extends JpaRepository<DetalleGuia, Integer> {
}