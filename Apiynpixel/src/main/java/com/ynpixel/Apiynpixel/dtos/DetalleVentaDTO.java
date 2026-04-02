package com.ynpixel.Apiynpixel.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetalleVentaDTO {
    private Long id;
    private Long ventaId;
    private Long productoId;
    private Integer cantidad;
    private Double precio;
}