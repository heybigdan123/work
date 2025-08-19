package mx.ine.bitacora.exceptions;

import mx.ine.bitacora.util.Constantes;

public class GlusterFallido extends Exception{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2675388837190071010L;

	public GlusterFallido(String message) {
		super(message);
		this.codigoError = Constantes.COD_3;
		this.mensaje = Constantes.CODIGO_3;
	}
	String mensaje;
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public GlusterFallido(String message, Integer codigoError) {
		super(message);
		this.codigoError = codigoError;
	}
	
	Integer codigoError;

	public Integer getCodigoError() {
		return codigoError;
	}

	public void setCodigoError(Integer codigoError) {
		this.codigoError = codigoError;
	}
}
