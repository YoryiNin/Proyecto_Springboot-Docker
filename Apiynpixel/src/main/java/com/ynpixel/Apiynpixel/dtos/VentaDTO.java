package com.ynpixel.Apiynpixel.dtos;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VentaDTO {

    private Long id;
    private LocalDate fecha;
    private String estado;
    private Long sucursalId;
    private List<DetalleVentaDTO> detalles;
    private Double total;
}