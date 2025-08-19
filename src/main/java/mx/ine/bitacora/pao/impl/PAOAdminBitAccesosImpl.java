package mx.ine.bitacora.pao.impl;

import java.io.Serializable;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import mx.ine.bitacora.bo.BOBitacoraInterface;
import mx.ine.bitacora.dao.impl.DAOGenericImpl;
import mx.ine.bitacora.dto.DTOBitAccesosMod;
import mx.ine.bitacora.dto.DTOBitacoraReportes;
import mx.ine.bitacora.dto.DTORespuestaProc;
import mx.ine.bitacora.exceptions.BasesDatosFallida;
import mx.ine.bitacora.pao.PAOAdminBitAccesosInt;

@Repository("paoAdminBitAccesos")
@Scope("prototype")
public class PAOAdminBitAccesosImpl extends DAOGenericImpl<Serializable, Serializable> implements PAOAdminBitAccesosInt, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7810035057731739516L;
	Logger log = Logger.getLogger(PAOAdminBitAccesosImpl.class);
	@Override
	public DTORespuestaProc ejecutarProcBitacoraAccesos(DTOBitAccesosMod dto,
			StringBuilder datosEntrada) throws BasesDatosFallida {
		  Session session = null;
		    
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
	

public static class DatosResultadoWork implements Work {
    Logger logger = Logger.getLogger(DatosResultadoWork.class);
    
    DTORespuestaProc resultadoEjecucion;
    
    
    DTOBitAccesosMod dto;
 
    
    StringBuilder datosEntrada;
    
    Integer tam;
    
    List<DTOBitAccesosMod> datosSalida;
    
    @Autowired
    @Qualifier("boBitacora")
    private BOBitacoraInterface boBitacora;
    
    public DatosResultadoWork(DTOBitAccesosMod dto, StringBuilder datosEntrada) {
      this.dto = dto;
      this.datosEntrada = datosEntrada;
      this.datosSalida = new ArrayList<>();
    }
    
    public void execute(Connection conn) throws SQLException {
      String statement = "{call ADMIN_REPORTES.PL_REGISTRA_ACCESOS(?,?,?,?,?,?,?,?,?,?,?,?,?)}";
      CallableStatement cs = conn.prepareCall(statement);
      DTORespuestaProc resultadoEjecucion = ejecutarPL(this.dto, cs, this.tam, this.datosEntrada);
      setResultadoEjecucion(resultadoEjecucion);
    }
    
    public DTORespuestaProc ejecutarPL(DTOBitAccesosMod dto, CallableStatement cs_size, Integer tam, StringBuilder datosEntrada) throws SQLException {
      DTORespuestaProc respuestaProc = new DTORespuestaProc();
      
      System.out.println("datosbitacoraJson=" + datosEntrada);
      Integer idProceso = dto.getIdProcesoElectoral();
      Integer idDetalle = dto.getIdDetalleProceso();
      Integer idSistema = dto.getIdSistema();
      Integer idEstado = dto.getIdEstado();
      Integer idDistrito = dto.getIdDistrito();
      String usuario = dto.getUsuarioSistema();
      String rol_usuario = dto.getRolUsuario();
      String nivelGeografico=dto.getNivelGeografico();
      String vista=dto.getVista();
      String modulo = dto.getModulo();
      String ipUsuario = dto.getIpUsuario();
  
      
      
      //IdProcesoElectoral
      if (idProceso != null) {
        cs_size.setInt(1, idProceso.intValue());
      } else {
        cs_size.setNull(1, 4);
      } 
      
      //IdDetalleProceso
      if (idDetalle != null) {
        cs_size.setInt(2, idDetalle.intValue());
      } else {
        cs_size.setNull(2, 4);
      } 
      
      //IdSistema
      if (idSistema != null) {
        cs_size.setInt(3, idSistema.intValue());
      } else {
        cs_size.setNull(3, 4);
      }
      
      //IdEstado
      if (idEstado!=null) {
    	  cs_size.setInt(4, idEstado.intValue());
      }else {
    	  cs_size.setNull(4, 4);
      }
      
      //IdDistrito
      if (idDistrito!=null) {
    	  cs_size.setInt(5,idDistrito.intValue());
      }else {
    	  cs_size.setNull(5, 4);
      }
      
      //Usuario
      if (usuario!=null) {
    	  cs_size.setString(6, usuario);
      }else {
    	  cs_size.setNull(6,4);
      }
      
      
      //rolUsuario
      if (rol_usuario != null) {
        cs_size.setString(7, rol_usuario);
      } else {
        cs_size.setNull(7, 4);
      } 
      
      //Nivel Geografico
      if (nivelGeografico != null) {
        cs_size.setString(8, nivelGeografico);
      } else {
        cs_size.setNull(8, 4);
      } 
      
      //Vista
      if (vista != null) {
        cs_size.setString(9, vista);
      } else {
        cs_size.setNull(9, 4);
      } 
      
      //Modulo
      if (modulo != null) {
        cs_size.setString(10, modulo);
      } else {
        cs_size.setNull(10, 4);
      } 
      
      //ipUsuario
      if (ipUsuario != null) {
        cs_size.setString(11, ipUsuario);
      } else {
        cs_size.setNull(11, 4);
      } 
    
      cs_size.registerOutParameter(12, 4);
      cs_size.registerOutParameter(13, 12);
      cs_size.execute();
      
      
      Integer codigoRespuestaProc = Integer.valueOf(cs_size.getInt(12));
      String mensajeResProc = cs_size.getString(13);
      respuestaProc.setCodigoRespProc(codigoRespuestaProc);
      respuestaProc.setMensajeRespProc(mensajeResProc);
      return respuestaProc;
    }
    
   
    
    public DTORespuestaProc getResultadoEjecucion() {
      return this.resultadoEjecucion;
    }
    
    public void setResultadoEjecucion(DTORespuestaProc resultadoEjecucion) {
      this.resultadoEjecucion = resultadoEjecucion;
    }
    
    public DTOBitAccesosMod getDto() {
      return this.dto;
    }
    
    public void setDto(DTOBitAccesosMod dto) {
      this.dto = dto;
    }
    
    public List<DTOBitAccesosMod> getDatosSalida() {
      return this.datosSalida;
    }
    
    public void setDatosSalida(List<DTOBitAccesosMod> datosSalida) {
      this.datosSalida = datosSalida;
    }
  }
	
}
