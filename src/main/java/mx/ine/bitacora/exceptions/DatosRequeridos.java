package mx.ine.bitacora.exceptions;

import mx.ine.bitacora.util.Constantes;

public class DatosRequeridos extends Exception{

	/**
	 * 
	 */
	private static final long serialVersionUID = -9007689174806903508L;

	public DatosRequeridos(String message) {
		super(message);
		this.codigoError = Constantes.COD_1;
		this.mensaje = Constantes.CODIGO_1;
	}
	
	String mensaje;
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public DatosRequeridos(String message, Integer codigoError) {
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
