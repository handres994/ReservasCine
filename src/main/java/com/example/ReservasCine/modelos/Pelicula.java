package com.example.ReservasCine.modelos;

import com.example.ReservasCine.ayudas.Clasificacion;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "Peliculas")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    @Column(name = "titulo", nullable = false, unique = true, length = 50)
    private String titulo;
    @Column(name = "sinopsis", nullable = false, unique = false, length = 200)
    private String sinopsis;
    @Column(name = "duracionMin", nullable = false, unique = false)
    private Integer duracionMin;
    @Column(name = "director", nullable = false, unique = false, length = 50)
    private String director;
    @Column(name = "añoEstreno", nullable = false, unique = false)
    private LocalDate anioEstreno;
    @Enumerated(EnumType.STRING)
    @Column(name = "clasificacion", nullable = false, unique = false)
    private Clasificacion clasificacion;
    @Column(name = "idiomaOriginal", nullable = false, unique = false, length = 50)
    private String idiomaOriginal;
    @Column(name = "paisOrigen", nullable = false, unique = false, length = 30)
    private String paisOrigen;
    @Column(name = "ratingPromedio", nullable = false, unique = false, length = 5)
    private Float ratingPromedio;
    @Column(name = "generoPrincipal", nullable = false, unique = false, length = 30)
    private String generoPrincipal;

    //Relacionandome con reserva
    @OneToMany(mappedBy = "pelicula")
    @JsonManagedReference(value = "relacionpeliculareserva")
    private List<Reserva> reservas;

    public Pelicula() {
    }

    public Integer getId() {
        return Id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public Integer getDuracionMin() {
        return duracionMin;
    }

    public String getDirector() {
        return director;
    }

    public LocalDate getAnioEstreno() {
        return anioEstreno;
    }

    public Clasificacion getClasificacion() {
        return clasificacion;
    }

    public String getIdiomaOriginal() {
        return idiomaOriginal;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public Float getRatingPromedio() {
        return ratingPromedio;
    }

    public String getGeneroPrincipal() {
        return generoPrincipal;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public void setDuracionMin(Integer duracionMin) {
        this.duracionMin = duracionMin;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setAnioEstreno(LocalDate anioEstreno) {
        this.anioEstreno = anioEstreno;
    }

    public void setClasificacion(Clasificacion clasificacion) {
        this.clasificacion = clasificacion;
    }

    public void setIdiomaOriginal(String idiomaOriginal) {
        this.idiomaOriginal = idiomaOriginal;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public void setRatingPromedio(Float ratingPromedio) {
        this.ratingPromedio = ratingPromedio;
    }

    public void setGeneroPrincipal(String generoPrincipal) {
        this.generoPrincipal = generoPrincipal;
    }
}
