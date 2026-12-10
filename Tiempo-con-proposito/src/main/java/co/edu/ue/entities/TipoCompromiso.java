package co.edu.ue.entities;

import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the tipo_compromiso database table.
 * 
 */
@Entity
@Table(name="tipo_compromiso")
@NamedQuery(name="TipoCompromiso.findAll", query="SELECT t FROM TipoCompromiso t")
public class TipoCompromiso implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_tipo_compromiso")
	private int idTipoCompromiso;

	private String descripcion;

	private String nombre;

	//bi-directional many-to-one association to CompromisoFijo
	@OneToMany(mappedBy="tipoCompromiso")
	@JsonIgnore
	private List<CompromisoFijo> compromisoFijos;

	public TipoCompromiso() {
	}

	public int getIdTipoCompromiso() {
		return this.idTipoCompromiso;
	}

	public void setIdTipoCompromiso(int idTipoCompromiso) {
		this.idTipoCompromiso = idTipoCompromiso;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<CompromisoFijo> getCompromisoFijos() {
		return this.compromisoFijos;
	}

	public void setCompromisoFijos(List<CompromisoFijo> compromisoFijos) {
		this.compromisoFijos = compromisoFijos;
	}

	public CompromisoFijo addCompromisoFijo(CompromisoFijo compromisoFijo) {
		getCompromisoFijos().add(compromisoFijo);
		compromisoFijo.setTipoCompromiso(this);

		return compromisoFijo;
	}

	public CompromisoFijo removeCompromisoFijo(CompromisoFijo compromisoFijo) {
		getCompromisoFijos().remove(compromisoFijo);
		compromisoFijo.setTipoCompromiso(null);

		return compromisoFijo;
	}

}