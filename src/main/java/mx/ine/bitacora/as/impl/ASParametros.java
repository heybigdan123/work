package mx.ine.bitacora.as.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import mx.ine.bitacora.as.ASParametrosInterface;
import mx.ine.bitacora.dao.DAOParametrosInterface;

@Scope("prototype")
@Service("asParametros")
public class ASParametros implements ASParametrosInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4532732508419191046L;
	
	@Autowired
    @Qualifier("daoParametros")
    private DAOParametrosInterface daoParametros;
	

	@Override
	@Transactional(value="transactionManagerINSA2Reportes", propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = { Exception.class })
	public List<String> obtenerParametros(Integer idProceso, Integer idDetalle, List<Integer> idParametros) throws Exception {
		return daoParametros.obtenerParametros(idProceso, idDetalle, idParametros); 
	}

	@Override
	@Transactional(value="transactionManagerINSA2Reportes", propagation = Propagation.REQUIRED, readOnly = true, rollbackFor = { Exception.class })
	public String obtenerParametro(Integer idProceso, Integer idDetalle, Integer idParametro) throws Exception {
		return daoParametros.obtenerParametro(idProceso, idDetalle, idParametro); 
	}

}
