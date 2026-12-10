package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.CompromisoProgramado;
import co.edu.ue.service.CompromisoProgramadoService;

// Controlador REST para CompromisoProgramado: aqui manejamos GET, POST, PUT y DELETE
@RestController
@RequestMapping({"/compromisos-programados", "/compromisos_programados"})
public class CompromisoProgramadoController {

    // Inyectamos el servicio por constructor
    private final CompromisoProgramadoService service;

    public CompromisoProgramadoController(CompromisoProgramadoService service) {
        this.service = service;
    }

    // Peticion GET: nos trae la lista de compromisos programados
    @GetMapping
    public ResponseEntity<List<CompromisoProgramado>> listar() {
        return ResponseEntity.ok(service.listarCompromisosProgramados());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompromisoProgramado> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Peticion POST: recibe el RequestBody en JSON y crea el compromiso programado
    @PostMapping
    public ResponseEntity<CompromisoProgramado> guardar(@RequestBody CompromisoProgramado compromiso) {
        return ResponseEntity.ok(service.guardarCompromisoProgramado(compromiso));
    }

    // Peticion PUT: recibe el RequestBody con los datos actualizados y devuelve el estatus
    @PutMapping
    public ResponseEntity<CompromisoProgramado> actualizar(@RequestBody CompromisoProgramado compromiso) {
        return ResponseEntity.ok(service.guardarCompromisoProgramado(compromiso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompromisoProgramado> actualizarPorId(@PathVariable Integer id,
            @RequestBody CompromisoProgramado compromiso) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        compromiso.setIdCompromisoProgramado(id);
        return ResponseEntity.ok(service.guardarCompromisoProgramado(compromiso));
    }

    // Peticion DELETE: dar de baja / eliminar por id y retorna el estatus de respuesta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        service.eliminarCompromisoProgramado(id);
        return ResponseEntity.ok().build();
    }
}