package com.ynpixel.Apiynpixel.Controllers;

import com.ynpixel.Apiynpixel.dtos.ProductoDTO;
import com.ynpixel.Apiynpixel.services.IProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final IProductoService productoService;

    public ProductoController(IProductoService pservices) {
        this.productoService = pservices;
    }

    //  GET: listar todos
    @GetMapping
    public List<ProductoDTO> obtenerProductos() {
        return productoService.obtenerProductos();
    }

    // GET: obtener por ID
    @GetMapping("/{id}")
    public ProductoDTO obtenerProductoPorId(@PathVariable Long id) {
        return productoService.obtenerProductoPorId(id);
    }

    //  POST: crear
    @PostMapping
    public ProductoDTO crearProducto(@RequestBody ProductoDTO productoDTO) {
        return productoService.crearProducto(productoDTO);
    }

    //  PUT: actualizar
    @PutMapping("/{id}")
    public ProductoDTO actualizarProducto(@PathVariable Long id,
                                          @RequestBody ProductoDTO productoDTO) {
        return productoService.actualizarProducto(id, productoDTO);
    }

    //  DELETE: eliminar
    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }


}
