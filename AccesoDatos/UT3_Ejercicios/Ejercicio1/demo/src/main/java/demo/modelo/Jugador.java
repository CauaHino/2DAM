package demo.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="jugador", schema="gamergy")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID codigo;

    @Column(name = "alias", nullable = false, unique = true)
    private String alias;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fecha_nacimiento;

    @Column(name = "acepta_comunicaciones", nullable = false)
    private Boolean acepta_comunicaciones;

    @Column(name = "telefono", nullable = false)
    private String telefono;

    @ManyToMany
    @JoinTable(name = "inscripcion", 
    joinColumns = @JoinColumn(name = "jugador_codigo"),
     inverseJoinColumns = @JoinColumn(name = "torneo_id"))
    private List<Torneo>torneos = new ArrayList<>(); 
    
    public Jugador() {
    }

    public Jugador( String alias, LocalDate fecha_nacimiento, boolean acepta_comunicaciones,
            String telefono) {
        this.alias = alias;
        this.fecha_nacimiento = fecha_nacimiento;
        this.acepta_comunicaciones = acepta_comunicaciones;
        this.telefono = telefono;

    }

    public UUID getCodigo() {
        return codigo;
    }

    public void setCodigo(UUID codigo) {
        this.codigo = codigo;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Boolean GetAcepta_comunicaciones() {
        return acepta_comunicaciones;
    }

    public void setAcepta_comunicaciones(Boolean acepta_comunicaciones) {
        this.acepta_comunicaciones = acepta_comunicaciones;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Torneo> getTorneos() {
        return torneos;
    }

    public void setTorneos(List<Torneo> torneos) {
        this.torneos = torneos;
    }

    @Override
    public String toString() {
        return "Jugador [codigo=" + codigo + ", alias=" + alias + ", fecha_nacimiento=" + fecha_nacimiento
                + ", acepta_comunicaciones=" + acepta_comunicaciones + ", telefono=" + telefono 
                + "]";
    }

 
    

}
