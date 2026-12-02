package demo.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="torneo", schema="gamergy")
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idTorneo;

    @Column(name = "nombre", nullable = false, unique = true)
    private String nombre;

    @Column(name = "fecha_celebracion", nullable = false)
    private LocalDate fechaCelebracion;

    @Column(name = "plazas", nullable = false)
    private Integer plazas;

    @Column(name = "inscripcion_abierta", nullable = false)
    private Boolean inscripcionAbierta;

    @Column(name = "importe_inscripcion")
    private BigDecimal importeInscripcion;

    @ManyToOne
    @JoinColumn(name = "videojuego_id", nullable = false)
    private Videojuego videojuego;

    @ManyToMany(mappedBy = "torneos")
    private List<Jugador> jugadores = new ArrayList<>();
    
    public Torneo() {
    }

    public Torneo(String nombre, LocalDate fechaCelebracion, Integer plazas, Boolean inscripcionAbierta,
            BigDecimal importeInscripcion, Videojuego videojuego) {
        this.nombre = nombre;
        this.fechaCelebracion = fechaCelebracion;
        this.plazas = plazas;
        this.inscripcionAbierta = inscripcionAbierta;
        this.importeInscripcion = importeInscripcion;
        this.videojuego = videojuego;
    }

    public Integer getIdTorneo() {
        return idTorneo;
    }

    public void setIdTorneo(Integer idTorneo) {
        this.idTorneo = idTorneo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaCelebracion() {
        return fechaCelebracion;
    }

    public void setFechaCelebracion(LocalDate fechaCelebracion) {
        this.fechaCelebracion = fechaCelebracion;
    }

    public Integer getPlazas() {
        return plazas;
    }

    public void setPlazas(Integer plazas) {
        this.plazas = plazas;
    }

    public Boolean getInscripcionAbierta() {
        return inscripcionAbierta;
    }

    public void setInscripcionAbierta(Boolean inscripcionAbierta) {
        this.inscripcionAbierta = inscripcionAbierta;
    }

    public BigDecimal getImporteInscripcion() {
        return importeInscripcion;
    }

    public void setImporteInscripcion(BigDecimal importeInscripcion) {
        this.importeInscripcion = importeInscripcion;
    }

    public Videojuego getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(Videojuego videojuego) {
        this.videojuego = videojuego;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    @Override
    public String toString() {
        return "Torneo [idTorneo=" + idTorneo + ", nombre=" + nombre + ", fechaCelebracion=" + fechaCelebracion
                + ", plazas=" + plazas + ", inscripcionAbierta=" + inscripcionAbierta + ", importeInscripcion="
                + importeInscripcion + "]";
    }
}