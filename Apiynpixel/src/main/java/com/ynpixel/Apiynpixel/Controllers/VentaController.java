package com.ynpixel.Apiynpixel.Controllers;

import com.ynpixel.Apiynpixel.dtos.VentaDTO;
import com.ynpixel.Apiynpixel.services.IVentaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Ventas")
public class VentaController {
    private final IVentaService ventaService;

    public VentaController(IVentaService ventaService) {
        this.ventaService = ventaService;
    }

    //  GET: listar todas
    @GetMapping
    public List<VentaDTO> obtenerVentas() {
        return ventaService.obtenerVentas();
    }

    //  GET: por ID
    @GetMapping("/{id}")
    public VentaDTO obtenerVentaPorId(@PathVariable Long id) {
        return ventaService.obtenerVentaPorId(id);
    }

    //  POST: crear
    @PostMapping
    public VentaDTO crearVenta(@RequestBody VentaDTO ventaDTO) {
        return ventaService.crearVenta(ventaDTO);
    }

    //  PUT: actualizar
    @PutMapping("/{id}")
    public VentaDTO actualizarVenta(@PathVariable Long id,
                                    @RequestBody VentaDTO ventaDTO) {
        return ventaService.actualizarVenta(id, ventaDTO);
    }

    //  DELETE: eliminar
    @DeleteMapping("/{id}")
    public void eliminarVenta(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
    }
}
