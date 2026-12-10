package co.edu.ue.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import co.edu.ue.entity.DetalleRevisionPrioridad;
import co.edu.ue.interfaces.IDetalleRevisionPrioridad;
import co.edu.ue.jpa.DetalleRevisionPrioridadJpa;

@Service
public class DetalleRevisionPrioridadService
        implements IDetalleRevisionPrioridad {

    @Autowired
    private DetalleRevisionPrioridadJpa jpa;

    public List<DetalleRevisionPrioridad> listar() {
        return jpa.findAll();
    }

    public DetalleRevisionPrioridad buscar(Integer id) {
        return jpa.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public DetalleRevisionPrioridad guardar(
            DetalleRevisionPrioridad detalle) {
        detalle.setId_detalle(null);
        return jpa.save(detalle);
    }

    public DetalleRevisionPrioridad actualizar(Integer id,
            DetalleRevisionPrioridad detalle) {
        buscar(id);
        detalle.setId_detalle(id);
        return jpa.save(detalle);
    }

    public void eliminar(Integer id) {
        buscar(id);
        jpa.deleteById(id);
    }
}