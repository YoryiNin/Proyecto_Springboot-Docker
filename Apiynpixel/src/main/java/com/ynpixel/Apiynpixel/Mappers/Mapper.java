package com.ynpixel.Apiynpixel.Mappers;

import com.ynpixel.Apiynpixel.dtos.ProductoDTO;
import com.ynpixel.Apiynpixel.dtos.SucursalDTO;
import com.ynpixel.Apiynpixel.dtos.VentaDTO;
import com.ynpixel.Apiynpixel.model.Producto;
import com.ynpixel.Apiynpixel.model.Sucursal;
import com.ynpixel.Apiynpixel.model.Venta;

public class Mapper {

    // 🔥 Producto → DTO
    public static ProductoDTO toProductoDTO(Producto producto) {

        if (producto == null) return null;

        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .cantidad(producto.getCantidad()) // ✅ FIX AQUÍ
                .build();
    }

    // 🔥 Sucursal → DTO
    public static SucursalDTO toSucursalDTO(Sucursal sucursal) {
        if (sucursal == null) return null;

        return SucursalDTO.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();
    }

    // 🔥 Venta → DTO
    public static VentaDTO toVentaDTO(Venta venta) {

        if (venta == null) return null;

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .sucursalId(
                        venta.getSucursal() != null ? venta.getSucursal().getId() : null
                )
                .detalles(
                        venta.getDetalles() != null
                                ? venta.getDetalles()
                                .stream()
                                .map(DetalleVentaMapper::toDetalleVentaDTO)
                                .toList()
                                : null
                )
                .total(venta.getTotal())
                .build();
    }
}