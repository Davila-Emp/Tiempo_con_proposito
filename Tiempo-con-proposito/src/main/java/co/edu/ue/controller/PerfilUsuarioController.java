package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.PerfilUsuario;
import co.edu.ue.service.PerfilUsuarioService;

@RestController
@RequestMapping("/perfiles-usuario")
public class PerfilUsuarioController {
    private final PerfilUsuarioService service;

    public PerfilUsuarioController(PerfilUsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<PerfilUsuario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerfilUsuario> buscarPorId(@PathVariable int id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PerfilUsuario> crear(@RequestBody PerfilUsuario perfil) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(perfil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilUsuario> actualizar(@PathVariable int id, @RequestBody PerfilUsuario perfil) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        perfil.setIdPerfil(id);
        return ResponseEntity.ok(service.guardar(perfil));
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
