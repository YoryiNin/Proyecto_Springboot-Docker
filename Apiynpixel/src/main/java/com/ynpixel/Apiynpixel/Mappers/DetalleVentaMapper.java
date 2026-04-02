package com.ynpixel.Apiynpixel.Mappers;

import com.ynpixel.Apiynpixel.dtos.DetalleVentaDTO;
import com.ynpixel.Apiynpixel.model.DetalleVenta;

public class DetalleVentaMapper {

    public static DetalleVentaDTO toDetalleVentaDTO(DetalleVenta detalle) {
        if (detalle == null) return null;

        return DetalleVentaDTO.builder()
                .id(detalle.getId())
                .ventaId(detalle.getVenta() != null ? detalle.getVenta().getId() : null)
                .productoId(detalle.getProducto() != null ? detalle.getProducto().getId() : null)
                .cantidad(detalle.getCantidad())
                .precio(detalle.getPrecio())
                .build();
    }
}