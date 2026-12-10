package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.RevisionSemanal;
import co.edu.ue.service.RevisionSemanalService;

@RestController
@RequestMapping("/revisiones-semanales")
public class RevisionSemanalController {
    private final RevisionSemanalService service;

    public RevisionSemanalController(RevisionSemanalService service) {
        this.service = service;
    }

    @GetMapping
    public List<RevisionSemanal> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevisionSemanal> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RevisionSemanal> crear(@RequestBody RevisionSemanal revision) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(revision));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RevisionSemanal> actualizar(@PathVariable int id, @RequestBody RevisionSemanal revision) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        revision.setIdRevision(id);
        return ResponseEntity.ok(service.guardar(revision));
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
