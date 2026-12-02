package dto;

public record PrecioMedioLocalidadDto(String localidad, Double precioMedio) {
    @Override
    public String toString() {
        String valor = (precioMedio == null) ? "Sin precios conocidos" : String.format("%.2f €", precioMedio);
        return "PrecioMedioLocalidadDto [localidad=" + localidad + ", precioMedio=" + valor + "]";
    }
}