package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.CompromisoFijo;
import co.edu.ue.service.CompromisoFijoService;

@RestController
@RequestMapping("/compromisos-fijos")
public class CompromisoFijoController {
    private final CompromisoFijoService service;

    public CompromisoFijoController(CompromisoFijoService service) {
        this.service = service;
    }

    @GetMapping
    public List<CompromisoFijo> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompromisoFijo> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CompromisoFijo> crear(@RequestBody CompromisoFijo compromiso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(compromiso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompromisoFijo> actualizar(@PathVariable int id, @RequestBody CompromisoFijo compromiso) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        compromiso.setIdCompromiso(id);
        return ResponseEntity.ok(service.guardar(compromiso));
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
