package com.ynpixel.Apiynpixel.services;

import com.ynpixel.Apiynpixel.Mappers.Mapper;
import com.ynpixel.Apiynpixel.dtos.DetalleVentaDTO;
import com.ynpixel.Apiynpixel.dtos.VentaDTO;
import com.ynpixel.Apiynpixel.model.DetalleVenta;
import com.ynpixel.Apiynpixel.model.Producto;
import com.ynpixel.Apiynpixel.model.Sucursal;
import com.ynpixel.Apiynpixel.model.Venta;
import com.ynpixel.Apiynpixel.repository.ProductoRepository;
import com.ynpixel.Apiynpixel.repository.SucursalRepository;
import com.ynpixel.Apiynpixel.repository.VentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    private final VentaRepository ventaRepository;
    private final SucursalRepository sucursalRepository;
    private final ProductoRepository productoRepository;

    public VentaService(VentaRepository ventaRepository,
                        SucursalRepository sucursalRepository,
                        ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.sucursalRepository = sucursalRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<VentaDTO> obtenerVentas() {
        return ventaRepository.findAll()
                .stream()
                .map(Mapper::toVentaDTO)
                .toList();
    }

    @Override
    public VentaDTO obtenerVentaPorId(Long id) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
        return Mapper.toVentaDTO(venta);
    }

    @Override
    @Transactional
    public VentaDTO crearVenta(VentaDTO ventaDTO) {

        // 1. Crear entidad Venta
        Venta venta = new Venta();
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());

        // 2. Asignar sucursal
        if (ventaDTO.getSucursalId() != null) {
            Sucursal sucursal = sucursalRepository.findById(ventaDTO.getSucursalId())
                    .orElseThrow(() -> new RuntimeException("Sucursal no encontrada con id: " + ventaDTO.getSucursalId()));
            venta.setSucursal(sucursal);
        }

        // 3. Procesar los detalles
        List<DetalleVenta> detalles = new ArrayList<>();
        double totalCalculado = 0.0;

        if (ventaDTO.getDetalles() != null && !ventaDTO.getDetalles().isEmpty()) {
            for (DetalleVentaDTO detalleDTO : ventaDTO.getDetalles()) {
                // Buscar producto
                Producto producto = productoRepository.findById(detalleDTO.getProductoId())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + detalleDTO.getProductoId()));

                // Crear detalle
                DetalleVenta detalle = new DetalleVenta();
                detalle.setProducto(producto);
                detalle.setCantidad(detalleDTO.getCantidad());
                // Usar el precio enviado o el del producto (elige el que prefieras)
                // En este ejemplo usamos el precio enviado para mantener consistencia con el JSON
                detalle.setPrecio(detalleDTO.getPrecio() != null ? detalleDTO.getPrecio() : producto.getPrecio());
                detalle.setVenta(venta);  // Asociación bidireccional

                detalles.add(detalle);
                totalCalculado += detalle.getPrecio() * detalle.getCantidad();
            }
        }

        venta.setDetalles(detalles);

        // 4. Calcular total (opcional: usar el enviado o el calculado)
        // Usamos el calculado para mayor integridad, pero podrías usar ventaDTO.getTotal()
        venta.setTotal(totalCalculado);

        // 5. Guardar la venta (los detalles se guardan en cascada)
        Venta guardada = ventaRepository.save(venta);

        return Mapper.toVentaDTO(guardada);
    }

    @Override
    @Transactional
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada con id: " + id));

        // Actualizar campos básicos
        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());

        // Actualizar sucursal
        if (ventaDTO.getSucursalId() != null) {
            Sucursal sucursal = sucursalRepository.findById(ventaDTO.getSucursalId())
                    .orElseThrow(() -> new RuntimeException("Sucursal no encontrada con id: " + ventaDTO.getSucursalId()));
            venta.setSucursal(sucursal);
        } else {
            venta.setSucursal(null);
        }

        // --- Actualizar detalles ---
        // Limpiar los detalles existentes (para reemplazar la lista completa)
        venta.getDetalles().clear();

        List<DetalleVenta> nuevosDetalles = new ArrayList<>();
        double totalCalculado = 0.0;

        if (ventaDTO.getDetalles() != null && !ventaDTO.getDetalles().isEmpty()) {
            for (DetalleVentaDTO detalleDTO : ventaDTO.getDetalles()) {
                Producto producto = productoRepository.findById(detalleDTO.getProductoId())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + detalleDTO.getProductoId()));

                DetalleVenta detalle = new DetalleVenta();
                detalle.setProducto(producto);
                detalle.setCantidad(detalleDTO.getCantidad());
                detalle.setPrecio(detalleDTO.getPrecio() != null ? detalleDTO.getPrecio() : producto.getPrecio());
                detalle.setVenta(venta);  // Asocia a la venta

                nuevosDetalles.add(detalle);
                totalCalculado += detalle.getPrecio() * detalle.getCantidad();
            }
        }

        // Agregar los nuevos detalles a la venta
        venta.getDetalles().addAll(nuevosDetalles);

        // Actualizar total (puedes usar el calculado o el enviado)
        venta.setTotal(totalCalculado);  // o ventaDTO.getTotal()

        Venta actualizada = ventaRepository.save(venta);
        return Mapper.toVentaDTO(actualizada);
    }

    @Override
    public void eliminarVenta(Long id) {
        if (!ventaRepository.existsById(id)) {
            throw new RuntimeException("Venta no encontrada con id: " + id);
        }
        ventaRepository.deleteById(id);
    }
}