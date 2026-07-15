package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.BajaInventario;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BajaInventarioRepository extends CrudRepository<BajaInventario, Integer> {
}