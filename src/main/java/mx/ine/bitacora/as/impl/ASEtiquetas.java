package mx.ine.bitacora.as.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import mx.ine.bitacora.as.ASEtiquetasInterface;
import mx.ine.bitacora.dao.DAOEtiquetasInterface;
import mx.ine.bitacora.dto.DTOEtiquetas;

@Scope("prototype")
@Service("asEtiquetas")
public class ASEtiquetas implements ASEtiquetasInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7923907646252214802L;
	
	@Autowired
    @Qualifier("daoEtiquetas")
    private DAOEtiquetasInterface daoEtiquetas;

	@Override
	@Transactional(value="transactionManagerINSA2Reportes", propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = { Exception.class })
	public List<DTOEtiquetas> obtenerVersiones(Integer idProcesoElectoral, Integer idDetalleProceso, Integer idEstado,
			Integer idDistrito, Integer idEtiqueta) throws Exception {
		return daoEtiquetas.obtenerVersiones(idProcesoElectoral, idDetalleProceso, idEstado, idDistrito, idEtiqueta); 
	}

}
