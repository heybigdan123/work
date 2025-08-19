package mx.ine.bitacora.pao;

import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;

public interface PAOAdminBitAccesosInt {

	
	DTORespuestaProc ejecutarProcBitacoraAccesos(DTOBitAccesosMod paramDTOBitacoraReportes, StringBuilder paramStringBuilder) throws BasesDatosFallida;
}
