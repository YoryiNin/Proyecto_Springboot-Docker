package com.ynpixel.Apiynpixel.services;

import com.ynpixel.Apiynpixel.Mappers.Mapper;
import com.ynpixel.Apiynpixel.dtos.SucursalDTO;
import com.ynpixel.Apiynpixel.model.Sucursal;
import com.ynpixel.Apiynpixel.repository.SucursalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    @Override
    public List<SucursalDTO> obtenerSucursales() {
        return sucursalRepository.findAll()
                .stream()
                .map(Mapper::toSucursalDTO)
                .toList();
    }

    @Override
    public SucursalDTO obtenerSucursalPorId(Long id) {
        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        return Mapper.toSucursalDTO(sucursal);
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDTO) {

        Sucursal sucursal = new Sucursal();
        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        Sucursal guardada = sucursalRepository.save(sucursal);

        return Mapper.toSucursalDTO(guardada);
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {

        Sucursal sucursal = sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));

        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        Sucursal actualizada = sucursalRepository.save(sucursal);

        return Mapper.toSucursalDTO(actualizada);
    }

    @Override
    public void eliminarSucursal(Long id) {

        if (!sucursalRepository.existsById(id)) {
            throw new RuntimeException("Sucursal no encontrada");
        }

        sucursalRepository.deleteById(id);
    }
}