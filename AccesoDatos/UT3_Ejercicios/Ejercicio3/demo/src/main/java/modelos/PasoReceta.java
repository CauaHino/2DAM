package modelos;

import java.util.UUID;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "paso_receta",
    schema = "gastro",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_paso_receta_plato_num_paso", columnNames = { "plato_id", "num_paso" })
    },
    check = {
        @CheckConstraint(name = "chk_paso_receta_descripcion", constraint = "TRIM(descripcion) <> ''")
    }
)
public class PasoReceta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "num_paso", nullable = false)
    private Integer numPaso;

    @ManyToOne
    @JoinColumn(name = "plato_id", nullable = false)
    private Plato plato;

    @ManyToOne
    @JoinColumn(name = "ingrediente_nombre")
    private Ingrediente ingrediente;

    @Column(name = "descripcion", nullable = false, length = 500)
    private String descripcion;

    @Column(name = "tiempo_minutos")
    private Integer tiempoMinutos;

    public PasoReceta() {
    }

    public PasoReceta(Integer numPaso, Plato plato, Ingrediente ingrediente, String descripcion, Integer tiempoMinutos) {
        this.numPaso = numPaso;
        this.plato = plato;
        this.ingrediente = ingrediente;
        this.descripcion = descripcion;
        this.tiempoMinutos = tiempoMinutos;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Integer getNumPaso() {
        return numPaso;
    }

    public void setNumPaso(Integer numPaso) {
        this.numPaso = numPaso;
    }

    public Plato getPlato() {
        return plato;
    }

    public void setPlato(Plato plato) {
        this.plato = plato;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getTiempoMinutos() {
        return tiempoMinutos;
    }

    public void setTiempoMinutos(Integer tiempoMinutos) {
        this.tiempoMinutos = tiempoMinutos;
    }

    @Override
    public String toString() {
        return "PasoReceta [id=" + id + ", numPaso=" + numPaso + ", descripcion=" + descripcion + ", tiempoMinutos="
                + tiempoMinutos + "]";
    }
}
