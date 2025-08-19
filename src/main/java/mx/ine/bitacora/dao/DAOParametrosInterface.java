package mx.ine.bitacora.dao;

import java.io.Serializable;
import java.util.List;

public interface DAOParametrosInterface extends Serializable {
	
	/**
	 * Método para obtener lista de parametros con base al proceso y detalle geográfico, lista de parámetros.
	 * @param idProceso
	 * @param idDetalle
	 * @param idParametros
	 * @return List<String> 
	 * @throws Exception
	 */
	public List<String> obtenerParametros(Integer idProceso, Integer idDetalle, List<Integer> idParametros) throws Exception;
	
	/**
	 * Método para obtener un parámetro con base al proceos, detalle geográfico y el idParametro
	 * @param idProceso
	 * @param idDetalle
	 * @param idParametro
	 * @return String
	 * @throws Exception
	 */
	public String obtenerParametro(Integer idProceso, Integer idDetalle, Integer idParametro) throws Exception;

}
