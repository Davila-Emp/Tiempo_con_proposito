package co.edu.ue.interfaces;

import java.util.List;
import co.edu.ue.entity.DetalleRevisionPrioridad;

public interface IDetalleRevisionPrioridad {

    List<DetalleRevisionPrioridad> listar();

    DetalleRevisionPrioridad buscar(Integer id);

    DetalleRevisionPrioridad guardar(DetalleRevisionPrioridad detalle);

    DetalleRevisionPrioridad actualizar(Integer id,
            DetalleRevisionPrioridad detalle);

    void eliminar(Integer id);
}