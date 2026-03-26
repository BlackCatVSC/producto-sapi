package com.duoc.producto_sapi.repository;

import com.duoc.producto_sapi.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository <Producto, Integer> { }
