package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;

import co.edu.ue.entities.CompromisoProgramado;

public interface CompromisoProgramadoI {

    List<CompromisoProgramado> getListCompromisosProgramados();

    List<CompromisoProgramado> saveCompromisoProgramado(CompromisoProgramado compromiso);

    CompromisoProgramado updateCompromisoProgramado(CompromisoProgramado compromiso);

    Optional<CompromisoProgramado> getCompromisoProgramadoById(Integer id);

    List<CompromisoProgramado> removeCompromisoProgramado(Integer id);
}
