package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the semana database table.
 * 
 */
@Entity
@NamedQuery(name="Semana.findAll", query="SELECT s FROM Semana s")
public class Semana implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_semana")
	private int idSemana;

	private String estado;

	@Column(name="fecha_creacion")
	private String fechaCreacion;

	@Column(name="fecha_fin")
	private String fechaFin;

	@Column(name="fecha_inicio")
	private String fechaInicio;

	//bi-directional many-to-one association to Dia
	@OneToMany(mappedBy="semana")
	@JsonIgnore
	private List<Dia> dias;

	//bi-directional many-to-one association to Prioridad
	@OneToMany(mappedBy="semana")
	@JsonIgnore
	private List<Prioridad> prioridads;

	//bi-directional many-to-one association to RevisionSemanal
	@OneToMany(mappedBy="semana")
	@JsonIgnore
	private List<RevisionSemanal> revisionSemanals;

	//bi-directional many-to-one association to Usuario
	@ManyToOne
@JoinColumn(name="id_usuario")
	private Usuario usuario;

	public Semana() {
	}

	public int getIdSemana() {
		return this.idSemana;
	}

	public void setIdSemana(int idSemana) {
		this.idSemana = idSemana;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(String fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getFechaFin() {
		return this.fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getFechaInicio() {
		return this.fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public List<Dia> getDias() {
		return this.dias;
	}

	public void setDias(List<Dia> dias) {
		this.dias = dias;
	}

	public Dia addDia(Dia dia) {
		getDias().add(dia);
		dia.setSemana(this);

		return dia;
	}

	public Dia removeDia(Dia dia) {
		getDias().remove(dia);
		dia.setSemana(null);

		return dia;
	}

	public List<Prioridad> getPrioridads() {
		return this.prioridads;
	}

	public void setPrioridads(List<Prioridad> prioridads) {
		this.prioridads = prioridads;
	}

	public Prioridad addPrioridad(Prioridad prioridad) {
		getPrioridads().add(prioridad);
		prioridad.setSemana(this);

		return prioridad;
	}

	public Prioridad removePrioridad(Prioridad prioridad) {
		getPrioridads().remove(prioridad);
		prioridad.setSemana(null);

		return prioridad;
	}

	public List<RevisionSemanal> getRevisionSemanals() {
		return this.revisionSemanals;
	}

	public void setRevisionSemanals(List<RevisionSemanal> revisionSemanals) {
		this.revisionSemanals = revisionSemanals;
	}

	public RevisionSemanal addRevisionSemanal(RevisionSemanal revisionSemanal) {
		getRevisionSemanals().add(revisionSemanal);
		revisionSemanal.setSemana(this);

		return revisionSemanal;
	}

	public RevisionSemanal removeRevisionSemanal(RevisionSemanal revisionSemanal) {
		getRevisionSemanals().remove(revisionSemanal);
		revisionSemanal.setSemana(null);

		return revisionSemanal;
	}

	public Usuario getUsuario() {
		return this.usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

}