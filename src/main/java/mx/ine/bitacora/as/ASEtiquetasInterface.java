package mx.ine.bitacora.as;

import java.io.Serializable;
import java.util.List;

import mx.ine.bitacora.dto.DTOEtiquetas;

public interface ASEtiquetasInterface extends Serializable {
	
	/**
	 * Método para obtener las etiquetas con base a los parámetros que se envian.
	 * @param idProcesoElectoral
	 * @param idDetalleProceso
	 * @param idEstado
	 * @param idDistrito
	 * @param idEtiqueta
	 * @return List<DTOEtiquetas>
	 * @throws Exception
	 */
	public List<DTOEtiquetas> obtenerVersiones(Integer idProcesoElectoral,Integer idDetalleProceso,Integer idEstado, Integer idDistrito,Integer idEtiqueta) throws Exception;

}
