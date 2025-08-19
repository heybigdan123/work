package mx.ine.bitacora.dao.impl;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.enterprise.context.SessionScoped;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import mx.ine.bitacora.dao.DAOGenericInterface;
import mx.org.ine.servicios.dto.DTOBase;
import mx.org.ine.servicios.query.QRYContainerInterface;


public class DAOGenericImpl<T extends Serializable, I extends Serializable> implements DAOGenericInterface<T, I> {
	
	@SuppressWarnings("unused")
	private static final Logger log = Logger.getLogger(DAOGenericImpl.class);
	
    
	 /**
	 * Creador de sesiones de base de datos.
	 */
	@Autowired
	private SessionFactory sessionFactory;
	
	@Autowired
	private SessionFactory sessionFactoryINSA2Reportes;
	
    
    /**
	 * Atributo de persistencia
	 */
	private Class<T> persistentClass;
	
	/**
	 **
	 * Contenedor de queries.
	 */
	@Autowired
	@Qualifier("qryContainer")
	@SessionScoped
	private QRYContainerInterface qryContainer;
	

    
    /**
     * Constructor por defecto que inicializa la clase de persistencia.
     *
     * @author Jos&eacute; Carlos Ortega Romano
     * @since 05/07/2017
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public DAOGenericImpl() {
        this.persistentClass = (Class) ((java.lang.reflect.ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }
    
    /*
	 * (non-Javadoc)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#getContainer()
	 */
	@Override
	public QRYContainerInterface getContainer() {
		return qryContainer;
	}
	
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see
	 * mx.ine.pautas.dao.DAOGenericPautasInterface#guardar(mx.org.ine.servicios.
	 * dto.DTOBase)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public I guardar(DTOBase object) {
		object.setUsuario(SecurityContextHolder.getContext().getAuthentication().getName());
		object.setFechaHora(new Date());
		return (I) getSession().save(object);

	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#modificar(mx.org.ine.
	 * servicios.dto.DTOBase)
	 */
	@Override
	public void modificar(DTOBase object) {

		object.setUsuario(SecurityContextHolder.getContext().getAuthentication().getName());
		object.setFechaHora(new Date());
		getSession().update(object);
	}
    
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see
	 * mx.ine.pautas.dao.DAOGenericPautasInterface#eliminar(mx.org.ine.servicios
	 * .dto.DTOBase)
	 */
	@Override
	public void eliminar(DTOBase object) {
		modificar(object);
		getSession().delete(object);
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#
	 * consultarTodosOrdenadosAscDescPor(java.lang.String, java.lang.Boolean)
	 */
	public List<?> consultarTodosOrdenadosAscDescPor(String propiedadOrdenamiento, Boolean orden) {
		CriteriaBuilder criteria = getSession().getCriteriaBuilder();
		CriteriaQuery<T> criteriaQuery = criteria.createQuery(getPersistentClass());
		Root <T> root = criteriaQuery.from(getPersistentClass());
	
		

		if (orden != null && orden) {
			criteriaQuery.select(root).orderBy(criteria.asc(root.get(propiedadOrdenamiento)));	

		}

		if (orden != null && orden) {
			criteriaQuery.select(root).orderBy(criteria.desc(root.get(propiedadOrdenamiento)));	

		}
		
		Query<T> query = getSession().createQuery(criteriaQuery);
		

		return query.getResultList();
	}
	
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#getPersistentClass()
	 */
	public Class<T> getPersistentClass() {
		return persistentClass;
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#getSession()
	 */
	@Override
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	// BASE DE DATOS PRINCIPAL
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#getSessionFactory()
	 */
	@Override
	public SessionFactory getSessionFactory() {
		return sessionFactory;
	}
	
    
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#openSession()
	 */
	@Override
	public Session openSession() {
		return sessionFactory.openSession();
	}
	
	// base de datos INSA2 reportes sessionFactoryINSA1Reportes
	
	/**
	 * Metodo que regresa la session activa de reportes
	 */
	public Session getSessionReportes() {
		return sessionFactoryINSA2Reportes.getCurrentSession();
	}

	/**
	 * Metodo que regresa el objeto sessionFactoryReportes
	 */
	public SessionFactory getSessionFactoryINSA2Reportes() {
		return sessionFactoryINSA2Reportes;
	}

	/**
	 * Metodo que abre la sesi�n hacia el JNDI de REPORTES
	 */
	public Session openSessionReportes() {
		return sessionFactoryINSA2Reportes.openSession();
	}
	
	/**
	 * M�todo que cierra la sesi�n hacia el JNDI de Reportes
	 */
	public void closeSessionReportes() {
		sessionFactoryINSA2Reportes.close();
	}
	
	
	
	
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#buscarPorId(ID)
	 */
	@Override
	public T buscarPorId(I id) {
		return (T) getSession().get(getPersistentClass(), id);
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#buscarTodos()
	 */
	@Override
	@SuppressWarnings({ "unchecked", "deprecation" })
	public List<T> buscarTodos() {
		CriteriaBuilder criteria = getSession().getCriteriaBuilder();
		CriteriaQuery<T> criteriaQuery = criteria.createQuery(getPersistentClass());
		Root <T> root = criteriaQuery.from(getPersistentClass());
		criteriaQuery.select(root);
		Query<T> query = getSession().createQuery(criteriaQuery);

		return query.getResultList();
		
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see
	 * mx.ine.pautas.dao.DAOGenericPautasInterface#guardarOactualizar(mx.org.ine
	 * .servicios.dto.DTOBase)
	 */
	@Override
	public void guardarOactualizar(DTOBase object) {
		object.setUsuario(SecurityContextHolder.getContext().getAuthentication().getName());
		object.setFechaHora(new Date());
		getSession().saveOrUpdate(object);
	}

	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see
	 * mx.ine.pautas.dao.DAOGenericPautasInterface#modificarYeliminar(mx.org.ine
	 * .servicios.dto.DTOBase)
	 */
	@Override
	public void modificarYeliminar(DTOBase object) {
		object.setUsuario(SecurityContextHolder.getContext().getAuthentication().getName());
		object.setFechaHora(new Date());
		getSession().update(object);
		getSession().delete(object);
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#activaMatchModeWords()
	 */
	@Override
	public void activaMatchModeWords() {
		getSession().createNativeQuery("ALTER SESSION SET NLS_SORT=BINARY_AI").executeUpdate();
		getSession().createNativeQuery("ALTER SESSION SET NLS_COMP=LINGUISTIC").executeUpdate();
		getSession().createNativeQuery("COMMIT").executeUpdate();
	}
	
	/*
	 * (non-Javadoc) (El comentario se encuentra en la interfase donde esta
	 * declarado el m�todo)
	 * 
	 * @see mx.ine.pautas.dao.DAOGenericPautasInterface#flush()
	 */
	@Override
	public void flush() {
		getSession().flush();
	}
	
	
}
