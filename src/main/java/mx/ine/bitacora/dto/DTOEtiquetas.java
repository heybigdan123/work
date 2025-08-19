package mx.ine.bitacora.dto;

import java.io.Serializable;

public class DTOEtiquetas implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5706620187736211490L; 
	
	private Integer idProceso;
    
    private Integer idDetalle;
    
	private Integer idEstado;
    
    private Integer idDistrito;
    
    private Integer idParticipacion;
    
    private String	etiqueta;

	public Integer getIdProceso() {
		return idProceso;
	}

	public void setIdProceso(Integer idProceso) {
		this.idProceso = idProceso;
	}

	public Integer getIdDetalle() {
		return idDetalle;
	}

	public void setIdDetalle(Integer idDetalle) {
		this.idDetalle = idDetalle;
	}

	public Integer getIdEstado() {
		return idEstado;
	}

	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}

	public Integer getIdDistrito() {
		return idDistrito;
	}

	public void setIdDistrito(Integer idDistrito) {
		this.idDistrito = idDistrito;
	}

	public Integer getIdParticipacion() {
		return idParticipacion;
	}

	public void setIdParticipacion(Integer idParticipacion) {
		this.idParticipacion = idParticipacion;
	}

	public String getEtiqueta() {
		return etiqueta;
	}

	public void setEtiqueta(String etiqueta) {
		this.etiqueta = etiqueta;
	}

	@Override
	public String toString() {
		return "DTOEtiquetas [idProceso=" + idProceso + ", idDetalle=" + idDetalle + ", idEstado=" + idEstado
				+ ", idDistrito=" + idDistrito + ", idParticipacion=" + idParticipacion + ", etiqueta=" + etiqueta
				+ "]";
	}
    
    
    
    
    


}
