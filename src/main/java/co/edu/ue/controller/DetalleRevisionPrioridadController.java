package co.edu.ue.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import co.edu.ue.entity.DetalleRevisionPrioridad;
import co.edu.ue.interfaces.IDetalleRevisionPrioridad;

@RestController
@RequestMapping("/detallerevisionprioridad")
public class DetalleRevisionPrioridadController {

    @Autowired
    private IDetalleRevisionPrioridad service;

    @GetMapping
    public List<DetalleRevisionPrioridad> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public DetalleRevisionPrioridad buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public DetalleRevisionPrioridad guardar(
            @RequestBody DetalleRevisionPrioridad detalle) {
        return service.guardar(detalle);
    }

    @PutMapping("/{id}")
    public DetalleRevisionPrioridad actualizar(
            @PathVariable Integer id,
            @RequestBody DetalleRevisionPrioridad detalle) {
        return service.actualizar(id, detalle);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}