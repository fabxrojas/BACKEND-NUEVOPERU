package com.nuevoperu.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nuevoperu.backend.model.Establecimiento;

@Repository 
public interface EstablecimientoRepository extends JpaRepository<Establecimiento, Integer> {
}