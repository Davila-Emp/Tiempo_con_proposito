package co.edu.ue.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import co.edu.ue.entity.PlanBloque;
import co.edu.ue.interfaces.IPlanBloque;
import co.edu.ue.jpa.PlanBloqueJpa;

@Service
public class PlanBloqueService implements IPlanBloque {

    @Autowired
    private PlanBloqueJpa jpa;

    public List<PlanBloque> listar() {
        return jpa.findAll();
    }

    public PlanBloque buscar(Integer id) {
        return jpa.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public PlanBloque guardar(PlanBloque bloque) {
        bloque.setId_bloque(null);
        return jpa.save(bloque);
    }

    public PlanBloque actualizar(Integer id, PlanBloque bloque) {
        buscar(id);
        bloque.setId_bloque(id);
        return jpa.save(bloque);
    }

    public void eliminar(Integer id) {
        buscar(id);
        jpa.deleteById(id);
    }
}