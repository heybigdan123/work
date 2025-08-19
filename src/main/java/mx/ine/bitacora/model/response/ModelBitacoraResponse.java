package mx.ine.bitacora.model.response;

import java.io.Serializable;

import mx.ine.bitacora.util.Constantes;

public class ModelBitacoraResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5106865132114474326L;
	
	Integer codigoRespuesta;
	
	String mensaje;
	String version;
	public Integer getCodigoRespuesta() {
		return codigoRespuesta;
	}

	public void setCodigoRespuesta(Integer codigoRespuesta) {
		this.codigoRespuesta = codigoRespuesta;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getVersion() {
		return Constantes.VERSION_WS_BITACORA;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	
	
	
	

}
