package mx.ine.bitacora.ws.impl;

import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;

import mx.ine.bitacora.as.ASBitacoraInterface;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;
import mx.ine.bitacora.exceptions.DatosRequeridos;
import mx.ine.bitacora.exceptions.GlusterFallido;
import mx.ine.bitacora.exceptions.NivelGeograficoIncosistente;
import mx.ine.bitacora.helper.HlpBitacoraInterface;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;
import mx.ine.bitacora.model.response.ModelBitacoraResponse;
import mx.ine.bitacora.util.Constantes;
import mx.ine.bitacora.ws.WSBitacoraInterface;

@Scope("prototype")
@Component("wsBitacora")
public class WSBitacoraImpl implements WSBitacoraInterface {
  private static final Logger logger = Logger.getLogger(WSBitacoraImpl.class);
  
  @Autowired
  @Qualifier("hlpBitacora")
  private HlpBitacoraInterface hlpBitacora;
  
  @Autowired
  @Qualifier("asBitacora")
  private ASBitacoraInterface asBitacora;
  
  public ModelBitacoraResponse registrarBitacora(ModelBitacoraRequest entrada) {
    ModelBitacoraResponse response = new ModelBitacoraResponse();
    DTORespuestaProc respuestaProc = new DTORespuestaProc();
    try {
      this.hlpBitacora.validarParametrosPrincipales(entrada);
      this.hlpBitacora.validarParametrosNivelGeografico(entrada);
      respuestaProc = this.asBitacora.insertarBitacora(entrada);
      this.hlpBitacora.imprimirLog(logger, entrada, Constantes.COD_200, "Registro de bit\u00e1cora exit\u00F3so.", this.hlpBitacora.obteneTipoExito(respuestaProc));
      response.setCodigoRespuesta(Constantes.COD_200);
      response.setMensaje("Registro de bit\u00e1cora exit\u00F3so.");
    } catch (DatosRequeridos e) {
      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
      response.setCodigoRespuesta(e.getCodigoError());
      response.setMensaje(e.getMensaje());
    } catch (NivelGeograficoIncosistente e) {
      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
      response.setCodigoRespuesta(e.getCodigoError());
      response.setMensaje(e.getMensaje());
    } catch (GlusterFallido e) {
      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
      response.setCodigoRespuesta(e.getCodigoError());
      response.setMensaje(e.getMensaje());
    } catch (BasesDatosFallida e) {
      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
      response.setCodigoRespuesta(e.getCodigoError());
      response.setMensaje(e.getMensaje());
    } catch (Exception e) {
      this.hlpBitacora.imprimirLog(logger, entrada, Constantes.COD_400, "Ocurri\u00F3 un error.", e.getMessage());
      response.setCodigoRespuesta(Constantes.COD_400);
      response.setMensaje("Ocurri\u00F3 un error.");
    } 
    return response;
  }
  
  
  //Método para el registro de acceso a las vistas/modulos de los sistemas.
  public ModelBitacoraResponse registraAccMod(ModelAccModRequest entrada) {
	    ModelBitacoraResponse response = new ModelBitacoraResponse();
	    DTORespuestaProc respuestaProc = new DTORespuestaProc();
	    try {
	      this.hlpBitacora.validarParametrosAccesos(entrada);
	      respuestaProc = this.asBitacora.insertarBitacoraAccesos(entrada);
	      this.hlpBitacora.imprimirLog(logger, entrada, Constantes.COD_200, "Registro de bit\u00e1cora exit\u00F3so.", this.hlpBitacora.obteneTipoExito(respuestaProc));
	      response.setCodigoRespuesta(Constantes.COD_200);
	      response.setMensaje("Registro de bit\u00e1cora exit\u00F3so.");
	    } catch (DatosRequeridos e) {
	      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
	      response.setCodigoRespuesta(e.getCodigoError());
	      response.setMensaje(e.getMensaje());
	    } catch (BasesDatosFallida e) {
	      this.hlpBitacora.imprimirLog(logger, entrada, e.getCodigoError(), e.getMensaje(), e.getMessage());
	      response.setCodigoRespuesta(e.getCodigoError());
	      response.setMensaje(e.getMensaje());
	    } catch (Exception e) {
	      this.hlpBitacora.imprimirLog(logger, entrada, Constantes.COD_400, "Ocurri\u00F3 un error.", e.getMessage());
	      logger.info(e.toString());
	      response.setCodigoRespuesta(Constantes.COD_400);
	      response.setMensaje("Ocurri\u00F3 un error.");
	    } 
	    return response;
	  }
  
  
  
  
  
  
  
  @ExceptionHandler({HttpMessageNotReadableException.class})
    public ResponseEntity<ModelBitacoraResponse> handleAllOtherErrors(HttpMessageNotReadableException formatException) {
    ModelBitacoraResponse response = new ModelBitacoraResponse();
    this.hlpBitacora.imprimirLog(logger, Constantes.COD_400, "Ocurri\u00F3 un error.", formatException.getMessage());
    response.setCodigoRespuesta(Constantes.COD_400);
    response.setMensaje("Ocurri\u00F3 un error.");
    return new ResponseEntity<ModelBitacoraResponse>(response, HttpStatus.BAD_REQUEST);
 }
  
  public ModelBitacoraResponse getCert(ModelBitacoraRequest entrada) {
    return null;
  }
}
