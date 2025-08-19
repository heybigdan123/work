package mx.ine.bitacora.pao.impl;

import java.io.Serializable;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import mx.ine.bitacora.bo.BOBitacoraInterface;
import mx.ine.bitacora.dao.impl.DAOGenericImpl;
import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;
import mx.ine.bitacora.pao.PAOAdminBitacorasInterface;
import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

@Repository("paoAdminBitacora")
@Scope("prototype")
public class PAOAdminBitacorasImpl extends DAOGenericImpl<Serializable, Serializable> implements PAOAdminBitacorasInterface, Serializable {
  private static final long serialVersionUID = 6214913494449507173L;
  
  Logger log = Logger.getLogger(PAOAdminBitacorasImpl.class);
  
  public DTORespuestaProc ejecutarProcBitacora(DTOBitacoraReportes dto, StringBuilder datosEntrada) throws BasesDatosFallida {
    Session session = null;
    Integer datosSalida = null;
    DTORespuestaProc respuestaProc = new DTORespuestaProc();
    DatosResultadoWork drw = new DatosResultadoWork(dto, datosEntrada);
    try {
      session = getSession();
      session.doWork(drw);
      respuestaProc = drw.getResultadoEjecucion();
    } catch (Exception e) {
      System.out.println(e);
      throw new BasesDatosFallida(e.getMessage());
    } 
    if (respuestaProc.getCodigoRespProc().intValue() == 0)
      throw new BasesDatosFallida(respuestaProc.getMensajeRespProc()); 
    return respuestaProc;
  }
  
  
   public List<DTOBitacoraReportes> obtenerDatos(DTOBitacoraReportes dto, Integer tamanio, StringBuilder datosEntrada) throws BasesDatosFallida {
    Session session = null;
    List<DTOBitacoraReportes> datosSalida = null;
    DatosResultadoWork drw = new DatosResultadoWork(dto, datosEntrada);
    try {
      session = getSession();
      session.doWork(drw);
      datosSalida = drw.getDatosSalida();
    } catch (Exception e) {
      System.out.println(e);
      throw new BasesDatosFallida(e.getMessage());
    } 
    return datosSalida;
  }
  
  public static class DatosResultadoWork implements Work {
    Logger logger = Logger.getLogger(DatosResultadoWork.class);
    
    DTORespuestaProc resultadoEjecucion;
    
    
    DTOBitacoraReportes dto;
 
    
    StringBuilder datosEntrada;
    
    Integer tam;
    
    List<DTOBitacoraReportes> datosSalida;
    
    @Autowired
    @Qualifier("boBitacora")
    private BOBitacoraInterface boBitacora;
    
    public DatosResultadoWork(DTOBitacoraReportes dto, StringBuilder datosEntrada) {
      this.dto = dto;
      this.datosEntrada = datosEntrada;
      this.datosSalida = new ArrayList<>();
    }
    
    public void execute(Connection conn) throws SQLException {
      String statement = "{call ADMIN_REPORTES.PL_REGISTRA_BITACORA(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
      CallableStatement cs = conn.prepareCall(statement);
      DTORespuestaProc resultadoEjecucion = ejecutarPL(this.dto, cs, this.tam, this.datosEntrada);
      setResultadoEjecucion(resultadoEjecucion);
    }
    
