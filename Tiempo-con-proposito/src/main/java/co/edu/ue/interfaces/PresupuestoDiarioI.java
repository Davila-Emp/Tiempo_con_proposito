package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.PresupuestoDiario;

public interface PresupuestoDiarioI {

    List<PresupuestoDiario> getListPresupuestosDiarios();

    List<PresupuestoDiario> savePresupuestoDiario(PresupuestoDiario presupuesto);

    PresupuestoDiario updatePresupuestoDiario(PresupuestoDiario presupuesto);

    Optional<PresupuestoDiario> getPresupuestoDiarioById(Integer id);

    List<PresupuestoDiario> removePresupuestoDiario(Integer id);
}
