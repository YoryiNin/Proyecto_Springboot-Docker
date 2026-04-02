package com.ynpixel.Apiynpixel.Controllers;

import com.ynpixel.Apiynpixel.dtos.SucursalDTO;
import com.ynpixel.Apiynpixel.services.ISucursalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sucursal")
public class SucursalController {
    private final ISucursalService sucursalService;

    public SucursalController(ISucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    //  GET: listar todas
    @GetMapping
    public List<SucursalDTO> obtenerSucursales() {
        return sucursalService.obtenerSucursales();
    }

    //  GET: por ID
    @GetMapping("/{id}")
    public SucursalDTO obtenerSucursalPorId(@PathVariable Long id) {
        return sucursalService.obtenerSucursalPorId(id);
    }

    //  POST: crear
    @PostMapping
    public SucursalDTO crearSucursal(@RequestBody SucursalDTO sucursalDTO) {
        return sucursalService.crearSucursal(sucursalDTO);
    }

    //  PUT: actualizar
    @PutMapping("/{id}")
    public SucursalDTO actualizarSucursal(@PathVariable Long id,
                                          @RequestBody SucursalDTO sucursalDTO) {
        return sucursalService.actualizarSucursal(id, sucursalDTO);
    }

    //  DELETE: eliminar
    @DeleteMapping("/{id}")
    public void eliminarSucursal(@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
    }
}


