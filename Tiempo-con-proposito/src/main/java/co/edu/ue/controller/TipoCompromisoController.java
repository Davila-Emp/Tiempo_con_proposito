package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.TipoCompromiso;
import co.edu.ue.service.TipoCompromisoService;

@RestController
@RequestMapping("/tipos-compromiso")
public class TipoCompromisoController {
    private final TipoCompromisoService service;

    public TipoCompromisoController(TipoCompromisoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TipoCompromiso> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoCompromiso> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TipoCompromiso> crear(@RequestBody TipoCompromiso tipoCompromiso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(tipoCompromiso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoCompromiso> actualizar(@PathVariable int id,
            @RequestBody TipoCompromiso tipoCompromiso) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        tipoCompromiso.setIdTipoCompromiso(id);
        return ResponseEntity.ok(service.guardar(tipoCompromiso));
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
