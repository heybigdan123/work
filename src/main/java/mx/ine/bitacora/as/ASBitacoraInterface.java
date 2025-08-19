package mx.ine.bitacora.as;

import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;
import mx.ine.bitacora.exceptions.GlusterFallido;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;

public interface ASBitacoraInterface {
	public DTORespuestaProc insertarBitacora(ModelBitacoraRequest dto)throws GlusterFallido,BasesDatosFallida;
	public DTORespuestaProc insertarBitacoraAccesos(ModelAccModRequest dto)throws BasesDatosFallida;
	
}
