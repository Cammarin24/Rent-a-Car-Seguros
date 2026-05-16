package cl.rentacar.seguros.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "seguro")
public class Seguro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seguro")
    private Long idSeguro;

    @Column(name = "tipo_seguro", nullable = false, length = 50)
    private String tipoSeguro; // Ej: "Daños a terceros", "Cobertura Total"

    @Column(nullable = false)
    private Double costo;

    @Column(length = 255)
    private String cobertura;

    // Aquí guardamos la referencia al vehículo, pero sin @ManyToOne
    @Column(name = "patente_vehiculo", nullable = false, length = 10)
    private String patenteVehiculo; 
}