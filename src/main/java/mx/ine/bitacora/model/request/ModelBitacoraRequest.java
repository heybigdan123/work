package mx.ine.bitacora.model.request;

import java.io.Serializable;


public class ModelBitacoraRequest implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1134155742760848454L;
	

	Integer  	idProcesoElectoral;
	Integer 	idDetalleProceso;
	Integer 	idSistema;
	//Date 		fecha;
	String 		nombreUsuarioConsulta;
	Integer 	idEstadoUsuarioConsulta;
	Integer 	idDistritoUsuarioConsulta;
	String 		rolUsuario;
	//String 		rutaConsultaReporte;
	
	//Date hora;
	Integer idModulo;
	String nombreReporte;
	String tipoReporte;
	String nivelGeografico;
	String tipoFormato;
	Integer idEstado;
	String nombreEstado;
	Integer idDistritoFederal;
	String nombreDistritoFederal;
	Integer idDistritoLocal;
	String nombreDistritoLocal;
	Integer idMunicipio;
	String nombreMunicipio;
	Integer idZonaResponsabilidad;
	Integer numeroZonaResponsabilidad;
	Integer idAreaResponsabilidad;
	Integer numeroAreaResponsabilidad;
	String VMRE;
	String votoMexResExt;

	
	
	
	
	
	
	
	public Integer getIdProcesoElectoral() {
		return idProcesoElectoral;
	}
	public void setIdProcesoElectoral(Integer idProcesoElectoral) {
		this.idProcesoElectoral = idProcesoElectoral;
	}
	public Integer getIdDetalleProceso() {
		return idDetalleProceso;
	}
	public void setIdDetalleProceso(Integer idDetalleProceso) {
		this.idDetalleProceso = idDetalleProceso;
	}
	public Integer getIdSistema() {
		return idSistema;
	}
	public void setIdSistema(Integer idSistema) {
		this.idSistema = idSistema;
	}
	public String getNombreUsuarioConsulta() {
		return nombreUsuarioConsulta;
	}
	public void setNombreUsuarioConsulta(String nombreUsuarioConsulta) {
		this.nombreUsuarioConsulta = nombreUsuarioConsulta;
	}
	public Integer getIdEstadoUsuarioConsulta() {
		return idEstadoUsuarioConsulta;
	}
	public void setIdEstadoUsuarioConsulta(Integer idEstadoUsuarioConsulta) {
		this.idEstadoUsuarioConsulta = idEstadoUsuarioConsulta;
	}
	public Integer getIdDistritoUsuarioConsulta() {
		return idDistritoUsuarioConsulta;
	}
	public void setIdDistritoUsuarioConsulta(Integer idDistritoUsuarioConsulta) {
		this.idDistritoUsuarioConsulta = idDistritoUsuarioConsulta;
	}
	public String getRolUsuario() {
		return rolUsuario;
	}
	public void setRolUsuario(String rolUsuario) {
		this.rolUsuario = rolUsuario;
	}
	public Integer getIdModulo() {
		return idModulo;
	}
	public void setIdModulo(Integer idModulo) {
		this.idModulo = idModulo;
	}
	public String getNombreReporte() {
		return nombreReporte;
	}
	public void setNombreReporte(String nombreReporte) {
		this.nombreReporte = nombreReporte;
	}
	public String getTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(String tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	public String getNivelGeografico() {
		return nivelGeografico;
	}
	public void setNivelGeografico(String nivelGeografico) {
		this.nivelGeografico = nivelGeografico;
	}
	public String getTipoFormato() {
		return tipoFormato;
	}
	public void setTipoFormato(String tipoFormato) {
		this.tipoFormato = tipoFormato;
	}
	public Integer getIdEstado() {
		return idEstado;
	}
	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}
	public String getNombreEstado() {
		return nombreEstado;
	}
	public void setNombreEstado(String nombreEstado) {
		this.nombreEstado = nombreEstado;
	}
	public Integer getIdDistritoFederal() {
		return idDistritoFederal;
	}
	public void setIdDistritoFederal(Integer idDistritoFederal) {
		this.idDistritoFederal = idDistritoFederal;
	}
	public String getNombreDistritoFederal() {
		return nombreDistritoFederal;
	}
	public void setNombreDistritoFederal(String nombreDistritoFederal) {
		this.nombreDistritoFederal = nombreDistritoFederal;
	}
	public Integer getIdDistritoLocal() {
		return idDistritoLocal;
	}
	public void setIdDistritoLocal(Integer idDistritoLocal) {
		this.idDistritoLocal = idDistritoLocal;
	}
	public String getNombreDistritoLocal() {
		return nombreDistritoLocal;
	}
	public void setNombreDistritoLocal(String nombreDistritoLocal) {
		this.nombreDistritoLocal = nombreDistritoLocal;
	}
	public Integer getIdMunicipio() {
		return idMunicipio;
	}
	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}
	public String getNombreMunicipio() {
		return nombreMunicipio;
	}
	public void setNombreMunicipio(String nombreMunicipio) {
		this.nombreMunicipio = nombreMunicipio;
	}
	public Integer getIdZonaResponsabilidad() {
		return idZonaResponsabilidad;
	}
	public void setIdZonaResponsabilidad(Integer idZonaResponsabilidad) {
		this.idZonaResponsabilidad = idZonaResponsabilidad;
	}
	public Integer getNumeroZonaResponsabilidad() {
		return numeroZonaResponsabilidad;
	}
	public void setNumeroZonaResponsabilidad(Integer numeroZonaResponsabilidad) {
		this.numeroZonaResponsabilidad = numeroZonaResponsabilidad;
	}
	public Integer getIdAreaResponsabilidad() {
		return idAreaResponsabilidad;
	}
	public void setIdAreaResponsabilidad(Integer idAreaResponsabilidad) {
		this.idAreaResponsabilidad = idAreaResponsabilidad;
	}
	public Integer getNumeroAreaResponsabilidad() {
		return numeroAreaResponsabilidad;
	}
	public void setNumeroAreaResponsabilidad(Integer numeroAreaResponsabilidad) {
		this.numeroAreaResponsabilidad = numeroAreaResponsabilidad;
	}
	public String getVMRE() {
		return VMRE;
	}
	public void setVMRE(String  VMRE) {
		this.VMRE = VMRE;
	}
	public String getVotoMexResExt() {
		return votoMexResExt;
	}
	public void setVotoMexResExt(String votoMexResExt) {
		this.votoMexResExt = votoMexResExt;
	}
	

	
	
	
	
	
	@Override
	public String toString() {
		return "ModelBitacoraRequest [idProcesoElectoral=" + idProcesoElectoral + ", idDetalleProceso="
				+ idDetalleProceso + ", idSistema=" + idSistema + ", nombreUsuarioConsulta=" + nombreUsuarioConsulta
				+ ", idEstadoUsuarioConsulta=" + idEstadoUsuarioConsulta + ", idDistritoUsuarioConsulta="
				+ idDistritoUsuarioConsulta + ", rolUsuario=" + rolUsuario + ", idModulo=" + idModulo
				+ ", nombreReporte=" + nombreReporte + ", tipoReporte=" + tipoReporte + ", nivelGeografico="
				+ nivelGeografico + ", tipoFormato=" + tipoFormato + ", idEstado=" + idEstado + ", nombreEstado="
				+ nombreEstado + ", idDistritoFederal=" + idDistritoFederal + ", nombreDistritoFederal="
				+ nombreDistritoFederal + ", idDistritoLocal=" + idDistritoLocal + ", nombreDistritoLocal="
				+ nombreDistritoLocal + ", idMunicipio=" + idMunicipio + ", nombreMunicipio=" + nombreMunicipio
				+ ", idZonaResponsabilidad=" + idZonaResponsabilidad + ", numeroZonaResponsabilidad="
				+ numeroZonaResponsabilidad + ", idAreaResponsabilidad=" + idAreaResponsabilidad
				+ ", numeroAreaResponsabilidad=" + numeroAreaResponsabilidad + ", VMRE=" + VMRE + ", votoMexResExt="
				+ votoMexResExt + "]";
	}

	
	
	
	
	
}
