package mx.ine.bitacora.bo.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import mx.ine.bitacora.bo.BOBitacoraInterface;
import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraJson;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTOJsonBd;
import mx.ine.bitacora.exceptions.GlusterFallido;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;
import mx.ine.bitacora.util.Constantes;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("prototype")
@Component("boBitacora")
public class BOBitacoraImpl implements BOBitacoraInterface {
  private static final long serialVersionUID = -3183215266509699590L;
  
  public boolean crearCarpeta(File carpeta) {
    if (!carpeta.exists()) {
      if (carpeta.mkdir())
        return true; 
      return false;
    } 
    return true;
  }
  
  public StringBuilder generarRutaArchivo(ModelBitacoraRequest dto, Date fechaActual) {
    StringBuilder fechaActualFormato = new StringBuilder((new SimpleDateFormat("yyMMdd")).format(fechaActual));
////    StringBuilder rutaArchivo = (new StringBuilder(Constantes.RUTA_BITACORAS)).append("");
//    crearCarpeta(new File(rutaArchivo.toString()));
//    rutaArchivo.append(dto.getIdProcesoElectoral() + "");
//    crearCarpeta(new File(rutaArchivo.toString()));
//    rutaArchivo.append(File.separator).append(dto.getIdDetalleProceso() + "");
//    crearCarpeta(new File(rutaArchivo.toString()));
//    rutaArchivo.append(File.separator).append(dto.getIdSistema() + "");
//    crearCarpeta(new File(rutaArchivo.toString()));
//    rutaArchivo.append(File.separator).append(fechaActualFormato.toString());
//    crearCarpeta(new File(rutaArchivo.toString()));
//    return rutaArchivo;
    return null;
  }
  
  public DTOBitacoraJson creaRegistroJson(ModelBitacoraRequest dto, Date fechaActual) {
    DTOBitacoraJson objetoJson = new DTOBitacoraJson();
    objetoJson.setHora((new SimpleDateFormat("HH:mm:ss")).format(fechaActual));
    objetoJson.setIdReporte(dto.getIdModulo());
    objetoJson.setNombreReporte(dto.getNombreReporte());
    objetoJson.setTipoReporte(dto.getTipoReporte());
    objetoJson.setNivelGeografico(dto.getNivelGeografico());
    objetoJson.setTipoFormato(dto.getTipoFormato());
    objetoJson.setIdEstado(dto.getIdEstado());
    objetoJson.setNombreEstado(dto.getNombreEstado());
    objetoJson.setIdDistritoFederal(dto.getIdDistritoFederal());
    objetoJson.setNombreDistritoFederal(dto.getNombreDistritoFederal());
    objetoJson.setIdDistritoLocal(dto.getIdDistritoLocal());
    objetoJson.setNombreDistritoLocal(dto.getNombreDistritoLocal());
    objetoJson.setIdMunicipio(dto.getIdMunicipio());
    objetoJson.setNombreMunicipio(dto.getNombreMunicipio());
    objetoJson.setIdZonaResponsabilidad(dto.getIdZonaResponsabilidad());
    objetoJson.setNumeroZonaResponsabilidad(dto.getNumeroZonaResponsabilidad());
    objetoJson.setIdAreaResponsabilidad(dto.getIdAreaResponsabilidad());
    objetoJson.setNumeroAreaResponsabilidad(dto.getNumeroAreaResponsabilidad());
    objetoJson.setVMRE(dto.getVotoMexResExt());
    return objetoJson;
  }
  
