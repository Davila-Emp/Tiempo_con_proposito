package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.*;


/**
 * The persistent class for the plan_bloque database table.
 * 
 */
@Entity
@Table(name="plan_bloque")
@NamedQuery(name="PlanBloque.findAll", query="SELECT p FROM PlanBloque p")
public class PlanBloque implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_bloque")
	private int idBloque;

	private String estado;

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

	public PlanBloque() {
	}

	public int getIdBloque() {
		return this.idBloque;
	}

	public void setIdBloque(int idBloque) {
		this.idBloque = idBloque;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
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

}