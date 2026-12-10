package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.EstadoEvaluacion;
import co.edu.ue.service.EstadoEvaluacionService;

@RestController
@RequestMapping("/estados-evaluacion")
public class EstadoEvaluacionController {
    private final EstadoEvaluacionService service;

    public EstadoEvaluacionController(EstadoEvaluacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<EstadoEvaluacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoEvaluacion> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EstadoEvaluacion> crear(@RequestBody EstadoEvaluacion estadoEvaluacion) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(estadoEvaluacion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoEvaluacion> actualizar(@PathVariable int id,
            @RequestBody EstadoEvaluacion estadoEvaluacion) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        estadoEvaluacion.setIdEstadoEvaluacion(id);
        return ResponseEntity.ok(service.guardar(estadoEvaluacion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
