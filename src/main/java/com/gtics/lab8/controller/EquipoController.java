package com.gtics.lab8.controller;

import com.gtics.lab8.dto.EquipoDetalleResponseDto;
import com.gtics.lab8.dto.EquipoListResponseDto;
import com.gtics.lab8.dto.EquipoRequestDto;
import com.gtics.lab8.dto.EquipoUpdateDto;
import com.gtics.lab8.entity.Equipo;
import com.gtics.lab8.service.EquipoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/equipos")
public class EquipoController {

    private final EquipoService equipoService;

    public EquipoController(EquipoService equipoService) {
        this.equipoService = equipoService;
    }

    @PostMapping
    public ResponseEntity<EquipoDetalleResponseDto> registrarEquipo(@Valid @RequestBody EquipoRequestDto dto) {
        Equipo equipo = equipoService.crearEquipo(dto);
        return new ResponseEntity<>(EquipoDetalleResponseDto.fromEntity(equipo), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<EquipoListResponseDto>> listarEquipos() {
        List<EquipoListResponseDto> equipos = equipoService.listarEquipos()
                .stream()
                .map(EquipoListResponseDto::fromEntity)
                .collect(Collectors.toList());
        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/{tag}")
    public ResponseEntity<EquipoDetalleResponseDto> obtenerPorTag(@PathVariable String tag) {
        Equipo equipo = equipoService.obtenerPorTag(tag);
        return ResponseEntity.ok(EquipoDetalleResponseDto.fromEntity(equipo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoDetalleResponseDto> actualizarEquipo(
            @PathVariable Long id,
            @Valid @RequestBody EquipoUpdateDto dto) {
        Equipo equipo = equipoService.actualizarEquipo(id, dto);
        return ResponseEntity.ok(EquipoDetalleResponseDto.fromEntity(equipo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> desactivarEquipo(@PathVariable Long id) {
        equipoService.desactivarEquipo(id);
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "Equipo desactivado exitosamente");
        return ResponseEntity.ok(response);
    }
}