  public DTOJsonBd creaRegistroJsonBD(ModelBitacoraRequest dto, Date fechaActual) {
    DTOJsonBd objetoJson = new DTOJsonBd();
    objetoJson.setFecha((new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(fechaActual));
    objetoJson.setNombreUsuarioConsulta(dto.getNombreUsuarioConsulta());
    objetoJson.setIdEstadoUsuarioConsulta(dto.getIdEstadoUsuarioConsulta());
    objetoJson.setIdDistritoUsuarioConsulta(dto.getIdDistritoUsuarioConsulta());
    objetoJson.setRolUsuario(dto.getRolUsuario());
    objetoJson.setIdDistritoLocal(dto.getIdDistritoLocal());
    objetoJson.setIdMunicipio(dto.getIdMunicipio());
    objetoJson.setIdZonaRespon(dto.getIdZonaResponsabilidad());
    objetoJson.setNoZonaResponsable(dto.getNumeroZonaResponsabilidad());
    objetoJson.setIdAreaResponsable(dto.getIdAreaResponsabilidad());
    objetoJson.setNoAreaResponsable(dto.getNumeroAreaResponsabilidad());
    objetoJson.setVmre(dto.getVotoMexResExt());
    return objetoJson;
  }
  
  public StringBuilder crearEstructuraJsonBD(ModelBitacoraRequest dto, Date fechaActual) {
    StringBuilder sb = new StringBuilder();
    ObjectMapper mapper = new ObjectMapper();
    DTOJsonBd objetoJson = creaRegistroJsonBD(dto, fechaActual);
    try {
      String jsonStr = mapper.writeValueAsString(objetoJson);
      sb.append(jsonStr);
    } catch (JsonProcessingException e) {
      e.printStackTrace();
    } 
    return sb;
  }
  
  public StringBuilder crearEstructuraJson(ModelBitacoraRequest dto, Date fechaActual) {
    StringBuilder sb = new StringBuilder();
    ObjectMapper mapper = new ObjectMapper();
    DTOBitacoraJson objetoJson = creaRegistroJson(dto, fechaActual);
    try {
      String jsonStr = mapper.writeValueAsString(objetoJson);
      sb.append(jsonStr);
    } catch (JsonProcessingException e) {
      e.printStackTrace();
    } 
    return sb;
  }
  
  public void guardarArchivo(StringBuilder datosBitacora, String ruta, String nombreArchivo) throws GlusterFallido {
    StringBuilder infoRespaldo = datosBitacora;
    FileWriter escribir = null;
    try {
      crearCarpeta(new File(ruta));
      escribir = new FileWriter(ruta + nombreArchivo, true);
      escribir.write(infoRespaldo.toString() + ",\n");
      escribir.flush();
      escribir.close();
    } catch (IOException e) {
      throw new GlusterFallido(e.getMessage());
    } 
  }
  
  public DTOBitacoraReportes prepararDatosProc(ModelBitacoraRequest datosEntrada) {
    DTOBitacoraReportes dtoBitacora = new DTOBitacoraReportes();
    dtoBitacora.setIdProcesoElectoral(datosEntrada.getIdProcesoElectoral());
    dtoBitacora.setIdDetalleProceso(datosEntrada.getIdDetalleProceso());
    dtoBitacora.setIdEstadoUsuarioConsulta(datosEntrada.getIdEstadoUsuarioConsulta());
    dtoBitacora.setIdDistritoUsuarioConsulta(datosEntrada.getIdDistritoUsuarioConsulta());
    dtoBitacora.setIdSistema(datosEntrada.getIdSistema());
    dtoBitacora.setNombreUsuarioConsulta(datosEntrada.getNombreUsuarioConsulta());
    dtoBitacora.setRolUsuario(datosEntrada.getRolUsuario());
    dtoBitacora.setIdModulo(datosEntrada.getIdModulo());
    dtoBitacora.setNombreReporte(datosEntrada.getNombreReporte());
    dtoBitacora.setTipoReporte(datosEntrada.getTipoReporte());
    dtoBitacora.setNivelGeografico(datosEntrada.getNivelGeografico());
    dtoBitacora.setTipoFormato(datosEntrada.getTipoFormato());
    dtoBitacora.setIdEstado(datosEntrada.getIdEstado());
    dtoBitacora.setNombreEstado(datosEntrada.getNombreEstado());
    dtoBitacora.setIdDistritoFed(datosEntrada.getIdDistritoFederal());
    dtoBitacora.setNombreDistrFed(datosEntrada.getNombreDistritoFederal());
    dtoBitacora.setIdDistritoLocal(datosEntrada.getIdDistritoLocal());
    dtoBitacora.setNombreDistrLoc(datosEntrada.getNombreDistritoLocal());
    dtoBitacora.setIdMunicipio(datosEntrada.getIdMunicipio());
    dtoBitacora.setNombreMunicipio(datosEntrada.getNombreMunicipio());
    dtoBitacora.setIdZonaRespon(datosEntrada.getIdZonaResponsabilidad());
    dtoBitacora.setNoZonaResponsable(datosEntrada.getIdZonaResponsabilidad());
    dtoBitacora.setIdAreaResponsable(datosEntrada.getIdAreaResponsabilidad());
    dtoBitacora.setNoAreaResponsable(datosEntrada.getIdAreaResponsabilidad());
    dtoBitacora.setVmre(datosEntrada.getVotoMexResExt());
    return dtoBitacora;
  }
  
  
  public DTOBitAccesosMod prepararDatosProcAccesos(ModelAccModRequest datosEntrada) {
	  DTOBitAccesosMod dtoBitAccesos = new DTOBitAccesosMod();
	  dtoBitAccesos.setIdProcesoElectoral(datosEntrada.getIdProcesoElectoral());
	  dtoBitAccesos.setIdDetalleProceso(datosEntrada.getIdDetalleProceso());
	  dtoBitAccesos.setIdSistema(datosEntrada.getIdSistema());
	  dtoBitAccesos.setIdEstado(datosEntrada.getIdEstado());
	  dtoBitAccesos.setIdDistrito(datosEntrada.getIdDistrito());
	  dtoBitAccesos.setUsuarioSistema(datosEntrada.getUsuarioSistema());
	  dtoBitAccesos.setRolUsuario(datosEntrada.getRolUsuario());
	   dtoBitAccesos.setNivelGeografico(datosEntrada.getNivelGeografico());
	  dtoBitAccesos.setVista(datosEntrada.getVista());
	  dtoBitAccesos.setModulo(datosEntrada.getModulo());
	  dtoBitAccesos.setIpUsuario(datosEntrada.getIpUsuario());
	  return dtoBitAccesos;
	  }
  
  public StringBuilder leerArchivo(String ruta) {
    StringBuilder sb = new StringBuilder();
    try {
      BufferedReader br = new BufferedReader(new FileReader(ruta));
      String strCurrentLine;
      while ((strCurrentLine = br.readLine()) != null)
        sb.append(strCurrentLine); 
    } catch (IOException e) {
      e.printStackTrace();
    } 
    System.out.println(sb.toString());
    return sb;
  }


}
