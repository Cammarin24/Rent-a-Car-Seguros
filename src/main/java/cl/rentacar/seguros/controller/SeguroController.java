package cl.rentacar.seguros.controller;

import cl.rentacar.seguros.model.Seguro;
import cl.rentacar.seguros.service.SeguroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seguros")
@RequiredArgsConstructor
public class SeguroController {

    private final SeguroService seguroService;

    @GetMapping
    public ResponseEntity<List<Seguro>> listarSeguros() {
        return ResponseEntity.ok(seguroService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seguro> obtenerSeguro(@PathVariable Long id) {
        Seguro seguro = seguroService.obtenerPorId(id);
        if (seguro != null) {
            return ResponseEntity.ok(seguro);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/vehiculo/{patente}")
    public ResponseEntity<List<Seguro>> obtenerSegurosPorPatente(@PathVariable String patente) {
        return ResponseEntity.ok(seguroService.obtenerPorPatente(patente));
    }

    @PostMapping
    public ResponseEntity<?> crearSeguro(@RequestBody Seguro seguro) {
        try {
            Seguro nuevoSeguro = seguroService.guardar(seguro);
            return new ResponseEntity<>(nuevoSeguro, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Si OpenFeign falla porque el auto no existe, devolvemos un Bad Request con el mensaje
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSeguro(@PathVariable Long id) {
        seguroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}