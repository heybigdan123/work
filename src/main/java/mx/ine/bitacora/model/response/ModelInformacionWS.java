package mx.ine.bitacora.model.response;

import java.io.Serializable;

import mx.ine.bitacora.util.Constantes;


public class ModelInformacionWS implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6722146105670713095L;
	
	/**
     * Fecha de la primera version
     */
    private String fecha = Constantes.FECHA_VERSION;

    /**
     * Numero de version
     */
    private String version = Constantes.VERSION;

    /**
     * Descripcion general del servicio o cambio
     */
    private String descripcion = Constantes.DESCRIPCION;

    /**
     * Fecha de la ultima actualizacion
     */
    private String actualizacion = Constantes.ACTUALIZACION;
    
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getActualizacion() {
        return actualizacion;
    }

    public void setActualizacion(String actualizacion) {
        this.actualizacion = actualizacion;
    }

}
