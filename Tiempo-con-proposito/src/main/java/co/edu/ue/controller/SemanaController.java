package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.Semana;
import co.edu.ue.service.SemanaService;

@RestController
@RequestMapping("/semanas")
public class SemanaController {
    private final SemanaService service;

    public SemanaController(SemanaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Semana> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Semana> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Semana> crear(@RequestBody Semana semana) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(semana));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Semana> actualizar(@PathVariable int id, @RequestBody Semana semana) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        semana.setIdSemana(id);
        return ResponseEntity.ok(service.guardar(semana));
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
