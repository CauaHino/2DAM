package modelos;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ingrediente", schema = "gastro")
public class Ingrediente {

    @Id
    @Column(name = "nombre", length = 50)
    private String nombre;

    @Column(name = "alergeno", nullable = false)
    private Boolean alergeno;

    public Ingrediente() {
    }

    public Ingrediente(String nombre, Boolean alergeno) {
        this.nombre = nombre;
        this.alergeno = alergeno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getAlergeno() {
        return alergeno;
    }

    public void setAlergeno(Boolean alergeno) {
        this.alergeno = alergeno;
    }

    @Override
    public String toString() {
        return "Ingrediente [nombre=" + nombre + ", alergeno=" + alergeno + "]";
    }
}
