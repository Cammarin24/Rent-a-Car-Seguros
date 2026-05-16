package cl.rentacar.seguros.client;

import lombok.Data;

@Data
public class VehiculoDTO {
    private String patente;
    private Integer anio;
    private Boolean disponibilidad;
}