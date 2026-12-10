package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the perfil_usuario database table.
 * 
 */
@Entity
@Table(name="perfil_usuario")
@NamedQuery(name="PerfilUsuario.findAll", query="SELECT p FROM PerfilUsuario p")
public class PerfilUsuario implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_perfil")
	private int idPerfil;

	private String descripcion;

	@Column(name="fecha_actualizacion")
	private String fechaActualizacion;

	@Column(name="minutos_sueno")
	private int minutosSueno;

	//bi-directional many-to-one association to Usuario
	@ManyToOne
@JoinColumn(name="id_usuario")
	private Usuario usuario;

	public PerfilUsuario() {
	}

	public int getIdPerfil() {
		return this.idPerfil;
	}

	public void setIdPerfil(int idPerfil) {
		this.idPerfil = idPerfil;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getFechaActualizacion() {
		return this.fechaActualizacion;
	}

	public void setFechaActualizacion(String fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}

	public int getMinutosSueno() {
		return this.minutosSueno;
	}

	public void setMinutosSueno(int minutosSueno) {
		this.minutosSueno = minutosSueno;
	}

	public Usuario getUsuario() {
		return this.usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

}