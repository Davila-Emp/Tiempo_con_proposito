package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.EvaluacionActividad;
import co.edu.ue.service.EvaluacionActividadService;

@RestController
@RequestMapping("/evaluaciones-actividad")
public class EvaluacionActividadController {
    private final EvaluacionActividadService service;

    public EvaluacionActividadController(EvaluacionActividadService service) {
        this.service = service;
    }

    @GetMapping
    public List<EvaluacionActividad> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EvaluacionActividad> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EvaluacionActividad> crear(@RequestBody EvaluacionActividad evaluacionActividad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(evaluacionActividad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvaluacionActividad> actualizar(@PathVariable int id,
            @RequestBody EvaluacionActividad evaluacionActividad) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        evaluacionActividad.setIdEvaluacion(id);
        return ResponseEntity.ok(service.guardar(evaluacionActividad));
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
