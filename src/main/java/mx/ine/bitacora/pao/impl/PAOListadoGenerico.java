package mx.ine.bitacora.pao.impl;

//package mx.ine.historicos.pao.impl;

import java.io.Serializable;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mx.ine.bitacora.dao.impl.DAOGenericImpl;
import mx.ine.bitacora.pao.PAOListadoGenericoInterface;
import mx.org.ine.servicios.dao.impl.DAOGeneric;
/*import mx.ine.historicos.dto.ModelParametrosEntrada;
import mx.ine.historicos.pao.PAOListadoGenericoInterface;
import mx.ine.historicos.util.GenericConstants;
import mx.ine.historicos.util.HelperReportes;
import mx.ine.verifSupycap.dao.impl.DAOGeneric;*/
import mx.org.ine.servicios.dto.DTOBase;

import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.jboss.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

/**
 * Clase que implementa los metodos firmados en la interfaz para la generacion de la
 * informacion del Listado Generico
 * @author Carlos Perez Lara (carlos.perezl@ine.mx)
 * @since 08/02/2017
 */
@Scope("prototype")
@Repository("paoListadoGenerico")
public class PAOListadoGenerico extends DAOGenericImpl<Serializable, Serializable> implements PAOListadoGenericoInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5146945286683514940L;

	private static final Logger log = Logger.getLogger(PAOListadoGenerico.class);
    
	StringBuilder stringBuilder = new StringBuilder();

	public PAOListadoGenerico() {
		super();
	}

	/**
	 * Metodo usado para obtener los datos y el total por medio de un SP
	 * 
	 * @throws Exception
	 */
	//@Override
	public Map<String, Object> obtenListado(/*ModelParametrosEntrada modelParametrosEntrada,*/ Map<String, String> mapParamsPL,
			Map<String, String> mapNombrePL, Map<String, String> mapNamesOfFields, Map<String, String> mapDataTypeFields)
			throws Exception {

		Session session = null;
		Integer TOTAL = 0;
		List<String[]> resultado = new ArrayList<>();
		Map<String, Object> retVal = new LinkedHashMap<>();

		DatosListadoGenerico datos =null;// new DatosListadoGenerico(modelParametrosEntrada, mapParamsPL, mapNombrePL, mapNamesOfFields,
				//mapDataTypeFields);

		try {
			session = this.getSessionReportes();
			//this.get

			session.doWork(datos);

			resultado = datos.getResultado();

			TOTAL = datos.getTotal();

			//retVal.put(GenericConstants.CLAVE_DATOS, resultado);

			//retVal.put(GenericConstants.CLAVE_TOTAL, TOTAL);
		}
		catch (Exception e) {
			throw new Exception("En en el PAO al ejecutar el PL.", e);
		}

		return retVal;
	}

	/**
	 * Clase usada para hacer la peticion a la base por medio de un SP
	 * 
	 * @author W10
	 *
	 */
	public class DatosListadoGenerico implements Work {

		private List<String[]> resultado;

		int total = 1;

		//ModelParametrosEntrada modelParametrosEntrada;
		Map<String, String> mapParamsPL;
		Map<String, String> mapNombrePL;
		Map<String, String> mapNamesOfFields;
		Map<String, String> mapDataTypeFields;

		// private FactoryModeloListado factoryModeloListado;

		private String[] modelListadoGenericoVirtual;

		public DatosListadoGenerico(/*ModelParametrosEntrada modelParametrosEntrada, */Map<String, String> mapParamsPL,
				Map<String, String> mapNombrePL, Map<String, String> mapNamesOfFields, Map<String, String> mapDataTypeFields)
				throws Exception {

			//this.modelParametrosEntrada = modelParametrosEntrada;
			this.mapParamsPL = mapParamsPL;
			this.mapNombrePL = mapNombrePL;
			this.mapNamesOfFields = mapNamesOfFields;
			this.mapDataTypeFields = mapDataTypeFields;
			this.resultado = new ArrayList<String[]>();

			// factoryModeloListado = new FactoryModeloListado(mapNamesOfFields,
			// mapDataTypeFields);

			stringBuilder = new StringBuilder();
		}

		@Autowired
		public void execute(Connection conn) throws SQLException {

			// crea la llamada al pl de la forma {call PL.PL}
			CallableStatement statement;

			try {
				prepararMapaFiltrosBitacora();

				String call = crearLLamadaPL();
				log.debug("call: " + call);
				statement = conn.prepareCall(call);
			}
			catch (Exception e3) {
				try {
					// TODO crear array en vez de lo de abajo
					// resultado.add(factoryModeloListado.getInstance());
				}
				catch (Exception e) {
					log.error(e);
					throw new RuntimeException("No se puede inicializar el modelo virtual: ", e);
				}
				return;
				// throw new RuntimeException("Error al preparar la llamada: ",
				// e3);
			}
			// inicializa el contador de parametros, inician en 1
			int indexParam = 1;

			// registra parametros de entrada
			try {
				indexParam = asignaParametrosToPL(statement, indexParam);
			}
			catch (Exception e2) {
				log.error(e2);
				try {
					// TODO crear array en vez de lo de abajo
					// resultado.add(factoryModeloListado.getInstance());
				}
				catch (Exception e) {
					throw new RuntimeException("No se puede inicializar el modelo virtual: ", e);
				}
				return;
				// throw new RuntimeException("Errorr en asignaParametrosToPL",
				// e2);
			}

			// obtiene el cursor y lo castea a un ResultSet
			ResultSet resultSet = null;
			try {
				// registra parametros de salida OracleTypes.CURSOR = -10
				statement.registerOutParameter(indexParam,-10 );

				// ejecuta el pl
				statement.execute();

				resultSet = (ResultSet) statement.getObject(indexParam);
			}
			catch (SQLException sqlException) {
				try {
					// TODO crear array en vez de lo de abajo
					// resultado.add(factoryModeloListado.getInstance());
				}
				catch (Exception e) {
					throw new RuntimeException("No se puede inicializar el modelo virtual: ", e);
				}
				if (sqlException.getSQLState().equals("65000")) {
					log.error("No es un nombre de procedimiento valido. Revisa el nombre del PL y del Package: "
							+ crearLLamadaPL());
				}
				return;
			}

			catch (Exception e2) {
				try {
					// TODO crear array en vez de lo de abajo
					// resultado.add(factoryModeloListado.getInstance());
				}
				catch (Exception e) {
					throw new RuntimeException("No se puede inicializar el modelo virtual: ", e);
				}
				return;
				// throw new RuntimeException("Error al obtener el CURSOR de la
				// base o ejecutar la sentencia: ", e2);
			}

			int totalTmp = 0;

			if (resultSet != null) {

				while (resultSet.next()) {

					int indexCol = 0;
					int cantidadColumnas = mapNamesOfFields.size();

					try {
						modelListadoGenericoVirtual = new String[cantidadColumnas];
					}
					catch (Exception e1) {
						throw new RuntimeException("Error al crear el modelo virtual", e1);
					}
					for (String nameOfFieldKey : mapNamesOfFields.keySet()) {
						String nameOfField = mapNamesOfFields.get(nameOfFieldKey).trim();

						try {

							Object valueFromBD = resultSet.getString(nameOfField);
							String valueFromBDFormatted = "";
							try {
								if (valueFromBD != null) valueFromBDFormatted = (formatString(valueFromBD, nameOfFieldKey)).toString();
							}
							catch (Exception e2) {
								valueFromBDFormatted = "";
							}

							modelListadoGenericoVirtual[indexCol++] = valueFromBDFormatted;

							// solamente una vez jala el valor de total
							if (totalTmp == 0) {
								try {
									totalTmp = resultSet.getInt("NUM_ROWS");
								}
								catch (SQLException e) {
									totalTmp = -1;
									log.debug("No se agrego la columna que contiene el total de los registro del PL, se debe llamar NUM_ROWS. "
											+ "El orden de las columnas no es relevante. Por default, para seguir con el flujo, se tomara el valor de la cantidad de registro extraidos"
											+ "{Ignorar si se trata de una cedula}");
								}
							}

						}
						catch (Exception e) {
							throw new RuntimeException(
									"Se declaro una propiedad y no se esta regresando dicha columna en el resultado del PL: ["
											+ nameOfField + "] con la clave: [" + nameOfFieldKey + "]",
									e);
						}

						log.debug("Termino de llenar un objeto ... ");
					}

					resultado.add(modelListadoGenericoVirtual);

					// estos solo en caso de poner true a la clave
					// PRIMERA_LLAMADA
				/*	if (modelParametrosEntrada.getMapfiltrosSistema().containsKey("PRIMERA_LLAMADA")
							&& modelParametrosEntrada.getMapfiltrosSistema().get("PRIMERA_LLAMADA").equals(true)) {
						totalTmp = 1;
						break;
					}*/

				}

				// total = resultado.size();

				if (totalTmp == 0) total = 1;
				else if (totalTmp == -1) total = resultado.size();
				else
					total = totalTmp;

			}
		}

		public MethodHandle makeMethodHandle(Class<?> clazz, String method) {
			MethodHandle mh;

			MethodType methodType = MethodType.methodType(void.class, String.class);

			try {
				mh = MethodHandles.lookup().findVirtual(clazz, method, methodType);
				// System.out.println("mh=" + mh);
			}
			catch (Exception e) {
				throw (AssertionError) new AssertionError().initCause(e);
			}

			return mh;

		}

		private Object formaDate(Object valueFromBD) {

			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

			if (valueFromBD == null) {
				return valueFromBD;
			}

			if (valueFromBD != null && !valueFromBD.equals("")) {
				try {

					@SuppressWarnings("unused")
					Date date = formatter.parse(valueFromBD.toString());

					return "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + valueFromBD
							+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";

				}
				catch (java.text.ParseException e) {
					return valueFromBD;
				}
			}
			else {
				return valueFromBD;
			}

		}

		private Object formatString(Object valueFromBD, String nameOfFieldKey) {
			StringBuilder builder = null;

			if (! nameOfFieldKey.contains("etiqueta_listado_platicas_induccion")) {
				return valueFromBD;
			}
			
			if (valueFromBD == null) {
				return valueFromBD;
			}

			try {
				if (valueFromBD != null && !valueFromBD.equals("")) {
					if (valueFromBD instanceof String) {
						builder = new StringBuilder(valueFromBD.toString().trim());

						if (valueFromBD.toString().startsWith(",")) {
							builder.delete(0, 1);
							valueFromBD = builder.toString();
						}
						if (valueFromBD.toString().endsWith(",")) {
							builder.delete(((String) valueFromBD).length() - 2, ((String) valueFromBD).length() - 1);
						}
					}
					else {
						return valueFromBD;
					}
				}
				else {
					return valueFromBD;
				}
			}
			catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			return builder.toString().trim();
		}

		/**
		 * Los campos que regresa la base le llaman igual que los campos del modelo
		 * virtual.
		 * 
		 * @param indexParam
		 * @return
		 * @throws Exception
		 */
		private int asignaParametrosToPL(CallableStatement statement, int indexParam) throws Exception {

			// agragar al mapa de parametros los que son para el llenado de la
			// bitacora

			// VAMOS CREAR UN MAPA DE VALORES DE LAS PAGINAS, PARA USAR EL
			// METODO
			// GENERICO
			Map<String, Object> mapFiltrosPaginacion = prepararMapaFiltrosPaginacion();

			StringBuilder sb = new StringBuilder();
			sb.append(" \n");

			log.debug("-----------------------------------------------------------------------");
			log.debug("Iniciando el seteo de parametros");
			for (String nombreParametroPLKey : mapParamsPL.keySet()) {
				// buscar el parametro en el mapa de parametros del sistema
				// si no esta o es NULL entonces buscarlos en los parametros de
				// columnas
				// si no esta o es NULL entonces es null, y si es null quiere
				// decir que no se puso texto o no
				// se selecciono un elemento del combo para esa columnas

				try {
					// //FECHAIMPARTIR
					// if
					// (nombreParametroPLKey.equalsIgnoreCase("FECHAIMPARTIR"))
					// {
					// System.out.println(nombreParametroPLKey);
					// }
					//
					/*
					 * if (containsKey(mapFiltrosPaginacion, nombreParametroPLKey) != null) {
					 * log.debug("Setting mapFiltrosPaginacion: " + nombreParametroPLKey);
					 * setParametroToPLFromMap(statement, indexParam++, mapFiltrosPaginacion,
					 * nombreParametroPLKey, getDataTypePL(nombreParametroPLKey), sb);
					 * 
					 * } else if (containsKey(modelParametrosEntrada.getMapfiltrosSistema(),
					 * nombreParametroPLKey) != null) {
					 * log.debug("Setting modelParametrosEntrada.getMapfiltrosSistema(): " +
					 * nombreParametroPLKey); setParametroToPLFromMap(statement, indexParam++,
					 * modelParametrosEntrada.getMapfiltrosSistema(), nombreParametroPLKey,
					 * getDataTypePL(nombreParametroPLKey), sb);
					 * 
					 * } else if (containsKey(modelParametrosEntrada.getMapfiltrosColumnas(),
					 * nombreParametroPLKey) != null) {
					 * log.debug("Setting modelParametrosEntrada.getMapfiltrosColumnas(): " +
					 * nombreParametroPLKey); setParametroToPLFromMap(statement, indexParam++,
					 * modelParametrosEntrada.getMapfiltrosColumnas(), nombreParametroPLKey,
					 * getDataTypePL(nombreParametroPLKey), sb); } else { log.debug("Setting null: "
					 * + nombreParametroPLKey); setParametroToPLFromMap(statement, indexParam++,
					 * null, nombreParametroPLKey, getDataTypePL(nombreParametroPLKey), sb); }
					 */

				}

				catch (Exception e) {
					log.error("Error al asignar parametros al PL: ", e);
					throw new Exception("Error al asignar parametros al PL", e);
				}

			}
			log.debug("Parametros seteados correctamente: ");
			log.debug("Lista de parametros seteados ->");
			log.debug(sb.toString());
			log.debug("-----------------------------------------------------------------------");
			return indexParam;
		}

		/**
		 * Este metodo agrega variables al firma del SP, como si en el propperties se
		 * agregara. Como estos parametros ser[an usados en todos los reportes se hizo
		 * de esta manera para no estar modificando cada listado o cedula.
		 */
		private void prepararMapaFiltrosBitacora() {
			// NOMBRE DE PARAMETRO, TIPO DE DATO EN ORACLE
			/*
			 * mapParamsPL.put(GenericConstants.ID_SISTEMA, GenericConstants.NUMERIC);
			 * mapParamsPL.put(GenericConstants.ID_MENU, GenericConstants.NUMERIC);
			 * mapParamsPL.put(GenericConstants.ID_SUBMENU, GenericConstants.NUMERIC);
			 * mapParamsPL.put(GenericConstants.ID_MODULO, GenericConstants.NUMERIC);
			 * 
			 * mapParamsPL.put(GenericConstants.USUARIO, GenericConstants.VARCHAR);
			 * mapParamsPL.put(GenericConstants.IP, GenericConstants.VARCHAR);
			 * 
			 * mapParamsPL.put(GenericConstants.BITACORA, GenericConstants.NUMERIC);
			 */
		}

		/**
		 * Este metodo prepara los filtros de paginacion y los agrega a los filtros de
		 * entrada. Esto para usar los metodos genericos donde vienen los parametros de
		 * sistema y filtros de usuario
		 * 
		 * @return Mapa con los filtros de paginacion
		 */
		private Map<String, Object> prepararMapaFiltrosPaginacion() {
			Map<String, Object> mapFiltrosPaginacion = new LinkedHashMap<>();

			/*
			 * mapFiltrosPaginacion.put("INICIO_PAGINA",
			 * modelParametrosEntrada.getFiltrosPaginacion().getIndicePrimerElemento());
			 * 
			 * mapFiltrosPaginacion.put("TAM_PAGINA",
			 * modelParametrosEntrada.getFiltrosPaginacion().getTamanioMaxPagina());
			 * 
			 * if (modelParametrosEntrada.getFiltrosPaginacion().getTipoOrdenamiento() !=
			 * null) mapFiltrosPaginacion.put("TIPO_ORDEN",
			 * orderBy(modelParametrosEntrada.getFiltrosPaginacion().getTipoOrdenamiento()))
			 * ; else mapFiltrosPaginacion.put("TIPO_ORDEN", null);
			 * 
			 * if (modelParametrosEntrada.getFiltrosPaginacion().getCampoOrden() != null)
			 * mapFiltrosPaginacion.put("CAMPO_ORDEN",
			 * modelParametrosEntrada.getFiltrosPaginacion().getCampoOrden()); else
			 * mapFiltrosPaginacion.put("CAMPO_ORDEN", null);
			 */

			return mapFiltrosPaginacion;
		}

		/**
		 * Este metodo reemplaza las constances de ordenamiento del componenete de
		 * historicos a constantes que oracle puede interpretar
		 * 
		 * @param tipoOrden
		 * @return
		 */
		public String orderBy(String tipoOrden) {

			if (tipoOrden != null && tipoOrden.trim().equals("DESCENDING")) {
				tipoOrden = "DESC";
			}
			else {
				tipoOrden = "ASC";
			}

			return tipoOrden;
		}

		private String getMethodWithType(String dataType) {
			String retVal = "";

			switch (dataType) {
			case "java.lang.Integer":
				retVal = "getInt";
				break;
			case "java.lang.String":
				retVal = "getString";
				break;
			case "java.util.Date":
				retVal = "getDate";
				break;
			}

			return retVal;
		}

		/**
		 * @param nameOfField
		 * @return
		 */
		private String nameMethod(String nameOfField) {
			return "set" ;//+ HelperReportes.firstLetterToCapital(nameOfField.toString());
		}

		private Class<?> getClazz(String datatype) throws ClassNotFoundException {
			Class<?> clazz = Class.forName(datatype);
			return clazz;
		}

		/**
		 * Metodo que obtiene el tipo de datos que usa ORACLE para cada parametro
		 * 
		 * @param nombreParametroPL
		 * @return
		 * @throws IllegalAccessException
		 * @throws NoSuchFieldException
		 */
		private Integer getDataTypePL(String nombreParametroPL) throws IllegalAccessException, NoSuchFieldException {
			// esta linea convierte el VARCHAR2 a un VARCHAR, puesto que
			// Oracle.Types no maneja este tipo de dato
			// nombreParametroPL = nombreParametroPL.equals("VARCHAR2") ?
			// "VARCHAR":nombreParametroPL;

			return (Integer) Types.class.getField(mapParamsPL.get(nombreParametroPL)).get(null);
		}

		/**
		 * Esta clase crea la llamada del SP de la forma call NOMBREPL (?,?,?,?...)
		 * tantos signos como tantos parametros haya en la firma del PL
		 * 
		 * @return String: llamada del PL
		 */
		@SuppressWarnings("unused")
		private String crearLLamadaPL() {
			StringBuilder stringBuilder = new StringBuilder();

			stringBuilder.append(" call ");

			// concatena nombre PL
			for (String key : mapNombrePL.keySet()) {
				stringBuilder.append(mapNombrePL.get(key));
			}

			stringBuilder.append(" ( ");
			// concatena los signos de interogacion
			for (String key : mapParamsPL.keySet()) {
				stringBuilder.append("?,");
			}

			stringBuilder.append("? ) ");
			/*
			 * ID_SISTEMA NUMERIC ID_MENU NUMERIC ID_SUBMENU NUMERIC ID_MODULO NUMERIC***
			 * USUARIO VARCHAR2 IP VARCHAR2*** BITACORA NUMERIC
			 */
			log.error(stringBuilder.toString());
			return stringBuilder.toString();
		}

		public List<String[]> getResultado() {
			return resultado;
		}

		public void setResultado(List<String[]> resultado) {
			this.resultado = resultado;
		}

		public int getTotal() {
			return total;
		}

		public void setTotal(int total) {
			this.total = total;
		}

	}

	/**
	 * Metodo usado para setear cada param a la sentencia de llamada
	 * 
	 * @param cs
	 * @param index
	 * @param mapValues
	 * @param keyNameParameter
	 * @param dataType
	 * @param sb
	 * @return
	 * @throws SQLException
	 */
	public int setParametroToPLFromMap(CallableStatement cs, int index, Map<String, Object> mapValues, String keyNameParameter,
			Integer dataType, StringBuilder sb) throws Exception {
		String bakArg = keyNameParameter;

		Object objKey = containsKey(mapValues, keyNameParameter);

		keyNameParameter = objKey != null ? objKey.toString() : null;

		try {
			if (mapValues != null && keyNameParameter != null && mapValues.get(keyNameParameter) != null) {

				switch (dataType) {
				case Types.VARCHAR:
					cs.setString(index, mapValues.get(keyNameParameter).toString());
					sb.append(bakArg + ":='" + mapValues.get(keyNameParameter).toString() + "';\n");
					break;
				case Types.INTEGER:
					cs.setInt(index, Integer.parseInt(mapValues.get(keyNameParameter).toString()));
					sb.append(bakArg + ":=" + Integer.parseInt(mapValues.get(keyNameParameter).toString()) + ";\n");
					break;
				case Types.NUMERIC:
					cs.setInt(index, Integer.parseInt(mapValues.get(keyNameParameter).toString()));
					sb.append(bakArg + ":=" + Integer.parseInt(mapValues.get(keyNameParameter).toString()) + ";\n");
					break;
				case Types.CHAR:
					cs.setString(index, mapValues.get(keyNameParameter).toString());
					sb.append(bakArg + ":='" + mapValues.get(keyNameParameter).toString() + "';\n");
					break;

				default:
					break;
				}

			}
			else {

				switch (dataType) {
				case Types.VARCHAR:
					cs.setNull(index, java.sql.Types.VARCHAR);
					sb.append(bakArg + ":=null;\n");
					break;
				case Types.INTEGER:
					cs.setNull(index, java.sql.Types.INTEGER);
					sb.append(bakArg + ":=null;\n");
					break;
				case Types.NUMERIC:
					cs.setNull(index, java.sql.Types.NUMERIC);
					sb.append(bakArg + ":=null;\n");
					break;

				case Types.CHAR:
					cs.setNull(index, java.sql.Types.CHAR);
					sb.append(bakArg + ":=null;\n");
					break;

				}
			}
		}
		catch (Exception e) {
			log.error("Parametros seteados hasta el momento: [");
			log.error(sb.toString());
			log.error("]");
			log.error("Parametro erroneo: ");
			log.error("Parametro key 	[keyNameParameter]: " + keyNameParameter);
			log.error("Parametro value	[mapValues.get( keyNameParameter)]: " + mapValues.get(keyNameParameter));
			log.error("-----------------------------------------------------------------------------------------");
			log.error("Este es el mapa de parametros");
			log.error(mapValues);
			log.error(e);
		}

		return index;
	}

	/**
	 * Este metodo buscan en los mapas para verificar si tiene la clave, en
	 * mayuscula o minuscula Se modifico para que en caso de que el mapa tenga la
	 * clave, pero este es NULL siga buscando hasta encontrar alguno con valor
	 * 
	 * @param map,
	 *              Objeto que contiene el mapa de sistema, columna o paginacion
	 * @param key,
	 *              clave de los mapas
	 * @return Retorna la clave en caso se encontrarla y que esta no se NULL
	 */
	private Object containsKey(Map<String, Object> map, String key) {

		Object retVal = null;

		if (map != null && map.containsKey(key.toLowerCase())) {
			if (map.get(key.toLowerCase()) != null) {
				retVal = key.toLowerCase();
			}
		}
		else if (map != null && map.containsKey(key.toUpperCase())) {
			if (map.get(key.toUpperCase()) != null) {
				retVal = key.toUpperCase();
			}
		}
		return retVal;
	}

	@Override
	public Integer prueba() {
		// TODO Auto-generated method stub
		return null;
	}

}

// valueFromBase

// intenta jalar el valor para una fecha
// try {
// valueFromBase = simpleDateFormat.format( rs.getDate( nameOfField.toString()))
// .toString();
///
// } // si no funciona la pone como string
// catch (Exception e) {
// valueFromBase = rs.getString(nameOfField.toString().toUpperCase());
// }
