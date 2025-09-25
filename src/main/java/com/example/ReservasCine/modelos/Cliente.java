package com.example.ReservasCine.modelos;

import com.example.ReservasCine.ayudas.TipoCliente;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nombres", nullable = false, unique = false, length = 50)
    private String nombres;
    @Column(name = "apellidos", nullable = false, unique = false, length = 50)
    private String apellidos;
    @Column(name = "email", nullable = false, unique = true, length = 70)
    private String email;
    @Column(name = "documento", nullable = false, unique = true)
    private Integer documento;
    @Column(name = "telefono", nullable = false, unique = false)
    private Integer telefono;
    @Column(name = "fechaRegistro", nullable = false, unique = false)
    private LocalDate fechaRegistro;
    @Column(name = "puntosFidelidad", nullable = false, unique = false)
    private Integer puntosFidelidad;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipoCliente", nullable = false, unique = false)
    private TipoCliente tipoCliente;
    @Column(name = "activo", nullable = false, unique = false)
    private Boolean activo;
    @Column(name = "preferenciaIdioma", nullable = false, unique = false, length = 20)
    private String preferenciaIdioma;

    //relacionanadome con perfil
    @OneToOne
    @JoinColumn(name = "fk_perfil", referencedColumnName = "id")
    @JsonManagedReference(value = "relacionclienteperfil")
    private Perfil perfil;

    //Relacionadnome con reserva
    @OneToMany(mappedBy = "cliente")
    @JsonManagedReference(value = "relacionclientereserva")
    private List<Reserva> reservas;

    public Cliente() {
    }

    public Cliente(Integer id, String nombres, String apellidos, String email, Integer documento, Integer telefono, LocalDate fechaRegistro, Integer puntosFidelidad, TipoCliente tipoCliente, Boolean activo, String preferenciaIdioma) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.documento = documento;
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro;
        this.puntosFidelidad = puntosFidelidad;
        this.tipoCliente = tipoCliente;
        this.activo = activo;
        this.preferenciaIdioma = preferenciaIdioma;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getDocumento() {
        return documento;
    }

    public void setDocumento(Integer documento) {
        this.documento = documento;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getPuntosFidelidad() {
        return puntosFidelidad;
    }

    public void setPuntosFidelidad(Integer puntosFidelidad) {
        this.puntosFidelidad = puntosFidelidad;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public String getPreferenciaIdioma() {
        return preferenciaIdioma;
    }

    public void setPreferenciaIdioma(String preferenciaIdioma) {
        this.preferenciaIdioma = preferenciaIdioma;
    }
}
