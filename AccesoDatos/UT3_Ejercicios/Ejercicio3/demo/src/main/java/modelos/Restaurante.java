package modelos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "restaurante",
    schema = "gastro",
    check = {
        @CheckConstraint(
            name = "chk_restaurante_telefono",
            constraint = "telefono IS NULL OR telefono ~ '^[0-9]{9}$'"
        )
    }
)
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "localidad", nullable = false, length = 50)
    private String localidad;

    @Column(name = "fecha_apertura", nullable = false)
    private LocalDate fechaApertura;

    @Column(name = "telefono", length = 9, columnDefinition = "CHAR(9)")
    private String telefono;

    @Column(name = "terraza", nullable = false)
    private Boolean terraza;

    @OneToMany(mappedBy = "restaurante", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<Plato> platos = new ArrayList<>();

    public Restaurante() {
    }

    public Restaurante(String nombre, String localidad, LocalDate fechaApertura, String telefono, Boolean terraza) {
        this.nombre = nombre;
        this.localidad = localidad;
        this.fechaApertura = fechaApertura;
        this.telefono = telefono;
        this.terraza = terraza;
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

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public void setFechaApertura(LocalDate fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Boolean getTerraza() {
        return terraza;
    }

    public void setTerraza(Boolean terraza) {
        this.terraza = terraza;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public void setPlatos(List<Plato> platos) {
        this.platos = platos;
    }

    @Override
    public String toString() {
        return "Restaurante [id=" + id + ", nombre=" + nombre + ", localidad=" + localidad + ", fechaApertura="
                + fechaApertura + ", telefono=" + telefono + ", terraza=" + terraza + "]";
    }
}
