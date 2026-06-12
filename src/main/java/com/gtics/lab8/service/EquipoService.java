package com.gtics.lab8.service;

import com.gtics.lab8.dto.EquipoRequestDto;
import com.gtics.lab8.dto.EquipoUpdateDto;
import com.gtics.lab8.entity.Equipo;
import com.gtics.lab8.exception.DuplicateResourceException;
import com.gtics.lab8.exception.ResourceNotFoundException;
import com.gtics.lab8.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    public Equipo crearEquipo(EquipoRequestDto dto) {
        if (equipoRepository.existsByNombre(dto.getNombre())) {
            throw new DuplicateResourceException("Ya existe un equipo con el nombre: " + dto.getNombre());
        }

        if (equipoRepository.existsByTag(dto.getTag().toUpperCase())) {
            throw new DuplicateResourceException("Ya existe un equipo con el tag: " + dto.getTag());
        }

        Equipo equipo = new Equipo();
        equipo.setNombre(dto.getNombre());
        equipo.setTag(dto.getTag().toUpperCase());
        equipo.setCapitan(dto.getCapitan());
        equipo.setCantidadJugadores(dto.getCantidadJugadores());
        equipo.setJuego(dto.getJuego());
        equipo.setPais(dto.getPais());
        equipo.setCorreo(dto.getCorreo());
        equipo.setTelefono(dto.getTelefono());
        equipo.setEstado(true); // Estado automáticamente Activo

        return equipoRepository.save(equipo);
    }

    public List<Equipo> listarEquipos() {
        return equipoRepository.findAll();
    }

    public Equipo obtenerPorTag(String tag) {
        return equipoRepository.findByTag(tag.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró un equipo con el tag: " + tag));
    }

    public Equipo actualizarEquipo(Long id, EquipoUpdateDto dto) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró un equipo con el ID: " + id));

        if (dto.getNombre() != null && !dto.getNombre().isBlank()) {
            if (equipoRepository.existsByNombreAndIdNot(dto.getNombre(), id)) {
                throw new DuplicateResourceException(
                        "Ya existe otro equipo con el nombre: " + dto.getNombre());
            }
            equipo.setNombre(dto.getNombre());
        }

        if (dto.getTag() != null && !dto.getTag().isBlank()) {
            String tagUpper = dto.getTag().toUpperCase();
            if (equipoRepository.existsByTagAndIdNot(tagUpper, id)) {
                throw new DuplicateResourceException(
                        "Ya existe otro equipo con el tag: " + dto.getTag());
            }
            equipo.setTag(tagUpper);
        }

        if (dto.getCapitan() != null && !dto.getCapitan().isBlank()) {
            equipo.setCapitan(dto.getCapitan());
        }

        if (dto.getCantidadJugadores() != null) {
            equipo.setCantidadJugadores(dto.getCantidadJugadores());
        }

        if (dto.getJuego() != null && !dto.getJuego().isBlank()) {
            equipo.setJuego(dto.getJuego());
        }

        if (dto.getPais() != null && !dto.getPais().isBlank()) {
            equipo.setPais(dto.getPais());
        }

        if (dto.getCorreo() != null && !dto.getCorreo().isBlank()) {
            equipo.setCorreo(dto.getCorreo());
        }

        if (dto.getTelefono() != null && !dto.getTelefono().isBlank()) {
            equipo.setTelefono(dto.getTelefono());
        }

        return equipoRepository.save(equipo);
    }

    public Equipo desactivarEquipo(Long id) {
        Equipo equipo = equipoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró un equipo con el ID: " + id));

        equipo.setEstado(false); // Cambiar estado a Inactivo
        return equipoRepository.save(equipo);
    }
}
