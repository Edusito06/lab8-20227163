package com.gtics.lab8.dto;

import com.gtics.lab8.entity.Equipo;

public class EquipoListResponseDto {

    private String nombre;
    private String tag;
    private String capitan;
    private String juego;
    private String pais;
    private String estado;

    public EquipoListResponseDto(String nombre, String tag, String capitan,
                                  String juego, String pais, String estado) {
        this.nombre = nombre;
        this.tag = tag;
        this.capitan = capitan;
        this.juego = juego;
        this.pais = pais;
        this.estado = estado;
    }

    // Método fábrica estático para convertir la entidad Equipo a este DTO
    public static EquipoListResponseDto fromEntity(Equipo equipo) {
        String estadoTexto = (equipo.getEstado() != null && equipo.getEstado()) ? "Activo" : "Inactivo";
        return new EquipoListResponseDto(
                equipo.getNombre(),
                equipo.getTag(),
                equipo.getCapitan(),
                equipo.getJuego(),
                equipo.getPais(),
                estadoTexto
        );
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getCapitan() {
        return capitan;
    }

    public void setCapitan(String capitan) {
        this.capitan = capitan;
    }

    public String getJuego() {
        return juego;
    }

    public void setJuego(String juego) {
        this.juego = juego;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
