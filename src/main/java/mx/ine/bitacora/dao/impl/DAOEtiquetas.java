package mx.ine.bitacora.dao.impl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.query.NativeQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import mx.ine.bitacora.dao.DAOEtiquetasInterface;
import mx.ine.bitacora.dto.DTOEtiquetas;

@Scope("prototype")
@Repository("daoEtiquetas")
public class DAOEtiquetas extends DAOGenericImpl<Serializable, Serializable> implements DAOEtiquetasInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1765752478236258537L;

	@Override
	public List<DTOEtiquetas> obtenerVersiones(Integer idProcesoElectoral, Integer idDetalleProceso, Integer idEstado,
			Integer idDistrito, Integer idEtiqueta) throws Exception {
		List<DTOEtiquetas> lista = new ArrayList<DTOEtiquetas>();
		String query = getContainer().getQuery("query_obtne_version_bloqueada");
		NativeQuery sqlQuerys =getSessionReportes().createNativeQuery(query) 
		        .addScalar("idEstado", StandardBasicTypes.INTEGER)
		        .addScalar("idDistrito", StandardBasicTypes.INTEGER) 
		        .addScalar("etiqueta", StandardBasicTypes.STRING);
		
		sqlQuerys.setParameter("idProcesoElectoral", idProcesoElectoral, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idDetalleProceso", idDetalleProceso, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idEstado", idEstado, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idDistrito", idDistrito, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idEtiqueta", idEtiqueta, StandardBasicTypes.INTEGER);
		
		sqlQuerys.setResultTransformer(Transformers.aliasToBean(DTOEtiquetas.class));
		lista =(List<DTOEtiquetas>) sqlQuerys.list();
		
		return lista;
	}
	
	

}
