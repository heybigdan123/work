package mx.ine.bitacora.exceptions;

import mx.ine.bitacora.util.Constantes;

public class NivelGeograficoIncosistente extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = 8435127892501216064L;

	public NivelGeograficoIncosistente(String message) {
		super(message);
		this.codigoError = Constantes.COD_2;
		this.mensaje = Constantes.CODIGO_2;
	}
	String mensaje;
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public NivelGeograficoIncosistente(String message, Integer codigoError) {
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
