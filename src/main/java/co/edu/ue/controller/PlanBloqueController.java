package co.edu.ue.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import co.edu.ue.entity.PlanBloque;
import co.edu.ue.interfaces.IPlanBloque;

@RestController
@RequestMapping("/planbloque")
public class PlanBloqueController {

    @Autowired
    private IPlanBloque service;

    @GetMapping
    public List<PlanBloque> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PlanBloque buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public PlanBloque guardar(@RequestBody PlanBloque bloque) {
        return service.guardar(bloque);
    }

    @PutMapping("/{id}")
    public PlanBloque actualizar(@PathVariable Integer id,
            @RequestBody PlanBloque bloque) {
        return service.actualizar(id, bloque);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}