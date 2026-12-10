package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.PlanBloque;
import co.edu.ue.service.PlanBloqueService;

@RestController
@RequestMapping("/planes-bloque")
public class PlanBloqueController {
    private final PlanBloqueService service;

    public PlanBloqueController(PlanBloqueService service) {
        this.service = service;
    }

    @GetMapping
    public List<PlanBloque> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanBloque> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PlanBloque> crear(@RequestBody PlanBloque planBloque) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(planBloque));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanBloque> actualizar(@PathVariable int id, @RequestBody PlanBloque planBloque) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        planBloque.setIdBloque(id);
        return ResponseEntity.ok(service.guardar(planBloque));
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
