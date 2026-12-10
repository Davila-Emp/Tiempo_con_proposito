package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.Prioridad;
import co.edu.ue.service.PrioridadService;

@RestController
@RequestMapping("/prioridades")
public class PrioridadController {
    private final PrioridadService service;

    public PrioridadController(PrioridadService service) {
        this.service = service;
    }

    @GetMapping
    public List<Prioridad> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prioridad> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Prioridad> crear(@RequestBody Prioridad prioridad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(prioridad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Prioridad> actualizar(@PathVariable int id, @RequestBody Prioridad prioridad) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        prioridad.setIdPrioridad(id);
        return ResponseEntity.ok(service.guardar(prioridad));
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
