package mx.ine.bitacora.dao;

import java.io.Serializable;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import mx.org.ine.servicios.dto.DTOBase;
import mx.org.ine.servicios.query.QRYContainerInterface;

/**
 * Interface que define los m&eacute;todos b&aacute;sicos de un DAO (insertar,
 * actualizar, consultar o borrar informaci&oacute;n).
 *
 * @param <T>
 *            Clase utilizada como par&aacute;metro de persistencia a utilizar
 * @param <I>
 *            Clase utilizada como Id del par&aacute;metro de persistencia a
 *            utilizar
 *
 * @author Jos&eacute; Carlos Ortega Romano
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 29/06/2017
 */
public interface DAOGenericInterface<T extends Serializable, I extends Serializable> {
	
	/**
     * Obtiene el contenedor de querysException
     * @param
     * @return QRYContainerInterface contenedor con las querys.
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public QRYContainerInterface getContainer();
    
    /**
     * Persiste un objeto a la base de datos .
     * @param DTOBase
     *        : Objeto que se guardar� en la base de datos
     * @return DTOBase ID: Objeto que representa el identificador del objeto guardado en la
     *         base de datos
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public I guardar(DTOBase object) throws Exception;
    
    /**
     * Modifica o actualiza un bojeto a la base de datos
     * @param DTOBase
     *        : Objeto que se modificar� en la base de datos
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void modificar(DTOBase object);
    
    /**
     * Elimina un objeto de la base de datos
     * @param DTOBase
     *        : Objeto que se eliminar� en la base de datos
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void eliminar(DTOBase object);
    
    /**
     * M�todo gen�rico para obtener una la lista de objetos ordenados por un atributo ordenado
     * ascendentemente
     * @param String
     *        : Atributo por el c�al se ordenara el resultado
     * @param Boolean
     *        : Orden ascendente (true) o descendente (false)
     * @return List<?>: Lista de objetos ordenados por el atributo definido
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public List<?> consultarTodosOrdenadosAscDescPor(String propiedadOrdenamiento, Boolean orden);
    
    /**
     * Obtiene la sesi�n actual de base de datos.
     * @param
     * @return Session : sesi�n actual de bd.
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public Session getSession();
    
    /**
     * Obtiene la instancia del objeto que se encarga de crear las sesiones de base de datos.
     * @param
     * @return SessionFactory : el valor del atributo <code>sessionFactory</code>
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public SessionFactory getSessionFactory();
    
    /**
     * Abre una sesi�n a base de datos.
     * @param
     * @return Session : Sesi�n de bd.
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public Session openSession();
    
    /**
     * M�todo que busca un objeto por su llave primaria
     * @param id
     *        : llave primaria del objeto que se busca
     * @return T : Objeto encontrado
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public T buscarPorId(I id);
    
    /**
     * M�todo que busca todos los registros en una tabla
     * @param
     * @return List<T> : lista con todos los objetos
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public List<T> buscarTodos();
    
    /**
     * M�todo para guardar (en caso de que sea un registro nuevo) o actualizar (en caso un
     * registro existente) un registro en la BD.
     * @param DTOBase
     *        : Objeto que se guardar� o modificar� en la base de datos
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void guardarOactualizar(DTOBase object);

    /**
     * M�todo para eliminar un objeto pero con la regla donde primero se modifica el registro y
     * despues se elimina en la BD.
     * @param DTOBase
     *        : Objeto que se modificar� y eliminar� en la base de datos
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void modificarYeliminar(DTOBase object);
    
    /**
     * M�todo que ejecuta una serie de codigos los cuales hacen que durante la consulta en las
     * comparaciones no se haga distinci�n entre Mayusculas, Minusculas y Acentos, por ejemplo
     * si se hace un like sobre un campo digamos "Nombre" y se esta pasando el valor "maria" y
     * existen valores como Mar�a, Maria, mAria, este los traera como resultado.
     * @param
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void activaMatchModeWords();

    /**
     * M�todo para sincronizar los datos en sesi�n con los que se encuentran en la base de
     * datos
     * @param
     * @return
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public void flush();

    /**
     * Obtiene la clase de persistencia de este dao
     * @param
     * @return Class<T>: Clase de persistencia del DAO
     * @author Israel V�zquez Jim�nez
     * @since 06/06/2016
     */
    public Class<T> getPersistentClass();
    
    
    
    
}
