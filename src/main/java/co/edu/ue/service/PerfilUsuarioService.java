package co.edu.ue.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import co.edu.ue.entity.PerfilUsuario;
import co.edu.ue.interfaces.IPerfilUsuario;
import co.edu.ue.jpa.PerfilUsuarioJpa;

@Service
public class PerfilUsuarioService implements IPerfilUsuario {

    @Autowired
    private PerfilUsuarioJpa jpa;

    public List<PerfilUsuario> listar() {
        return jpa.findAll();
    }

    public PerfilUsuario buscar(Integer id) {
        return jpa.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public PerfilUsuario guardar(PerfilUsuario perfil) {
        perfil.setId_perfil(null);
        return jpa.save(perfil);
    }

    public PerfilUsuario actualizar(Integer id, PerfilUsuario perfil) {
        buscar(id);
        perfil.setId_perfil(id);
        return jpa.save(perfil);
    }

    public void eliminar(Integer id) {
        buscar(id);
        jpa.deleteById(id);
    }
}