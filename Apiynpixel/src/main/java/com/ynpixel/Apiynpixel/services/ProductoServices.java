package com.ynpixel.Apiynpixel.services;

import com.ynpixel.Apiynpixel.Mappers.Mapper;
import com.ynpixel.Apiynpixel.dtos.ProductoDTO;
import com.ynpixel.Apiynpixel.model.Producto;
import com.ynpixel.Apiynpixel.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServices implements IProductoService {

    private final ProductoRepository productoRepository;

    public ProductoServices(ProductoRepository rp) {
        this.productoRepository = rp;
    }

    // 🔥 GET ALL
    @Override
    public List<ProductoDTO> obtenerProductos() {
        return productoRepository.findAll()
                .stream()
                .map(Mapper::toProductoDTO)
                .toList();
    }

    // 🔥 GET BY ID
    @Override
    public ProductoDTO obtenerProductoPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        return Mapper.toProductoDTO(producto);
    }

    // 🔥 CREATE
    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {

        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setCantidad(productoDTO.getCantidad()); // ✅ IMPORTANTE

        Producto guardado = productoRepository.save(producto);

        return Mapper.toProductoDTO(guardado);
    }

    // 🔥 UPDATE
    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setCantidad(productoDTO.getCantidad()); // ✅ IMPORTANTE

        Producto actualizado = productoRepository.save(producto);

        return Mapper.toProductoDTO(actualizado);
    }

    // 🔥 DELETE
    @Override
    public void eliminarProducto(Long id) {

        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado");
        }

        productoRepository.deleteById(id);
    }
}