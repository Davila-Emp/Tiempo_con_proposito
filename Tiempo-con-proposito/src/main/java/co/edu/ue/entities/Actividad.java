package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the actividad database table.
 * 
 */
@Entity
@NamedQuery(name="Actividad.findAll", query="SELECT a FROM Actividad a")
public class Actividad implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_actividad")
	private int idActividad;

	private String descripcion;

	@Column(name="duracion_minutos")
	private int duracionMinutos;

	@Column(name="fecha_registro")
	private String fechaRegistro;

	@Column(name="hora_fin")
	private String horaFin;

	@Column(name="hora_inicio")
	private String horaInicio;

	private String nombre;

	//bi-directional many-to-one association to Categoria
	@ManyToOne
@JoinColumn(name="id_categoria")
	private Categoria categoria;

	//bi-directional many-to-one association to Dia
	@ManyToOne
@JoinColumn(name="id_dia")
	private Dia dia;

	//bi-directional many-to-one association to Prioridad
	@ManyToOne
@JoinColumn(name="id_prioridad")
	private Prioridad prioridad;

	//bi-directional many-to-one association to Usuario
	@ManyToOne
@JoinColumn(name="id_usuario")
	private Usuario usuario;

	//bi-directional many-to-one association to EvaluacionActividad
	@OneToMany(mappedBy="actividad")
	@JsonIgnore
	private List<EvaluacionActividad> evaluacionActividads;

	public Actividad() {
	}

	public int getIdActividad() {
		return this.idActividad;
	}

	public void setIdActividad(int idActividad) {
		this.idActividad = idActividad;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getDuracionMinutos() {
		return this.duracionMinutos;
	}

	public void setDuracionMinutos(int duracionMinutos) {
		this.duracionMinutos = duracionMinutos;
	}

	public String getFechaRegistro() {
		return this.fechaRegistro;
	}

	public void setFechaRegistro(String fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public String getHoraFin() {
		return this.horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}

	public String getHoraInicio() {
		return this.horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Categoria getCategoria() {
		return this.categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Dia getDia() {
		return this.dia;
	}

	public void setDia(Dia dia) {
		this.dia = dia;
	}

	public Prioridad getPrioridad() {
		return this.prioridad;
	}

	public void setPrioridad(Prioridad prioridad) {
		this.prioridad = prioridad;
	}

	public Usuario getUsuario() {
		return this.usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<EvaluacionActividad> getEvaluacionActividads() {
		return this.evaluacionActividads;
	}

	public void setEvaluacionActividads(List<EvaluacionActividad> evaluacionActividads) {
		this.evaluacionActividads = evaluacionActividads;
	}

	public EvaluacionActividad addEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
		getEvaluacionActividads().add(evaluacionActividad);
		evaluacionActividad.setActividad(this);

		return evaluacionActividad;
	}

	public EvaluacionActividad removeEvaluacionActividad(EvaluacionActividad evaluacionActividad) {
		getEvaluacionActividads().remove(evaluacionActividad);
		evaluacionActividad.setActividad(null);

		return evaluacionActividad;
	}

}