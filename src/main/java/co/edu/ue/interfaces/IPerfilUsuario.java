package co.edu.ue.interfaces;

import java.util.List;
import co.edu.ue.entity.PerfilUsuario;

public interface IPerfilUsuario {

    List<PerfilUsuario> listar();

    PerfilUsuario buscar(Integer id);

    PerfilUsuario guardar(PerfilUsuario perfil);

    PerfilUsuario actualizar(Integer id, PerfilUsuario perfil);

    void eliminar(Integer id);
}