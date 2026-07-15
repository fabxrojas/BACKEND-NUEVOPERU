package com.nuevoperu.backend.repository;

import com.nuevoperu.backend.model.OrdenCompra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Integer> {
    Optional<OrdenCompra> findByCodigoOrden(String codigoOrden);
    Optional<OrdenCompra> findByTokenPublico(String tokenPublico); 
}