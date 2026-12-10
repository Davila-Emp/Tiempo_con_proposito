package co.edu.ue.interfaces;

import java.util.List;
import co.edu.ue.entity.PlanBloque;

public interface IPlanBloque {

    List<PlanBloque> listar();

    PlanBloque buscar(Integer id);

    PlanBloque guardar(PlanBloque bloque);

    PlanBloque actualizar(Integer id, PlanBloque bloque);

    void eliminar(Integer id);
}