    public DTORespuestaProc ejecutarPL(DTOBitacoraReportes dto, CallableStatement cs_size, Integer tam, StringBuilder datosEntrada) throws SQLException {
      DTORespuestaProc respuestaProc = new DTORespuestaProc();
      Date fechaActual = new Date();
      System.out.println("datosbitacoraJson=" + datosEntrada);
      Integer idProceso = dto.getIdProcesoElectoral();
      Integer idDetalle = dto.getIdDetalleProceso();
      Integer idEstado = dto.getIdEstadoUsuarioConsulta();
      Integer idDistrito = dto.getIdDistritoUsuarioConsulta();
      Integer idSistema = dto.getIdSistema();
      String usuario = dto.getNombreUsuarioConsulta();
      String rol_usuario = dto.getRolUsuario();
      Integer idModulo = dto.getIdModulo();
      String nombreReporte = dto.getNombreReporte();
      String tipoReporte = dto.getTipoReporte();
      String tipoFormato = dto.getTipoFormato();
  
      String json = datosEntrada.toString();
      if (idProceso != null) {
        cs_size.setInt(1, idProceso.intValue());
      } else {
        cs_size.setNull(1, 4);
      } 
      if (idDetalle != null) {
        cs_size.setInt(2, idDetalle.intValue());
      } else {
        cs_size.setNull(2, 4);
      } 
      if (idSistema != null) {
        cs_size.setInt(3, idSistema.intValue());
      } else {
        cs_size.setNull(3, 4);
      } 
      if (usuario != null) {
        cs_size.setString(4, usuario);
      } else {
        cs_size.setNull(4, 4);
      } 
      if (idEstado != null) {
        cs_size.setInt(5, idEstado.intValue());
      } else {
        cs_size.setNull(5, 4);
      } 
      if (idDistrito != null) {
        cs_size.setInt(6, idDistrito.intValue());
      } else {
        cs_size.setNull(6, 4);
      } 
      if (rol_usuario != null) {
        cs_size.setString(7, rol_usuario);
      } else {
        cs_size.setNull(7, 4);
      } 
      if (idModulo != null) {
        cs_size.setInt(8, idModulo.intValue());
      } else {
        cs_size.setNull(8, 4);
      } 
      if (nombreReporte != null) {
        cs_size.setString(9, nombreReporte);
      } else {
        cs_size.setNull(9, 4);
      } 
      if (tipoReporte != null) {
        cs_size.setString(10, tipoReporte);
      } else {
        cs_size.setNull(10, 4);
      } 
      if (tipoFormato != null) {
        cs_size.setString(11, tipoFormato);
      } else {
        cs_size.setNull(11, 4);
      } 
      if (json != null) {
        cs_size.setString(12, json);
      } else {
        cs_size.setNull(12, 4);
      } 
      cs_size.registerOutParameter(13, 4);
      cs_size.registerOutParameter(14, 12);
      cs_size.execute();
      Integer codigoRespuestaProc = Integer.valueOf(cs_size.getInt(13));
      String mensajeResProc = cs_size.getString(14);
      respuestaProc.setCodigoRespProc(codigoRespuestaProc);
      respuestaProc.setMensajeRespProc(mensajeResProc);
      return respuestaProc;
    }
    
    public List<DTOBitacoraReportes> obtenerDatosCursosPL(ResultSet rs, DTOBitacoraReportes dto) throws SQLException {
      List<DTOBitacoraReportes> seds = null;
      Integer tam = Integer.valueOf(0);
      try {
        if (rs != null)
          while (rs.next())
            tam = Integer.valueOf((Integer.valueOf(rs.getInt("v_ejecuta")) != null) ? rs.getInt("v_ejecuta") : 0);  
      } catch (SQLException sQLException) {}
      return seds;
    }
    
    public DTORespuestaProc getResultadoEjecucion() {
      return this.resultadoEjecucion;
    }
    
    public void setResultadoEjecucion(DTORespuestaProc resultadoEjecucion) {
      this.resultadoEjecucion = resultadoEjecucion;
    }
    
    public DTOBitacoraReportes getDto() {
      return this.dto;
    }
    
    public void setDto(DTOBitacoraReportes dto) {
      this.dto = dto;
    }
    
    public List<DTOBitacoraReportes> getDatosSalida() {
      return this.datosSalida;
    }
    
    public void setDatosSalida(List<DTOBitacoraReportes> datosSalida) {
      this.datosSalida = datosSalida;
    }
  }
}
