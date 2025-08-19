package mx.ine.bitacora.helper;

import java.util.Optional;
import java.util.function.Predicate;

import org.jboss.logging.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.DatosRequeridos;
import mx.ine.bitacora.exceptions.NivelGeograficoIncosistente;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;
import mx.ine.bitacora.util.Constantes;
@Scope("prototype")
@Component("hlpBitacora")
public class HlpBitacoraImpl implements HlpBitacoraInterface{

	
	private static final long serialVersionUID = 9154735729683378967L;

	@Override
	public boolean esIgualCero(Integer variableInteger) {
		return !Optional.of(variableInteger).isPresent() && variableInteger == 0;
	}

	@Override
	public boolean isPresentString(String cadena) {
	
		return Optional.ofNullable(cadena).filter(Predicate.not(String::isEmpty)).isPresent();
	}

	@Override
	public boolean isPresentInteger(Integer entero) {
		return Optional.ofNullable(entero).isPresent();
	}

	@Override
	public void validarParametrosPrincipales(ModelBitacoraRequest dto) throws DatosRequeridos {
		/*Validación de  parametros principales*/
		boolean error 		= false;
				
		if(!isPresentInteger(dto.getIdProcesoElectoral())) { error = true;}
		else if(!isPresentInteger(dto.getIdDetalleProceso())) {error = true;}
		else if(!isPresentInteger(dto.getIdSistema())) {error = true;}
		else if(!isPresentString(dto.getNombreUsuarioConsulta())) {error = true;}
		else if(!isPresentInteger(dto.getIdEstadoUsuarioConsulta())) {error = true;}
		else if(!isPresentInteger(dto.getIdDistritoUsuarioConsulta())) {error = true;}
		else if(!isPresentString(dto.getRolUsuario())) {error = true;}
//		else if(!isPresentInteger(dto.getIdModulo())) {error = true;}
		else if(dto.getIdModulo()==null) {error = true;}
		else if(!isPresentString(dto.getNombreReporte())) {error = true;}
		else if(!isPresentString(dto.getTipoReporte())) {error = true;}
		else if(!isPresentString(dto.getNivelGeografico())) {error = true;}
		else if(!isPresentString(dto.getTipoFormato())) {error = true;}
		else if(!isPresentString(dto.getVotoMexResExt())) {error = true;}
		
		if(error) {
			throw new DatosRequeridos(Constantes.CODIGO_1);
		}
	}
	
	
	@Override
	public void validarParametrosAccesos(ModelAccModRequest dto) throws DatosRequeridos {
		/*Validación de  parametros principales*/
		boolean error 		= false;
				
		if(!isPresentInteger(dto.getIdProcesoElectoral())) { error = true;}
		else if(!isPresentInteger(dto.getIdDetalleProceso())) {error = true;}
		else if(!isPresentInteger(dto.getIdSistema())) {error = true;}
		else if(!isPresentInteger(dto.getIdEstado())) {error = true;}
		else if(!isPresentInteger(dto.getIdDistrito())) {error = true;}
		else if(!isPresentString(dto.getUsuarioSistema())) {error = true;}
		else if(!isPresentString(dto.getRolUsuario())) {error = true;}
		else if(!isPresentString(dto.getNivelGeografico())) {error = true;}
		else if(!isPresentString(dto.getVista())) {error = true;}
		else if(!isPresentString(dto.getModulo())) {error = true;}
		else if(!isPresentString(dto.getIpUsuario())) {error = true;}
		
		if(error) {
			throw new DatosRequeridos(Constantes.CODIGO_1);
		}
	}
	

	@Override
	public void validarParametrosNivelGeografico(ModelBitacoraRequest dto) throws NivelGeograficoIncosistente {
		
		boolean error 		= false;
		
		
		boolean idEstadoIgualCero 			= esIgualCero(dto.getIdEstado());
		boolean idDistritoFederalIgualCero 	= esIgualCero(dto.getIdDistritoFederal());
		boolean idDistritoLocalIgualCero 	= esIgualCero(dto.getIdDistritoLocal());
		boolean idMunicipioIgualCero 		= esIgualCero(dto.getIdMunicipio());
		boolean idAREIgualCero 				= esIgualCero(dto.getIdAreaResponsabilidad());
		boolean numAREIgualCero 			= esIgualCero(dto.getNumeroAreaResponsabilidad());
		boolean idZOREIgualCero 			= esIgualCero(dto.getIdZonaResponsabilidad());
		boolean numZOREIgualCero 			= esIgualCero(dto.getNumeroZonaResponsabilidad());
		
		if(dto.getNivelGeografico().equalsIgnoreCase("OC")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoFederalIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("JL")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoFederalIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("JD")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoFederalIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("JDL")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoLocalIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("M")) {
			if(!(!idEstadoIgualCero	&&	!idMunicipioIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("ARE")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoFederalIgualCero && !idAREIgualCero && !numAREIgualCero)) {error = true;}
		}else
		if(dto.getNivelGeografico().equalsIgnoreCase("ZORE")) {
			if(!(!idEstadoIgualCero	&&	!idDistritoFederalIgualCero && !idZOREIgualCero && !numZOREIgualCero)) {error = true;}
		}
		if(error) {
			throw new NivelGeograficoIncosistente(Constantes.CODIGO_2);
		}
	}
	
	
	public void imprimirLog(Logger logger, ModelBitacoraRequest entrada, Integer codigo, String mensaje, String detalleMensaje) {
		StringBuilder mensajeError = new StringBuilder();
		mensajeError.append("\n------------------------------------------------------------------------------")
					.append("\n                              Datos entrada                                   \n")
					.append(entrada.toString())
					.append("\n______________________________________________________________________________")
					.append("\nCodigo:\n")
					.append(codigo)
					.append("\nMensaje:\n")
					.append(mensaje)
					.append("\nDetalle mensaje:\n")
					.append(detalleMensaje)
					.append("\n------------------------------------------------------------------------------");
		logger.error(mensajeError.toString());
	}
	
	public void imprimirLog(Logger logger, ModelAccModRequest entrada, Integer codigo, String mensaje, String detalleMensaje) {
		StringBuilder mensajeError = new StringBuilder();
		mensajeError.append("\n------------------------------------------------------------------------------")
					.append("\n                              Datos entrada                                   \n")
					.append(entrada.toString())
					.append("\n______________________________________________________________________________")
					.append("\nCodigo:\n")
					.append(codigo)
					.append("\nMensaje:\n")
					.append(mensaje)
					.append("\nDetalle mensaje:\n")
					.append(detalleMensaje)
					.append("\n------------------------------------------------------------------------------");
		logger.error(mensajeError.toString());
	}
	
	
	public void imprimirLog(Logger logger, Integer codigo, String mensaje, String detalleMensaje) {
		StringBuilder mensajeError = new StringBuilder();
		mensajeError.append("\n------------------------------------------------------------------------------")
					.append("\nCodigo:\n")
					.append(codigo)
					.append("\nMensaje:\n")
					.append(mensaje)
					.append("\nDetalle mensaje:\n")
					.append(detalleMensaje)
					.append("\n------------------------------------------------------------------------------\n");
		logger.error(mensajeError.toString());
	}
	public String obteneTipoExito(DTORespuestaProc respuestaProc) {
		
		if(respuestaProc.getCodigoRespProc().intValue() == 1 || respuestaProc.getCodigoRespProc().intValue() == 2 || respuestaProc.getCodigoRespProc().intValue() == 3) {
			return Constantes.CODIGO__200_DETALLE1;
		}else {
			return Constantes.CODIGO__200_DETALLE2;
		}
	}
	
	

}
