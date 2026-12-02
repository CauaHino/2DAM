package dto;

public record ResumenRestauranteDto(
    Integer id,
    String nombre,
    Long cantidadPlatos,
    Double precioMedio
) {}
