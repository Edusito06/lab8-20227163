package com.gtics.lab8.dto;

import jakarta.validation.constraints.*;

public class EquipoRequestDto {

    @NotBlank
    private String nombre;

    @NotBlank
    @Size(min = 2, max = 5, message = "El tag debe tener entre 2 y 5 caracteres")
    private String tag;

    @NotBlank
    private String capitan;

    @NotNull
    @Min(value = 5, message = "La cantidad mínima de jugadores es 5")
    @Max(value = 10, message = "La cantidad máxima de jugadores es 10")
    private Integer cantidadJugadores;

    @NotBlank
    private String juego;

    @NotBlank
    private String pais;

    @NotBlank
    @Email(message = "El correo debe tener un formato válido")
    private String correo;

    @NotBlank
    @Pattern(regexp = "\\d{9}", message = "El teléfono debe contener exactamente 9 dígitos")
    private String telefono;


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

    public Integer getCantidadJugadores() {
        return cantidadJugadores;
    }

    public void setCantidadJugadores(Integer cantidadJugadores) {
        this.cantidadJugadores = cantidadJugadores;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
