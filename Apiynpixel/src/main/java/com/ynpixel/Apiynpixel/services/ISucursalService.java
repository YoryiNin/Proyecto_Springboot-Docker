package com.ynpixel.Apiynpixel.services;

import java.util.List;
import com.ynpixel.Apiynpixel.dtos.SucursalDTO;



public interface ISucursalService {

    List<SucursalDTO> obtenerSucursales();

    SucursalDTO obtenerSucursalPorId(Long id);

    SucursalDTO crearSucursal(SucursalDTO sucursalDTO);

    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO);

    void eliminarSucursal(Long id);
}