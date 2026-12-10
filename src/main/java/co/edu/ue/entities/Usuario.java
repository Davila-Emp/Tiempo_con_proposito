package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the usuario database table.
 * 
 */
@Entity
@NamedQuery(name="Usuario.findAll", query="SELECT u FROM Usuario u")
public class Usuario implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_usuario")
	private int idUsuario;

	private String apellido;

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String contrasena;

	private String correo;

	private int estado;

	@Column(name="fecha_registro")
	private String fechaRegistro;

	private String nombre;

	//bi-directional many-to-one association to Actividad
	@OneToMany(mappedBy="usuario")
	@JsonIgnore
	private List<Actividad> actividads;

	//bi-directional many-to-one association to CompromisoFijo
	@OneToMany(mappedBy="usuario")
	@JsonIgnore
	private List<CompromisoFijo> compromisoFijos;

	//bi-directional many-to-one association to PerfilUsuario
	@OneToMany(mappedBy="usuario")
	@JsonIgnore
	private List<PerfilUsuario> perfilUsuarios;

	//bi-directional many-to-one association to Semana
	@OneToMany(mappedBy="usuario")
	@JsonIgnore
	private List<Semana> semanas;

	public Usuario() {
	}

	public int getIdUsuario() {
		return this.idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getApellido() {
		return this.apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getContrasena() {
		return this.contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getCorreo() {
		return this.correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public int getEstado() {
		return this.estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}

	public String getFechaRegistro() {
		return this.fechaRegistro;
	}

	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Actividad> getActividads() {
		return this.actividads;
	}

	public void setActividads(List<Actividad> actividads) {
		this.actividads = actividads;
	}

	public Actividad addActividad(Actividad actividad) {
		getActividads().add(actividad);
		actividad.setUsuario(this);

		return actividad;
	}

	public Actividad removeActividad(Actividad actividad) {
		getActividads().remove(actividad);
		actividad.setUsuario(null);

		return actividad;
	}

	public List<CompromisoFijo> getCompromisoFijos() {
		return this.compromisoFijos;
	}

	public void setCompromisoFijos(List<CompromisoFijo> compromisoFijos) {
		this.compromisoFijos = compromisoFijos;
	}

	public CompromisoFijo addCompromisoFijo(CompromisoFijo compromisoFijo) {
		getCompromisoFijos().add(compromisoFijo);
		compromisoFijo.setUsuario(this);

		return compromisoFijo;
	}

	public CompromisoFijo removeCompromisoFijo(CompromisoFijo compromisoFijo) {
		getCompromisoFijos().remove(compromisoFijo);
		compromisoFijo.setUsuario(null);

		return compromisoFijo;
	}

	public List<PerfilUsuario> getPerfilUsuarios() {
		return this.perfilUsuarios;
	}

	public void setPerfilUsuarios(List<PerfilUsuario> perfilUsuarios) {
		this.perfilUsuarios = perfilUsuarios;
	}

	public PerfilUsuario addPerfilUsuario(PerfilUsuario perfilUsuario) {
		getPerfilUsuarios().add(perfilUsuario);
		perfilUsuario.setUsuario(this);

		return perfilUsuario;
	}

	public PerfilUsuario removePerfilUsuario(PerfilUsuario perfilUsuario) {
		getPerfilUsuarios().remove(perfilUsuario);
		perfilUsuario.setUsuario(null);

		return perfilUsuario;
	}

	public List<Semana> getSemanas() {
		return this.semanas;
	}

	public void setSemanas(List<Semana> semanas) {
		this.semanas = semanas;
	}

	public Semana addSemana(Semana semana) {
		getSemanas().add(semana);
		semana.setUsuario(this);

		return semana;
	}

	public Semana removeSemana(Semana semana) {
		getSemanas().remove(semana);
		semana.setUsuario(null);

		return semana;
	}

}