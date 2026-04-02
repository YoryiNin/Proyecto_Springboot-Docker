package com.ynpixel.Apiynpixel.services;



import com.ynpixel.Apiynpixel.dtos.ProductoDTO;
import java.util.List;

public interface IProductoService {

    List<ProductoDTO> obtenerProductos();

    ProductoDTO obtenerProductoPorId(Long id);

    ProductoDTO crearProducto(ProductoDTO productoDTO);

    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO);

    void eliminarProducto(Long id);
}