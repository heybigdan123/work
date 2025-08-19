package mx.ine.bitacora.dto;

import java.io.Serializable;

public class DTOJsonBd implements Serializable {
  private static final long serialVersionUID = -4527425908148997766L;
  
  String fecha;
  
  String nombreUsuarioConsulta;
  
  Integer idEstadoUsuarioConsulta;
  
  Integer idDistritoUsuarioConsulta;
  
  String rolUsuario;
  
  Integer idDistritoLocal;
  
  Integer idMunicipio;
  
  Integer idZonaRespon;
  
  Integer noZonaResponsable;
  
  Integer idAreaResponsable;
  
  Integer noAreaResponsable;
  
  String vmre;
  
  public String getNombreUsuarioConsulta() {
    return this.nombreUsuarioConsulta;
  }
  
  public void setNombreUsuarioConsulta(String nombreUsuarioConsulta) {
    this.nombreUsuarioConsulta = nombreUsuarioConsulta;
  }
  
  public Integer getIdEstadoUsuarioConsulta() {
    return this.idEstadoUsuarioConsulta;
  }
  
  public void setIdEstadoUsuarioConsulta(Integer idEstadoUsuarioConsulta) {
    this.idEstadoUsuarioConsulta = idEstadoUsuarioConsulta;
  }
  
  public Integer getIdDistritoUsuarioConsulta() {
    return this.idDistritoUsuarioConsulta;
  }
  
  public void setIdDistritoUsuarioConsulta(Integer idDistritoUsuarioConsulta) {
    this.idDistritoUsuarioConsulta = idDistritoUsuarioConsulta;
  }
  
  public String getRolUsuario() {
    return this.rolUsuario;
  }
  
  public void setRolUsuario(String rolUsuario) {
    this.rolUsuario = rolUsuario;
  }
  
  public String getFecha() {
    return this.fecha;
  }
  
  public void setFecha(String fecha) {
    this.fecha = fecha;
  }
  
  public Integer getIdDistritoLocal() {
    return this.idDistritoLocal;
  }
  
  public void setIdDistritoLocal(Integer idDistritoLocal) {
    this.idDistritoLocal = idDistritoLocal;
  }
  
  public Integer getIdMunicipio() {
    return this.idMunicipio;
  }
  
  public void setIdMunicipio(Integer idMunicipio) {
    this.idMunicipio = idMunicipio;
  }
  
  public Integer getIdZonaRespon() {
    return this.idZonaRespon;
  }
  
  public void setIdZonaRespon(Integer idZonaRespon) {
    this.idZonaRespon = idZonaRespon;
  }
  
  public Integer getNoZonaResponsable() {
    return this.noZonaResponsable;
  }
  
  public void setNoZonaResponsable(Integer noZonaResponsable) {
    this.noZonaResponsable = noZonaResponsable;
  }
  
  public Integer getIdAreaResponsable() {
    return this.idAreaResponsable;
  }
  
  public void setIdAreaResponsable(Integer idAreaResponsable) {
    this.idAreaResponsable = idAreaResponsable;
  }
  
  public Integer getNoAreaResponsable() {
    return this.noAreaResponsable;
  }
  
  public void setNoAreaResponsable(Integer noAreaResponsable) {
    this.noAreaResponsable = noAreaResponsable;
  }
  
  public String getVmre() {
    return this.vmre;
  }
  
  public void setVmre(String vmre) {
    this.vmre = vmre;
  }
}
