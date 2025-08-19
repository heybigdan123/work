package mx.ine.bitacora.as.impl;

import java.io.File;
import java.util.Date;
import mx.ine.bitacora.as.ASBitacoraInterface;
import mx.ine.bitacora.bo.BOBitacoraInterface;
import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;
import mx.ine.bitacora.exceptions.GlusterFallido;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;
import mx.ine.bitacora.pao.PAOAdminBitAccesosInt;
import mx.ine.bitacora.pao.PAOAdminBitacorasInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Scope("prototype")
@Service("asBitacora")
public class ASBitacoraImpl implements ASBitacoraInterface {
  @Autowired
  @Qualifier("paoAdminBitacora")
  private PAOAdminBitacorasInterface paoAdminBitacora;
  
  @Autowired
  @Qualifier("paoAdminBitAccesos")
  private PAOAdminBitAccesosInt paoAdminBitAccesosInt;
  
  @Autowired
  @Qualifier("boBitacora")
  private BOBitacoraInterface boBitacora;
  
  @Transactional(value = "transactionManager", propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = {Exception.class})
  public DTORespuestaProc insertarBitacora(ModelBitacoraRequest datosEntrada) throws GlusterFallido, BasesDatosFallida {
    Date fechaActual = new Date();
    DTOBitacoraReportes dtoBitacora = new DTOBitacoraReportes();
    StringBuilder datosBitacora = new StringBuilder();
    dtoBitacora = this.boBitacora.prepararDatosProc(datosEntrada);
    datosBitacora = this.boBitacora.crearEstructuraJsonBD(datosEntrada, fechaActual);
    DTORespuestaProc resultadoProc = this.paoAdminBitacora.ejecutarProcBitacora(dtoBitacora, datosBitacora);
    return resultadoProc;
  }
  
  @Transactional(value = "transactionManager", propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = {Exception.class})
  public DTORespuestaProc insertarBitacoraAccesos(ModelAccModRequest datosBitacoraAccesos) throws  BasesDatosFallida {
	  DTOBitAccesosMod dtoBitacoraAccesos = new DTOBitAccesosMod();
    StringBuilder datosBitacora = new StringBuilder();
    dtoBitacoraAccesos = this.boBitacora.prepararDatosProcAccesos(datosBitacoraAccesos);
    DTORespuestaProc resultadoProc = this.paoAdminBitAccesosInt.ejecutarProcBitacoraAccesos(dtoBitacoraAccesos, datosBitacora);
    return resultadoProc;
  }
  
  public void guardarGluster(StringBuilder datosBitacora, ModelBitacoraRequest dto, Date fechaActual) throws GlusterFallido {
    StringBuilder rutaArchivo = new StringBuilder();
    StringBuilder nombreArchivo = new StringBuilder(File.separator + dto.getNombreUsuarioConsulta() + ".json");
    rutaArchivo = this.boBitacora.generarRutaArchivo(dto, fechaActual);
    this.boBitacora.guardarArchivo(datosBitacora, rutaArchivo.toString(), nombreArchivo.toString());
  }
}
