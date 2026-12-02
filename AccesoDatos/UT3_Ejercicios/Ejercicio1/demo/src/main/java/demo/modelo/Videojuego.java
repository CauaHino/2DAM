package demo.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="videojuego", schema="gamergy")
public class Videojuego {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer idVideojuego;

    @Column(name = "titulo", nullable = false, unique = true)
    private String titulo;

    @Column(name = "fecha_lanzamiento", nullable = false)
    private LocalDate fechaLanzamiento;

    @Column(name = "multijugador", nullable = false)
    private Boolean multijugador;

    @Column(name = "valoracion_media")
    private Float valoracionMedia;

    @Column(name = "genero")
    private String GeneroVideojuego;

    @OneToMany(mappedBy = "videojuego", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<Torneo> listaTorneos = new ArrayList<>();

    public Videojuego() {
    }

    public Videojuego(String titulo, LocalDate fechaLanzamiento, Boolean multijugador,
            Float valoracionMedia, String GeneroVideojuego) {
        this.titulo = titulo;
        this.fechaLanzamiento = fechaLanzamiento;
        this.multijugador = multijugador;
        this.valoracionMedia = valoracionMedia;
        this.GeneroVideojuego = GeneroVideojuego;
    }

    public Integer getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(Integer idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Boolean getMultijugador() {
        return multijugador;
    }

    public void setMultijugador(Boolean multijugador) {
        this.multijugador = multijugador;
    }

    public Float getValoracionMedia() {
        return valoracionMedia;
    }

    public void setValoracionMedia(Float valoracionMedia) {
        this.valoracionMedia = valoracionMedia;
    }

    public String getGenero() {
        return GeneroVideojuego;
    }

    public void setGenero(String genero) {
        this.GeneroVideojuego = genero;
    }

    public List<Torneo> getListaTorneos() {
        return listaTorneos;
    }

    public void setListaTorneos(List<Torneo> listaTorneos) {
        this.listaTorneos = listaTorneos;
    }

    @Override
    public String toString() {
        return "Videojuego [idVideojuego=" + idVideojuego + ", titulo=" + titulo + ", fechaLanzamiento="
                + fechaLanzamiento + ", multijugador=" + multijugador + ", valoracionMedia=" + valoracionMedia
                + ", genero=" + GeneroVideojuego + "]";
    }
}