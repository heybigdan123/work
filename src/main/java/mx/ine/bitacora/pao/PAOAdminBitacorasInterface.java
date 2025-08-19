//package mx.ine.bitacora.pao;
//
//import java.util.List;
//
//import mx.ine.bitacora.dto.DTOBitacoraReportes;
//import mx.ine.bitacora.dto.DTORespuestaProc;
//import mx.ine.bitacora.exceptions.BasesDatosFallida;
//
//
//public interface PAOAdminBitacorasInterface {
//
//	/**
//	 * obtiene los datos para generar el reporte en html
//	 * @author Williams Antonio Pantoja Laces
//	 * 27/06/2017
//	 * 2017
//	 * @return
//	 * List<DTOProblematicaHtml>
//	 */
//	public  List<DTOBitacoraReportes> obtenerDatos(DTOBitacoraReportes dto, Integer tamanio)throws BasesDatosFallida;
//	public DTORespuestaProc ejecutarProcBitacora(DTOBitacoraReportes dto) throws BasesDatosFallida;
//}


package mx.ine.bitacora.pao;

import java.util.List;

import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;

public interface PAOAdminBitacorasInterface {
  List<DTOBitacoraReportes> obtenerDatos(DTOBitacoraReportes paramDTOBitacoraReportes, Integer paramInteger, StringBuilder paramStringBuilder) throws BasesDatosFallida;
  
  DTORespuestaProc ejecutarProcBitacora(DTOBitacoraReportes paramDTOBitacoraReportes, StringBuilder paramStringBuilder) throws BasesDatosFallida;
  
  
}