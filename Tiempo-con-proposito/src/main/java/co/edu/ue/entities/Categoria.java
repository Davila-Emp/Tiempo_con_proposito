package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the categoria database table.
 * 
 */
@Entity
@NamedQuery(name="Categoria.findAll", query="SELECT c FROM Categoria c")
public class Categoria implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_categoria")
	private int idCategoria;

	private String color;

	private String descripcion;

	private int estado;

	private String nombre;

	//bi-directional many-to-one association to Actividad
	@OneToMany(mappedBy="categoria")
	private List<Actividad> actividads;

	//bi-directional many-to-one association to PlanBloque
	@OneToMany(mappedBy="categoria")
	private List<PlanBloque> planBloques;

	public Categoria() {
	}

	public int getIdCategoria() {
		return this.idCategoria;
	}

	public void setIdCategoria(int idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getColor() {
		return this.color;
	}

	public void setColor(String color) {
		this.color = color;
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
		actividad.setCategoria(this);

		return actividad;
	}

	public Actividad removeActividad(Actividad actividad) {
		getActividads().remove(actividad);
		actividad.setCategoria(null);

		return actividad;
	}

	public List<PlanBloque> getPlanBloques() {
		return this.planBloques;
	}

	public void setPlanBloques(List<PlanBloque> planBloques) {
		this.planBloques = planBloques;
	}

	public PlanBloque addPlanBloque(PlanBloque planBloque) {
		getPlanBloques().add(planBloque);
		planBloque.setCategoria(this);

		return planBloque;
	}

	public PlanBloque removePlanBloque(PlanBloque planBloque) {
		getPlanBloques().remove(planBloque);
		planBloque.setCategoria(null);

		return planBloque;
	}

}