package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the dia database table.
 * 
 */
@Entity
@NamedQuery(name="Dia.findAll", query="SELECT d FROM Dia d")
public class Dia implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_dia")
	private int idDia;

	private String fecha;

	@Column(name="nombre_dia")
	private String nombreDia;

	//bi-directional many-to-one association to Actividad
	@OneToMany(mappedBy="dia")
	@JsonIgnore
	private List<Actividad> actividads;

	//bi-directional many-to-one association to CompromisoProgramado
	@OneToMany(mappedBy="dia")
	@JsonIgnore
	private List<CompromisoProgramado> compromisoProgramados;

	//bi-directional many-to-one association to Semana
	@ManyToOne
@JoinColumn(name="id_semana")
	private Semana semana;

	//bi-directional many-to-one association to PlanBloque
	@OneToMany(mappedBy="dia")
	@JsonIgnore
	private List<PlanBloque> planBloques;

	//bi-directional many-to-one association to PresupuestoDiario
	@OneToMany(mappedBy="dia")
	@JsonIgnore
	private List<PresupuestoDiario> presupuestoDiarios;

	public Dia() {
	}

	public int getIdDia() {
		return this.idDia;
	}

	public void setIdDia(int idDia) {
		this.idDia = idDia;
	}

	public String getFecha() {
		return this.fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getNombreDia() {
		return this.nombreDia;
	}

	public void setNombreDia(String nombreDia) {
		this.nombreDia = nombreDia;
	}

	public List<Actividad> getActividads() {
		return this.actividads;
	}

	public void setActividads(List<Actividad> actividads) {
		this.actividads = actividads;
	}

	public Actividad addActividad(Actividad actividad) {
		getActividads().add(actividad);
		actividad.setDia(this);

		return actividad;
	}

	public Actividad removeActividad(Actividad actividad) {
		getActividads().remove(actividad);
		actividad.setDia(null);

		return actividad;
	}

	public List<CompromisoProgramado> getCompromisoProgramados() {
		return this.compromisoProgramados;
	}

	public void setCompromisoProgramados(List<CompromisoProgramado> compromisoProgramados) {
		this.compromisoProgramados = compromisoProgramados;
	}

	public CompromisoProgramado addCompromisoProgramado(CompromisoProgramado compromisoProgramado) {
		getCompromisoProgramados().add(compromisoProgramado);
		compromisoProgramado.setDia(this);

		return compromisoProgramado;
	}

	public CompromisoProgramado removeCompromisoProgramado(CompromisoProgramado compromisoProgramado) {
		getCompromisoProgramados().remove(compromisoProgramado);
		compromisoProgramado.setDia(null);

		return compromisoProgramado;
	}

	public Semana getSemana() {
		return this.semana;
	}

	public void setSemana(Semana semana) {
		this.semana = semana;
	}

	public List<PlanBloque> getPlanBloques() {
		return this.planBloques;
	}

	public void setPlanBloques(List<PlanBloque> planBloques) {
		this.planBloques = planBloques;
	}

	public PlanBloque addPlanBloque(PlanBloque planBloque) {
		getPlanBloques().add(planBloque);
		planBloque.setDia(this);

		return planBloque;
	}

	public PlanBloque removePlanBloque(PlanBloque planBloque) {
		getPlanBloques().remove(planBloque);
		planBloque.setDia(null);

		return planBloque;
	}

	public List<PresupuestoDiario> getPresupuestoDiarios() {
		return this.presupuestoDiarios;
	}

	public void setPresupuestoDiarios(List<PresupuestoDiario> presupuestoDiarios) {
		this.presupuestoDiarios = presupuestoDiarios;
	}

	public PresupuestoDiario addPresupuestoDiario(PresupuestoDiario presupuestoDiario) {
		getPresupuestoDiarios().add(presupuestoDiario);
		presupuestoDiario.setDia(this);

		return presupuestoDiario;
	}

	public PresupuestoDiario removePresupuestoDiario(PresupuestoDiario presupuestoDiario) {
		getPresupuestoDiarios().remove(presupuestoDiario);
		presupuestoDiario.setDia(null);

		return presupuestoDiario;
	}

}