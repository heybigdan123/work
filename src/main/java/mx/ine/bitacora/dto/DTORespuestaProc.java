package mx.ine.bitacora.dto;

import java.io.Serializable;

public class DTORespuestaProc implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8478531973970989496L;
	
	
	Integer codigoRespProc;
	String mensajeRespProc;
	public Integer getCodigoRespProc() {
		return codigoRespProc;
	}
	public void setCodigoRespProc(Integer codigoRespProc) {
		this.codigoRespProc = codigoRespProc;
	}
	public String getMensajeRespProc() {
		return mensajeRespProc;
	}
	public void setMensajeRespProc(String mensajeRespProc) {
		this.mensajeRespProc = mensajeRespProc;
	}
	
	

}
