package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the compromiso_fijo database table.
 * 
 */
@Entity
@Table(name="compromiso_fijo")
@NamedQuery(name="CompromisoFijo.findAll", query="SELECT c FROM CompromisoFijo c")
public class CompromisoFijo implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_compromiso")
	private int idCompromiso;

	private int activo;

	@Column(name="dias_semana")
	private String diasSemana;

	@Column(name="hora_fin")
	private String horaFin;

	@Column(name="hora_inicio")
	private String horaInicio;

	private String nombre;

	//bi-directional many-to-one association to TipoCompromiso
	@ManyToOne
@JoinColumn(name="id_tipo_compromiso")
	private TipoCompromiso tipoCompromiso;

	//bi-directional many-to-one association to Usuario
	@ManyToOne
@JoinColumn(name="id_usuario")
	private Usuario usuario;

	//bi-directional many-to-one association to CompromisoProgramado
	@OneToMany(mappedBy="compromisoFijo")
	@JsonIgnore
	private List<CompromisoProgramado> compromisoProgramados;

	public CompromisoFijo() {
	}

	public int getIdCompromiso() {
		return this.idCompromiso;
	}

	public void setIdCompromiso(int idCompromiso) {
		this.idCompromiso = idCompromiso;
	}

	public int getActivo() {
		return this.activo;
	}

	public void setActivo(int activo) {
		this.activo = activo;
	}

	public String getDiasSemana() {
		return this.diasSemana;
	}

	public void setDiasSemana(String diasSemana) {
		this.diasSemana = diasSemana;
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

	public TipoCompromiso getTipoCompromiso() {
		return this.tipoCompromiso;
	}

	public void setTipoCompromiso(TipoCompromiso tipoCompromiso) {
		this.tipoCompromiso = tipoCompromiso;
	}

	public Usuario getUsuario() {
		return this.usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<CompromisoProgramado> getCompromisoProgramados() {
		return this.compromisoProgramados;
	}

	public void setCompromisoProgramados(List<CompromisoProgramado> compromisoProgramados) {
		this.compromisoProgramados = compromisoProgramados;
	}

	public CompromisoProgramado addCompromisoProgramado(CompromisoProgramado compromisoProgramado) {
		getCompromisoProgramados().add(compromisoProgramado);
		compromisoProgramado.setCompromisoFijo(this);

		return compromisoProgramado;
	}

	public CompromisoProgramado removeCompromisoProgramado(CompromisoProgramado compromisoProgramado) {
		getCompromisoProgramados().remove(compromisoProgramado);
		compromisoProgramado.setCompromisoFijo(null);

		return compromisoProgramado;
	}

}