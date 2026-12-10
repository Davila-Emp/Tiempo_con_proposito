package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the revision_semanal database table.
 * 
 */
@Entity
@Table(name="revision_semanal")
@NamedQuery(name="RevisionSemanal.findAll", query="SELECT r FROM RevisionSemanal r")
public class RevisionSemanal implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_revision")
	private int idRevision;

	@Column(name="fecha_revision")
	private String fechaRevision;

	@Column(name="minutos_ejecutados")
	private int minutosEjecutados;

	@Column(name="minutos_planeados")
	private int minutosPlaneados;

	private String observaciones;

	@Column(name="porcentaje_cumplimiento")
	private int porcentajeCumplimiento;

	//bi-directional many-to-one association to DetalleRevisionPrioridad
	@OneToMany(mappedBy="revisionSemanal")
	@JsonIgnore
	private List<DetalleRevisionPrioridad> detalleRevisionPrioridads;

	//bi-directional many-to-one association to Semana
	@ManyToOne
@JoinColumn(name="id_semana")
	private Semana semana;

	public RevisionSemanal() {
	}

	public int getIdRevision() {
		return this.idRevision;
	}

	public void setIdRevision(int idRevision) {
		this.idRevision = idRevision;
	}

	public String getFechaRevision() {
		return this.fechaRevision;
	}

	public void setFechaRevision(String fechaRevision) {
		this.fechaRevision = fechaRevision;
	}

	public int getMinutosEjecutados() {
		return this.minutosEjecutados;
	}

	public void setMinutosEjecutados(int minutosEjecutados) {
		this.minutosEjecutados = minutosEjecutados;
	}

	public int getMinutosPlaneados() {
		return this.minutosPlaneados;
	}

	public void setMinutosPlaneados(int minutosPlaneados) {
		this.minutosPlaneados = minutosPlaneados;
	}

	public String getObservaciones() {
		return this.observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public int getPorcentajeCumplimiento() {
		return this.porcentajeCumplimiento;
	}

	public void setPorcentajeCumplimiento(int porcentajeCumplimiento) {
		this.porcentajeCumplimiento = porcentajeCumplimiento;
	}

	public List<DetalleRevisionPrioridad> getDetalleRevisionPrioridads() {
		return this.detalleRevisionPrioridads;
	}

	public void setDetalleRevisionPrioridads(List<DetalleRevisionPrioridad> detalleRevisionPrioridads) {
		this.detalleRevisionPrioridads = detalleRevisionPrioridads;
	}

	public DetalleRevisionPrioridad addDetalleRevisionPrioridad(DetalleRevisionPrioridad detalleRevisionPrioridad) {
		getDetalleRevisionPrioridads().add(detalleRevisionPrioridad);
		detalleRevisionPrioridad.setRevisionSemanal(this);

		return detalleRevisionPrioridad;
	}

	public DetalleRevisionPrioridad removeDetalleRevisionPrioridad(DetalleRevisionPrioridad detalleRevisionPrioridad) {
		getDetalleRevisionPrioridads().remove(detalleRevisionPrioridad);
		detalleRevisionPrioridad.setRevisionSemanal(null);

		return detalleRevisionPrioridad;
	}

	public Semana getSemana() {
		return this.semana;
	}

	public void setSemana(Semana semana) {
		this.semana = semana;
	}

}