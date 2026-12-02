package dto;

import java.math.BigDecimal;

public record ResumenPropietarioDto(
    Integer idPropietario,
    String nombre,
    Long cantidadViviendas,
    BigDecimal superficieTotal
) {}