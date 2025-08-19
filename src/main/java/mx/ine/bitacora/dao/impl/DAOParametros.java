package mx.ine.bitacora.dao.impl;

import java.io.Serializable;
import java.util.List;

import org.hibernate.query.NativeQuery;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import mx.ine.bitacora.dao.DAOParametrosInterface;


@Scope("prototype")
@Repository("daoParametros")
public class DAOParametros extends DAOGenericImpl<Serializable, Serializable> implements DAOParametrosInterface{

	/**
	 * 
	 */
	private static final long serialVersionUID = 6416677368655075659L;
	
	

	@Override
	public List<String> obtenerParametros(Integer idProceso, Integer idDetalle, List<Integer> idParametros) throws Exception {
		List<String> lista;
		String query = getContainer().getQuery("query_fechaCaptura");
		NativeQuery sqlQuerys =getSessionReportes().createNativeQuery(query);
		sqlQuerys.setParameter("idProceso", idProceso, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idDetalle", idDetalle, StandardBasicTypes.INTEGER); 
		sqlQuerys.setParameterList("idParametrosFechas", idParametros); 
		
		lista = sqlQuerys.list();		
		return lista;
	}

	@Override
	public String obtenerParametro(Integer idProceso, Integer idDetalle, Integer idParametro) throws Exception {
		String parametro =null;
		String query = getContainer().getQuery("query_obtenerParametro");
		NativeQuery sqlQuerys =getSessionReportes().createNativeQuery(query);
		sqlQuerys.setParameter("idProceso", idProceso, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idDetalle", idDetalle, StandardBasicTypes.INTEGER); 
		sqlQuerys.setParameter("idParametro", idParametro, StandardBasicTypes.INTEGER); 
		sqlQuerys.setParameter("idEstado", null, StandardBasicTypes.INTEGER);
		sqlQuerys.setParameter("idDistritoFed", null, StandardBasicTypes.INTEGER);
		
		parametro = sqlQuerys.uniqueResult()+"";		
		return parametro;
	}

}
