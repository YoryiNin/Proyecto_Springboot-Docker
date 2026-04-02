package com.ynpixel.Apiynpixel.repository;

import  com.ynpixel.Apiynpixel.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductoRepository extends JpaRepository<Producto,Long> {
}
