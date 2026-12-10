package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.Actividad;
import co.edu.ue.service.ActividadService;

@RestController
@RequestMapping("/actividades")
public class ActividadController {
    private final ActividadService service;

    public ActividadController(ActividadService service) {
        this.service = service;
    }

    @GetMapping
    public List<Actividad> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Actividad> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Actividad> crear(@RequestBody Actividad actividad) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(actividad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Actividad> actualizar(@PathVariable int id, @RequestBody Actividad actividad) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        actividad.setIdActividad(id);
        return ResponseEntity.ok(service.guardar(actividad));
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
