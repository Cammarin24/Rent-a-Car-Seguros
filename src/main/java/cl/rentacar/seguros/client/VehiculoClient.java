package cl.rentacar.seguros.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// name = nombre de referencia, url = la ruta donde corre el microservicio de vehículos
@FeignClient(name = "vehiculo-client", url = "http://localhost:8082/api/vehiculos")
public interface VehiculoClient {

    // Este método es una copia exacta del endpoint que hicimos en el VehiculoController
    @GetMapping("/{patente}")
    VehiculoDTO obtenerVehiculoPorPatente(@PathVariable("patente") String patente);
}