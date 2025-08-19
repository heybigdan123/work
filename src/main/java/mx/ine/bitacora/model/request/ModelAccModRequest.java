package mx.ine.bitacora.model.request;

import java.io.Serializable;

public class ModelAccModRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2341127461608538818L;

	
	Integer idProcesoElectoral;
	Integer idDetalleProceso;
	Integer idSistema;
	Integer idEstado;
	Integer idDistrito;
	String  usuarioSistema;
	String	rolUsuario;
	String  nivelGeografico;
	String	vista;
	String	modulo;
	String  ipUsuario;
	/**
	 * @return the idProcesoElectoral
	 */
	public Integer getIdProcesoElectoral() {
		return idProcesoElectoral;
	}
	/**
	 * @param idProcesoElectoral the idProcesoElectoral to set
	 */
	public void setIdProcesoElectoral(Integer idProcesoElectoral) {
		this.idProcesoElectoral = idProcesoElectoral;
	}
	/**
	 * @return the idDetalleProceso
	 */
	public Integer getIdDetalleProceso() {
		return idDetalleProceso;
	}
	/**
	 * @param idDetalleProceso the idDetalleProceso to set
	 */
	public void setIdDetalleProceso(Integer idDetalleProceso) {
		this.idDetalleProceso = idDetalleProceso;
	}
	/**
	 * @return the idSistema
	 */
	public Integer getIdSistema() {
		return idSistema;
	}
	/**
	 * @param idSistema the idSistema to set
	 */
	public void setIdSistema(Integer idSistema) {
		this.idSistema = idSistema;
	}
	/**
	 * @return the idEstado
	 */
	public Integer getIdEstado() {
		return idEstado;
	}
	/**
	 * @param idEstado the idEstado to set
	 */
	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}
	/**
	 * @return the idDistrito
	 */
	public Integer getIdDistrito() {
		return idDistrito;
	}
	/**
	 * @param idDistrito the idDistrito to set
	 */
	public void setIdDistrito(Integer idDistrito) {
		this.idDistrito = idDistrito;
	}
	/**
	 * @return the usuarioSistema
	 */
	public String getUsuarioSistema() {
		return usuarioSistema;
	}
	/**
	 * @param usuarioSistema the usuarioSistema to set
	 */
	public void setUsuarioSistema(String usuarioSistema) {
		this.usuarioSistema = usuarioSistema;
	}
	/**
	 * @return the rolUsuario
	 */
	public String getRolUsuario() {
		return rolUsuario;
	}
	/**
	 * @param rolUsuario the rolUsuario to set
	 */
	public void setRolUsuario(String rolUsuario) {
		this.rolUsuario = rolUsuario;
	}
	/**
	 * @return the nivelGeografico
	 */
	public String getNivelGeografico() {
		return nivelGeografico;
	}
	/**
	 * @param nivelGeografico the nivelGeografico to set
	 */
	public void setNivelGeografico(String nivelGeografico) {
		this.nivelGeografico = nivelGeografico;
	}
	/**
	 * @return the vista
	 */
	public String getVista() {
		return vista;
	}
	/**
	 * @param vista the vista to set
	 */
	public void setVista(String vista) {
		this.vista = vista;
	}
	/**
	 * @return the modulo
	 */
	public String getModulo() {
		return modulo;
	}
	/**
	 * @param modulo the modulo to set
	 */
	public void setModulo(String modulo) {
		this.modulo = modulo;
	}
	
	/**
	 * @return the ipUsuario
	 */
	public String getIpUsuario() {
		return ipUsuario;
	}
	/**
	 * @param ipUsuario the ipUsuario to set
	 */
	public void setIpUsuario(String ipUsuario) {
		this.ipUsuario = ipUsuario;
	}
	@Override
	public String toString() {
		return "ModelAccModRequest [idProcesoElectoral=" + idProcesoElectoral + ", idDetalleProceso=" + idDetalleProceso
				+ ", idSistema=" + idSistema + ", idEstado=" + idEstado + ", idDistrito=" + idDistrito
				+ ", usuarioSistema=" + usuarioSistema + ", rolUsuario=" + rolUsuario + ", nivelGeografico="
				+ nivelGeografico + ", vista=" + vista + ", modulo=" + modulo + ", fechaHoraInicio=" + ", ipUsuario=" + ipUsuario + "]";
	}
	
	
	
}
