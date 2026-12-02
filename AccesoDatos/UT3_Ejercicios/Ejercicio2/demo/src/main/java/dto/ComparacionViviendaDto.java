package dto;

import java.math.BigDecimal;

public record ComparacionViviendaDto(
    Integer idVivienda,
    String localidad,
    BigDecimal precio,
    BigDecimal valorCatastral
) {}