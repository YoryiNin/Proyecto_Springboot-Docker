package com.ynpixel.Apiynpixel.services;

import com.ynpixel.Apiynpixel.dtos.VentaDTO;

import java.util.List;

public interface IVentaService {

    List<VentaDTO> obtenerVentas();

    VentaDTO obtenerVentaPorId(Long id);

    VentaDTO crearVenta(VentaDTO ventaDTO);

    VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO);

    void eliminarVenta(Long id);
}