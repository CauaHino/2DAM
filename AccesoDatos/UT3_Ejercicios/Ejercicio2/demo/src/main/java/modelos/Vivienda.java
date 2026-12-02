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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "vivienda",
    schema = "inmobiliaria",
    check = {
        @CheckConstraint(name = "chk_vivienda_superficie", constraint = "superficie > 0"),
        @CheckConstraint(name = "chk_vivienda_precio", constraint = "precio IS NULL OR precio >= 0"),
        @CheckConstraint(name = "chk_vivienda_tipo", constraint = "tipo IN ('PISO', 'CASA', 'ESTUDIO')")
    }
)
public class Vivienda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "localidad", nullable = false, length = 150)
    private String localidad;

    @Column(name = "anyo_construccion", nullable = false)
    private Integer anyoConstruccion;

    @Column(name = "superficie", nullable = false, precision = 8, scale = 2)
    private BigDecimal superficie;

    @Column(name = "precio", precision = 12, scale = 2)
    private BigDecimal precio;

    @Column(name = "disponible", nullable = false)
    private Boolean disponible;

    @Column(name = "tipo", nullable = false, length = 7)
    private String tipo;

    @ManyToOne
    @JoinColumn(name = "proprietario_id", nullable = false)
    private Proprietario proprietario;

    @OneToOne(mappedBy = "vivienda", cascade = CascadeType.ALL)
    private FichaCatastral fichaCatastral;

    @ManyToMany
    @JoinTable(
        name = "vivienda_caracteristica",
        schema = "inmobiliaria",
        joinColumns = @JoinColumn(name = "vivienda_id"),
        inverseJoinColumns = @JoinColumn(name = "caracteristica_id")
    )
    private List<Caracteristica> caracteristicas = new ArrayList<>();

    public Vivienda() {
    }

    public Vivienda(String localidad, Integer anyoConstruccion, BigDecimal superficie, BigDecimal precio,
            Boolean disponible, String tipo, Proprietario proprietario) {
        this.localidad = localidad;
        this.anyoConstruccion = anyoConstruccion;
        this.superficie = superficie;
        this.precio = precio;
        this.disponible = disponible;
        this.tipo = tipo;
        this.proprietario = proprietario;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Integer getAnyoConstruccion() {
        return anyoConstruccion;
    }

    public void setAnyoConstruccion(Integer anyoConstruccion) {
        this.anyoConstruccion = anyoConstruccion;
    }

    public BigDecimal getSuperficie() {
        return superficie;
    }

    public void setSuperficie(BigDecimal superficie) {
        this.superficie = superficie;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }

    public FichaCatastral getFichaCatastral() {
        return fichaCatastral;
    }

    public void setFichaCatastral(FichaCatastral fichaCatastral) {
        this.fichaCatastral = fichaCatastral;
    }

    public List<Caracteristica> getCaracteristicas() {
        return caracteristicas;
    }

    public void setCaracteristicas(List<Caracteristica> caracteristicas) {
        this.caracteristicas = caracteristicas;
    }

    @Override
    public String toString() {
        return "Vivienda [id=" + id + ", localidad=" + localidad + ", anyoConstruccion=" + anyoConstruccion
                + ", superficie=" + superficie + ", precio=" + precio + ", disponible=" + disponible + ", tipo=" + tipo
                + "]";
    }
}