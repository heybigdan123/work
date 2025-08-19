package mx.ine.bitacora.exceptions;

import mx.ine.bitacora.util.Constantes;

public class BasesDatosFallida extends Exception{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3992304987550075509L;

	
	public BasesDatosFallida(String message, Integer codigoError) {
		super(message);
		this.codigoError = Constantes.COD_4;
		this.mensaje = Constantes.CODIGO_4;
	}
	
	public BasesDatosFallida(String message) {
		super(message);
		this.codigoError = Constantes.COD_4;
		this.mensaje = Constantes.CODIGO_4;
	}
	String mensaje;
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	
	Integer codigoError;
	

	public Integer getCodigoError() {
		return codigoError;
	}

	public void setCodigoError(Integer codigoError) {
		this.codigoError = codigoError;
	}

	
}
