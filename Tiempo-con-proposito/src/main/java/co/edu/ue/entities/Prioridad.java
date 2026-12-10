package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the prioridad database table.
 * 
 */
@Entity
@NamedQuery(name="Prioridad.findAll", query="SELECT p FROM Prioridad p")
public class Prioridad implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_prioridad")
	private int idPrioridad;

	private String descripcion;

	private int estado;

	@Column(name="minutos_planeados")
	private int minutosPlaneados;

	@Column(name="nivel_importancia")
	private int nivelImportancia;

	private String nombre;

	//bi-directional many-to-one association to Actividad
	@OneToMany(mappedBy="prioridad")
	@JsonIgnore
	private List<Actividad> actividads;

	//bi-directional many-to-one association to DetalleRevisionPrioridad
	@OneToMany(mappedBy="prioridad")
	@JsonIgnore
	private List<DetalleRevisionPrioridad> detalleRevisionPrioridads;

	//bi-directional many-to-one association to PlanBloque
	@OneToMany(mappedBy="prioridad")
	@JsonIgnore
	private List<PlanBloque> planBloques;

	//bi-directional many-to-one association to Semana
	@ManyToOne
@JoinColumn(name="id_semana")
	private Semana semana;

	public Prioridad() {
	}

	public int getIdPrioridad() {
		return this.idPrioridad;
	}

	public void setIdPrioridad(int idPrioridad) {
		this.idPrioridad = idPrioridad;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getEstado() {
		return this.estado;
	}

	public void setEstado(int estado) {
		this.estado = estado;
	}

	public int getMinutosPlaneados() {
		return this.minutosPlaneados;
	}

	public void setMinutosPlaneados(int minutosPlaneados) {
		this.minutosPlaneados = minutosPlaneados;
	}

	public int getNivelImportancia() {
		return this.nivelImportancia;
	}

	public void setNivelImportancia(int nivelImportancia) {
		this.nivelImportancia = nivelImportancia;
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
		actividad.setPrioridad(this);

		return actividad;
	}

	public Actividad removeActividad(Actividad actividad) {
		getActividads().remove(actividad);
		actividad.setPrioridad(null);

		return actividad;
	}

	public List<DetalleRevisionPrioridad> getDetalleRevisionPrioridads() {
		return this.detalleRevisionPrioridads;
	}

	public void setDetalleRevisionPrioridads(List<DetalleRevisionPrioridad> detalleRevisionPrioridads) {
		this.detalleRevisionPrioridads = detalleRevisionPrioridads;
	}

	public DetalleRevisionPrioridad addDetalleRevisionPrioridad(DetalleRevisionPrioridad detalleRevisionPrioridad) {
		getDetalleRevisionPrioridads().add(detalleRevisionPrioridad);
		detalleRevisionPrioridad.setPrioridad(this);

		return detalleRevisionPrioridad;
	}

	public DetalleRevisionPrioridad removeDetalleRevisionPrioridad(DetalleRevisionPrioridad detalleRevisionPrioridad) {
		getDetalleRevisionPrioridads().remove(detalleRevisionPrioridad);
		detalleRevisionPrioridad.setPrioridad(null);

		return detalleRevisionPrioridad;
	}

	public List<PlanBloque> getPlanBloques() {
		return this.planBloques;
	}

	public void setPlanBloques(List<PlanBloque> planBloques) {
		this.planBloques = planBloques;
	}

	public PlanBloque addPlanBloque(PlanBloque planBloque) {
		getPlanBloques().add(planBloque);
		planBloque.setPrioridad(this);

		return planBloque;
	}

	public PlanBloque removePlanBloque(PlanBloque planBloque) {
		getPlanBloques().remove(planBloque);
		planBloque.setPrioridad(null);

		return planBloque;
	}

	public Semana getSemana() {
		return this.semana;
	}

	public void setSemana(Semana semana) {
		this.semana = semana;
	}

}