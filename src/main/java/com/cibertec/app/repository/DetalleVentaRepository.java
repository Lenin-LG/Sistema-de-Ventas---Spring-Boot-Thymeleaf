package com.cibertec.app.repository;

import com.cibertec.app.entity.DetalleVenta;
import com.cibertec.app.entity.DetalleVentaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, DetalleVentaId> {}
