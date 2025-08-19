package mx.ine.bitacora.helper;

import java.io.Serializable;

import org.jboss.logging.Logger;

import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.DatosRequeridos;
import mx.ine.bitacora.exceptions.NivelGeograficoIncosistente;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;

public interface HlpBitacoraInterface extends Serializable{
	public boolean esIgualCero(Integer variableInteger);
	boolean isPresentString(String cadena);
	boolean isPresentInteger(Integer entero);
	public void validarParametrosPrincipales(ModelBitacoraRequest dto) throws DatosRequeridos;
	public void validarParametrosAccesos(ModelAccModRequest dto) throws DatosRequeridos;
	public void validarParametrosNivelGeografico(ModelBitacoraRequest dto) throws NivelGeograficoIncosistente ;
	public void imprimirLog(Logger logger, ModelBitacoraRequest entrada, Integer codigo, String mensaje, String detalleMensaje) ;
	public void imprimirLog(Logger logger, ModelAccModRequest entrada, Integer codigo, String mensaje, String detalleMensaje) ;
	public void imprimirLog(Logger logger, Integer codigo, String mensaje, String detalleMensaje) ;
	public String obteneTipoExito(DTORespuestaProc respuestaProc);
}
