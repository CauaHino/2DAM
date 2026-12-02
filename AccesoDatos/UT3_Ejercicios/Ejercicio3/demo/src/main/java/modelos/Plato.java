package modelos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "plato",
    schema = "gastro",
    check = {
        @CheckConstraint(
            name = "chk_plato_disponible_precio",
            constraint = "NOT disponible OR precio IS NOT NULL"
        ),
        @CheckConstraint(
            name = "chk_plato_calorias",
            constraint = "calorias IS NULL OR (calorias >= 1 AND calorias <= 3000)"
        )
    }
)
public class Plato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "precio", precision = 6, scale = 2)
    private BigDecimal precio;

    @Column(name = "calorias")
    private Integer calorias;

    @Column(name = "disponible", nullable = false)
    private Boolean disponible;

    @ManyToOne
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;

    @OneToMany(mappedBy = "plato", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("numPaso ASC")
    private List<PasoReceta> pasos = new ArrayList<>();

    public Plato() {
    }

    public Plato(String nombre, BigDecimal precio, Integer calorias, Boolean disponible, Restaurante restaurante) {
        this.nombre = nombre;
        this.precio = precio;
        this.calorias = calorias;
        this.disponible = disponible;
        this.restaurante = restaurante;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getCalorias() {
        return calorias;
    }

    public void setCalorias(Integer calorias) {
        this.calorias = calorias;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    public List<PasoReceta> getPasos() {
        return pasos;
    }

    public void setPasos(List<PasoReceta> pasos) {
        this.pasos = pasos;
    }

    /** Añade un paso manteniendo sincronizada la relación bidireccional. */
    public void addPaso(PasoReceta paso) {
        pasos.add(paso);
        paso.setPlato(this);
    }

    /** Elimina un paso manteniendo sincronizada la relación bidireccional. */
    public void removePaso(PasoReceta paso) {
        pasos.remove(paso);
        paso.setPlato(null);
    }

    @Override
    public String toString() {
        return "Plato [id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", calorias=" + calorias
                + ", disponible=" + disponible + "]";
    }
}
