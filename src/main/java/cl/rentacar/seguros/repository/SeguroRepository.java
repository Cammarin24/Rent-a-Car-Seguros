package cl.rentacar.seguros.repository;

import cl.rentacar.seguros.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeguroRepository extends JpaRepository<Seguro, Long> {
    // Un método útil para buscar los seguros de un auto en específico
    List<Seguro> findByPatenteVehiculo(String patenteVehiculo);
}