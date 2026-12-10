package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.DetalleRevisionPrioridad;
import co.edu.ue.service.DetalleRevisionPrioridadService;

@RestController
@RequestMapping("/detalles-revision-prioridad")
public class DetalleRevisionPrioridadController {
    private final DetalleRevisionPrioridadService service;

    public DetalleRevisionPrioridadController(DetalleRevisionPrioridadService service) {
        this.service = service;
    }

    @GetMapping
    public List<DetalleRevisionPrioridad> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleRevisionPrioridad> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DetalleRevisionPrioridad> crear(@RequestBody DetalleRevisionPrioridad detalle) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(detalle));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleRevisionPrioridad> actualizar(@PathVariable int id,
            @RequestBody DetalleRevisionPrioridad detalle) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        detalle.setIdDetalle(id);
        return ResponseEntity.ok(service.guardar(detalle));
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
