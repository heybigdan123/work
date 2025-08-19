package mx.ine.bitacora.bo;

import java.io.File;
import java.io.Serializable;
import java.util.Date;

import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraJson;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTOJsonBd;
import mx.ine.bitacora.exceptions.GlusterFallido;
import mx.ine.bitacora.model.request.ModelAccModRequest;
import mx.ine.bitacora.model.request.ModelBitacoraRequest;

public interface BOBitacoraInterface extends Serializable {
  boolean crearCarpeta(File paramFile);
  
  StringBuilder generarRutaArchivo(ModelBitacoraRequest paramModelBitacoraRequest, Date paramDate);
  
  DTOBitacoraJson creaRegistroJson(ModelBitacoraRequest paramModelBitacoraRequest, Date paramDate);
  
  StringBuilder crearEstructuraJson(ModelBitacoraRequest paramModelBitacoraRequest, Date paramDate);
  
  void guardarArchivo(StringBuilder paramStringBuilder, String paramString1, String paramString2) throws GlusterFallido;
  
  DTOBitacoraReportes prepararDatosProc(ModelBitacoraRequest paramModelBitacoraRequest);
  DTOBitAccesosMod prepararDatosProcAccesos(ModelAccModRequest paramModelAccesosMod);
  
  DTOJsonBd creaRegistroJsonBD(ModelBitacoraRequest paramModelBitacoraRequest, Date paramDate);
  
  StringBuilder crearEstructuraJsonBD(ModelBitacoraRequest paramModelBitacoraRequest, Date paramDate);
}