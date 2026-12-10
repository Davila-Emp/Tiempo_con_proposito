package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.MetaReduccion;
import co.edu.ue.service.MetaReduccionService;

@RestController
@RequestMapping("/metas-reduccion")
public class MetaReduccionController {
    private final MetaReduccionService service;

    public MetaReduccionController(MetaReduccionService service) {
        this.service = service;
    }

    @GetMapping
    public List<MetaReduccion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MetaReduccion> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MetaReduccion> crear(@RequestBody MetaReduccion meta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(meta));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetaReduccion> actualizar(@PathVariable int id, @RequestBody MetaReduccion meta) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        meta.setIdMeta(id);
        return ResponseEntity.ok(service.guardar(meta));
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
