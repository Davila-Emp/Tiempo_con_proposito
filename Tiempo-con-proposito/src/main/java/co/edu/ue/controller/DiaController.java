package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.Dia;
import co.edu.ue.service.DiaService;

@RestController
@RequestMapping("/dias")
public class DiaController {
    private final DiaService service;

    public DiaController(DiaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Dia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dia> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Dia> crear(@RequestBody Dia dia) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dia));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dia> actualizar(@PathVariable int id, @RequestBody Dia dia) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        dia.setIdDia(id);
        return ResponseEntity.ok(service.guardar(dia));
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
