package cl.rentacar.seguros.service;

import cl.rentacar.seguros.client.VehiculoClient;
import cl.rentacar.seguros.client.VehiculoDTO;
import cl.rentacar.seguros.model.Seguro;
import cl.rentacar.seguros.repository.SeguroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeguroServiceImpl implements SeguroService {

    private final SeguroRepository seguroRepository;
    private final VehiculoClient vehiculoClient; // Nuestro puente con el otro microservicio

    @Override
    public List<Seguro> obtenerTodos() {
        return seguroRepository.findAll();
    }

    @Override
    public Seguro obtenerPorId(Long id) {
        return seguroRepository.findById(id).orElse(null);
    }

    @Override
    public List<Seguro> obtenerPorPatente(String patente) {
        return seguroRepository.findByPatenteVehiculo(patente);
    }

    @Override
    public Seguro guardar(Seguro seguro) {
        try {
            // 1. Usamos Feign para ir a buscar el auto al microservicio de Vehículos (puerto 8082)
            VehiculoDTO vehiculo = vehiculoClient.obtenerVehiculoPorPatente(seguro.getPatenteVehiculo());
            
            // 2. Si llegamos aquí y no dio error, significa que el auto existe. Guardamos el seguro.
            if (vehiculo != null) {
                return seguroRepository.save(seguro);
            } else {
                throw new RuntimeException("El vehículo con patente " + seguro.getPatenteVehiculo() + " no fue encontrado.");
            }
        } catch (Exception e) {
            // Si el otro microservicio está apagado o la patente no existe, Feign arrojará un error
            throw new RuntimeException("Error al validar el vehículo. Asegúrate de que la patente exista y el microservicio de vehículos esté encendido.", e);
        }
    }

    @Override
    public void eliminar(Long id) {
        seguroRepository.deleteById(id);
    }
}