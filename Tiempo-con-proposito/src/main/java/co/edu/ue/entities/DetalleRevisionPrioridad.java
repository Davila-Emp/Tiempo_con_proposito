package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the detalle_revision_prioridad database table.
 * 
 */
@Entity
@Table(name="detalle_revision_prioridad")
@NamedQuery(name="DetalleRevisionPrioridad.findAll", query="SELECT d FROM DetalleRevisionPrioridad d")
public class DetalleRevisionPrioridad implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_detalle")
	private int idDetalle;

	@Column(name="minutos_ejecutados")
	private int minutosEjecutados;

	@Column(name="minutos_planeados")
	private int minutosPlaneados;

	private String observacion;

	@Column(name="porcentaje_cumplimiento")
	private int porcentajeCumplimiento;

	//bi-directional many-to-one association to Prioridad
	@ManyToOne
@JoinColumn(name="id_prioridad")
	private Prioridad prioridad;

	//bi-directional many-to-one association to RevisionSemanal
	@ManyToOne
@JoinColumn(name="id_revision")
	private RevisionSemanal revisionSemanal;

	public DetalleRevisionPrioridad() {
	}

	public int getIdDetalle() {
		return this.idDetalle;
	}

	public void setIdDetalle(int idDetalle) {
		this.idDetalle = idDetalle;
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

	public String getObservacion() {
		return this.observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public int getPorcentajeCumplimiento() {
		return this.porcentajeCumplimiento;
	}

	public void setPorcentajeCumplimiento(int porcentajeCumplimiento) {
		this.porcentajeCumplimiento = porcentajeCumplimiento;
	}

	public Prioridad getPrioridad() {
		return this.prioridad;
	}

	public void setPrioridad(Prioridad prioridad) {
		this.prioridad = prioridad;
	}

	public RevisionSemanal getRevisionSemanal() {
		return this.revisionSemanal;
	}

	public void setRevisionSemanal(RevisionSemanal revisionSemanal) {
		this.revisionSemanal = revisionSemanal;
	}

}