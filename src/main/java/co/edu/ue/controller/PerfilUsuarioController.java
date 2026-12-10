package co.edu.ue.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import co.edu.ue.entity.PerfilUsuario;
import co.edu.ue.interfaces.IPerfilUsuario;

@RestController
@RequestMapping("/perfilusuario")
public class PerfilUsuarioController {

    @Autowired
    private IPerfilUsuario service;

    @GetMapping
    public List<PerfilUsuario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PerfilUsuario buscar(@PathVariable Integer id) {
        return service.buscar(id);
    }

    @PostMapping
    public PerfilUsuario guardar(@RequestBody PerfilUsuario perfil) {
        return service.guardar(perfil);
    }

    @PutMapping("/{id}")
    public PerfilUsuario actualizar(@PathVariable Integer id,
            @RequestBody PerfilUsuario perfil) {
        return service.actualizar(id, perfil);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}