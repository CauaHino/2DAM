package modelos;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "ficha_catastral",
    schema = "inmobiliaria",
    check = {
        @CheckConstraint(name = "chk_ficha_valor_catastral", constraint = "valor_catastral >= 0")
    }
)
public class FichaCatastral {

    @Id
    @Column(name = "referencia", length = 20, columnDefinition = "CHAR(20)")
    private String referencia;

    @Column(name = "valor_catastral", nullable = false, precision = 12, scale = 2)
    private BigDecimal valorCatastral;

    @Column(name = "fecha_revision", nullable = false)
    private LocalDate fechaRevision;

    @Column(name = "observaciones", length = 500)
    private String observaciones;

    @OneToOne
    @JoinColumn(name = "vivienda_id", nullable = false, unique = true)
    private Vivienda vivienda;

    public FichaCatastral() {
    }

    public FichaCatastral(String referencia, BigDecimal valorCatastral, LocalDate fechaRevision, String observaciones,
            Vivienda vivienda) {
        this.referencia = referencia;
        this.valorCatastral = valorCatastral;
        this.fechaRevision = fechaRevision;
        this.observaciones = observaciones;
        this.vivienda = vivienda;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public BigDecimal getValorCatastral() {
        return valorCatastral;
    }

    public void setValorCatastral(BigDecimal valorCatastral) {
        this.valorCatastral = valorCatastral;
    }

    public LocalDate getFechaRevision() {
        return fechaRevision;
    }

    public void setFechaRevision(LocalDate fechaRevision) {
        this.fechaRevision = fechaRevision;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Vivienda getVivienda() {
        return vivienda;
    }

    public void setVivienda(Vivienda vivienda) {
        this.vivienda = vivienda;
    }

    @Override
    public String toString() {
        return "FichaCatastral [referencia=" + referencia + ", valorCatastral=" + valorCatastral + ", fechaRevision="
                + fechaRevision + ", observaciones=" + observaciones + "]";
    }
}