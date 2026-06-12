package com.gtics.lab8.dto;

import com.gtics.lab8.entity.Equipo;

public class EquipoDetalleResponseDto {

    private Long id;
    private String nombre;
    private String tag;
    private String capitan;
    private Integer cantidadJugadores;
    private String juego;
    private String pais;
    private String correo;
    private String telefono;
    private String estado;

    public EquipoDetalleResponseDto(Long id, String nombre, String tag, String capitan,
                                     Integer cantidadJugadores, String juego, String pais,
                                     String correo, String telefono, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.tag = tag;
        this.capitan = capitan;
        this.cantidadJugadores = cantidadJugadores;
        this.juego = juego;
        this.pais = pais;
        this.correo = correo;
        this.telefono = telefono;
        this.estado = estado;
    }

    public static EquipoDetalleResponseDto fromEntity(Equipo equipo) {
        String estadoTexto = (equipo.getEstado() != null && equipo.getEstado()) ? "Activo" : "Inactivo";
        return new EquipoDetalleResponseDto(
                equipo.getId(),
                equipo.getNombre(),
                equipo.getTag(),
                equipo.getCapitan(),
                equipo.getCantidadJugadores(),
                equipo.getJuego(),
                equipo.getPais(),
                equipo.getCorreo(),
                equipo.getTelefono(),
                estadoTexto
        );
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getCapitan() { return capitan; }
    public void setCapitan(String capitan) { this.capitan = capitan; }

    public Integer getCantidadJugadores() { return cantidadJugadores; }
    public void setCantidadJugadores(Integer cantidadJugadores) { this.cantidadJugadores = cantidadJugadores; }

    public String getJuego() { return juego; }
    public void setJuego(String juego) { this.juego = juego; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
