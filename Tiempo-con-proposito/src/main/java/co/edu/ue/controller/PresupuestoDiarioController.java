package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.PresupuestoDiario;
import co.edu.ue.service.PresupuestoDiarioService;

// Controlador REST para PresupuestoDiario: aqui manejamos GET, POST, PUT y DELETE
@RestController
@RequestMapping("/presupuestos-diarios")
public class PresupuestoDiarioController {

    // Inyectamos el servicio por constructor
    private final PresupuestoDiarioService service;

    public PresupuestoDiarioController(PresupuestoDiarioService service) {
        this.service = service;
    }

    // Peticion GET: nos trae la lista de presupuestos diarios
    @GetMapping
    public ResponseEntity<List<PresupuestoDiario>> listar() {
        return ResponseEntity.ok(service.listarPresupuestosDiarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PresupuestoDiario> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Peticion POST: recibe el RequestBody en JSON y crea el presupuesto diario
    @PostMapping
    public ResponseEntity<PresupuestoDiario> guardar(@RequestBody PresupuestoDiario presupuesto) {
        return ResponseEntity.ok(service.guardarPresupuestoDiario(presupuesto));
    }

    // Peticion PUT: recibe el RequestBody con los datos actualizados y devuelve el estatus
    @PutMapping
    public ResponseEntity<PresupuestoDiario> actualizar(@RequestBody PresupuestoDiario presupuesto) {
        return ResponseEntity.ok(service.guardarPresupuestoDiario(presupuesto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PresupuestoDiario> actualizarPorId(@PathVariable Integer id,
            @RequestBody PresupuestoDiario presupuesto) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        presupuesto.setIdPresupuesto(id);
        return ResponseEntity.ok(service.guardarPresupuestoDiario(presupuesto));
    }

    // Peticion DELETE: dar de baja o eliminar por id y retorna el estatus de respuesta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (!service.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        service.eliminarPresupuestoDiario(id);
        return ResponseEntity.ok().build();
    }
}