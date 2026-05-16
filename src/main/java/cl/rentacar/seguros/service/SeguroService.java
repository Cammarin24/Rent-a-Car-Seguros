package cl.rentacar.seguros.service;

import cl.rentacar.seguros.model.Seguro;
import java.util.List;

public interface SeguroService {
    List<Seguro> obtenerTodos();
    Seguro obtenerPorId(Long id);
    List<Seguro> obtenerPorPatente(String patente);
    Seguro guardar(Seguro seguro);
    void eliminar(Long id);
}