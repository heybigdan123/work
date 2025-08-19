package mx.ine.bitacora.dto;

import java.io.Serializable;
import java.util.Date;

public class DTOBitacoraReportes implements Serializable {
	private static final long serialVersionUID = 1006581735904965977L;

	Integer idBitacora;
	Integer idProcesoElectoral;
	Integer idDetalleProceso;
	Integer idSistema;
	Date fecha;
	String nombreUsuarioConsulta;
	Integer idEstadoUsuarioConsulta;
	Integer idDistritoUsuarioConsulta;
	String rolUsuario;
	String rutaConsultaReporte;
	String fechaStr;
	Integer idModulo;
	String nombreReporte;
	String tipoReporte;
	String nivelGeografico;
	String tipoFormato;
	Integer idEstado;
	String nombreEstado;
	Integer idDistritoFed;
	String nombreDistrFed;
	Integer idDistritoLocal;
	String nombreDistrLoc;
	Integer idMunicipio;
	String nombreMunicipio;
	Integer idZonaRespon;
	Integer noZonaResponsable;
	Integer idAreaResponsable;
	Integer noAreaResponsable;
	String vmre;

	public Integer getIdBitacora() {
		return this.idBitacora;
	}

	public void setIdBitacora(Integer idBitacora) {
		this.idBitacora = idBitacora;
	}

	public Integer getIdProcesoElectoral() {
		return this.idProcesoElectoral;
	}

	public void setIdProcesoElectoral(Integer idProcesoElectoral) {
		this.idProcesoElectoral = idProcesoElectoral;
	}

	public Integer getIdDetalleProceso() {
		return this.idDetalleProceso;
	}

	public void setIdDetalleProceso(Integer idDetalleProceso) {
		this.idDetalleProceso = idDetalleProceso;
	}

	public Integer getIdSistema() {
		return this.idSistema;
	}

	public void setIdSistema(Integer idSistema) {
		this.idSistema = idSistema;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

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

	public String getRutaConsultaReporte() {
		return this.rutaConsultaReporte;
	}

	public void setRutaConsultaReporte(String rutaConsultaReporte) {
		this.rutaConsultaReporte = rutaConsultaReporte;
	}

	public Integer getIdModulo() {
		return this.idModulo;
	}

	public void setIdModulo(Integer idModulo) {
		this.idModulo = idModulo;
	}

	public String getNombreReporte() {
		return this.nombreReporte;
	}

	public void setNombreReporte(String nombreReporte) {
		this.nombreReporte = nombreReporte;
	}

	public String getTipoReporte() {
		return this.tipoReporte;
	}

	public void setTipoReporte(String tipoReporte) {
		this.tipoReporte = tipoReporte;
	}

	public String getNivelGeografico() {
		return this.nivelGeografico;
	}

	public void setNivelGeografico(String nivelGeografico) {
		this.nivelGeografico = nivelGeografico;
	}

	public String getTipoFormato() {
		return this.tipoFormato;
	}

	public void setTipoFormato(String tipoFormato) {
		this.tipoFormato = tipoFormato;
	}

	public Integer getIdEstado() {
		return this.idEstado;
	}

	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}

	public String getNombreEstado() {
		return this.nombreEstado;
	}

	public void setNombreEstado(String nombreEstado) {
		this.nombreEstado = nombreEstado;
	}

	public Integer getIdDistritoFed() {
		return this.idDistritoFed;
	}

	public void setIdDistritoFed(Integer idDistritoFed) {
		this.idDistritoFed = idDistritoFed;
	}

	public String getNombreDistrFed() {
		return this.nombreDistrFed;
	}

	public void setNombreDistrFed(String nombreDistrFed) {
		this.nombreDistrFed = nombreDistrFed;
	}

	public Integer getIdDistritoLocal() {
		return this.idDistritoLocal;
	}

	public void setIdDistritoLocal(Integer idDistritoLocal) {
		this.idDistritoLocal = idDistritoLocal;
	}

	public String getNombreDistrLoc() {
		return this.nombreDistrLoc;
	}

	public void setNombreDistrLoc(String nombreDistrLoc) {
		this.nombreDistrLoc = nombreDistrLoc;
	}

	public Integer getIdMunicipio() {
		return this.idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public String getNombreMunicipio() {
		return this.nombreMunicipio;
	}

	public void setNombreMunicipio(String nombreMunicipio) {
		this.nombreMunicipio = nombreMunicipio;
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

	public String getFechaStr() {
		return this.fechaStr;
	}

	public void setFechaStr(String fechaStr) {
		this.fechaStr = fechaStr;
	}

}
