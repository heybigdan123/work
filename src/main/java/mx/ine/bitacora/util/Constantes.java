package mx.ine.bitacora.util;

public class Constantes {
	
	/**
     * Fecha de versi&oacute;n
     */
    public static final String FECHA_VERSION = "10-03-2020";

    /**
     * Versi&oacute;n
     */
    public static final String VERSION = "1.1 Rev3";

    /**
     * Descripci&oacute;n
     */
    public static final String DESCRIPCION = "Web service para descargar y sincronizar informaci\u00F3n para app m\u00F3vil INSA 2";

    /**
     * Fecha de actualizaci&oacute;n
     */
    public static final String ACTUALIZACION = "10-03-2020";

    /**
     * Estatus de Error
     */
    public static final String ESTATUS_ERROR = "Error";

    /**
     * Estatus de &eacute;xito
     */
    public static final String ESTATUS_EXITO = "\u00C9xito";

    /**
     * Estatus de warning
     */
    public static final String ESTATUS_ADVERTENCIA = "Warning";

    /**
     * Mensaje de &eacute;xito
     */
    public static final String MSG_EXITO = "La consulta se realiz\u00F3 con \u00E9xito";

    /**
     * Mensaje exception
     */
    public static final String MSG_ERROR_WS = "Error en web service";

    /**
     * Causa de no existen datos
     */
    public static final String CAUSA_NO_EXISTEN_DATOS = "No se encontr\u00F3 registro";

    /**
     * Mensaje de valor null
     */
    public static final String MSG_VALOR_NULL = "Par\u00E1metro de entrada nulo o incorrecto";

    /**
     * Mensaje exception
     */
    public static final String MSG_ERROR_SERVLET = "La URL o los par\u00E1metros capturados son inv\u00E1lidos.";

    /**
     * Causa de Exception
     */
    public static final String CAUSA_ERROR_WS = "Sucedi\u00F3 una excepci\u00F3n interna en el servidor al momento de consumir el servicio web.";

       
    
    /**
     * id del sistema insa 2
     */
    public static final Integer ID_SISTEMA_INSA2 = 166;
    
    
    
	/**
	 * Prefijo para el rol de ldap que posee el usuario.
	 */
	public static final String LDAP_ROL = "ROLE_";
	
	/**
	 * Prefijo correspondiente a los roles del sistema.
	 */
	public static final String ROLES_SISTEMA = "INSAMOVIL.";
	
	/**
	 * Cadena representativa del nombre completo del usuario.
	 */
	public static final String NOMBRE = "nombre";
	
	/**
	 * Cadena respresentantiva del correo del usuario.
	 */
	public static final String CORREO = "mail";
	
	/**
	 * Cadena representativa de id estado.
	 */
	public static final String ID_ESTADO = "idEstado";
	
	/**
	 * Cadena representativa de id distrito.
	 */
	public static final String ID_DISTRITO = "idDistrito";
	
	/**
	 * Cadena representativa del rol del usuario.
	 */
	public static final String ROL = "rol";
	
	/**
	 * Cadena representativa del area de adscripci&oacute;n del usuario.
	 */
	public static final String AREA_ADSCRIPCION = "area";
	
	/**
	 * Cadena representativa del puesto del usuario.
	 */
	public static final String PUESTO = "puesto";
	
	/**
	 * Cadena vacia.
	 */
	public static final String EMPTY = "";
	
	/*
	 * --------------- Encriptar
	 */
	/**
     * Vector de inicio que requiere la encriptaci&oacute;n
     */
    public static final String VECTOR_INICIO = "gqLOHUioQ0QjhuvI";
    
    /**
     * llave de para la encriptaci&oacute;n
     */
    public static final String LLAVE_DE_CIFRADO = "inC2H19lkVbAPfakxcrtTREdd0FloLyw";
	
    /**
     * Tipo de encriptaciÃ³n para el password
     */
    public static final String TIPO_ENCRIPTACION = "AES/CBC/PKCS5PADDING";
    
    public static final Integer FECHA_INICIO_CAPTURA = 8;
    public static final Integer FECHA_FIN_CAPTURA = 9;
    public static final Integer FECHA_INICIO_CAPTURA_SIMULACRO = 10;
	public static final Integer FECHA_FIN_CAPTURA_SIMULACRO = 11;
	public static final Integer ID_PARAMETRO_TIPO_EJECUCION = 91;
    
    
    /**
	 * Constante que contiene ruta de la carpeta local donde se almacenan los
	 * archivos.
	 */
//	public static final String RUTA_LOCAL_FIRMAS = ApplicationUtil.getGlusterFirmas();
//	public static final String RUTA_LOCAL_BITACORAS = ApplicationUtil.getGlusterFirmas();
	public static final String INSA2 = "Insa2";
	public static final String RUTA_MOVIL = "movil/firmas";
	public static final String CAES = "CAEs";
	public static final String NOMBRAMIENTO = "Nombramiento";
	public static final String CAPACITA = "Capacita";
	public static final String FIRMA_CAE = "firmaCAE_";
	public static final String FIRMA_CD = "firmaCD_";
	public static final String TIPO_ARCHIVO_IMAGEN = ".png";
	
	public static final Integer ID_ACCION_DESCARGA = 1;//AcciÃ³n de descarga inicial de datos
	public static final Integer ID_ACCION_SINCRONIZA = 4;//AcciÃ³n de sincronizaciÃ³n de datos
	public static final Integer ORIGEN_CAPTURA_MOVIL = 2;//Origen captura mÃ³vil
	public static final Integer ID_CORTE = 2;
	public static final Integer ID_ACCION_CARGA_INICIAL = 1;
	public static final Integer ID_ACCION_DESCARGA_ACTUALIZADA = 3;
	public static final Integer ID_VERSION = 159;
	public static final Integer ID_ACCION_SINCRONIZA_DATOS = 4;
	
	
	/**
     * codigo de errores del servicio
     */
    public static final Integer CODIGO_400 = 400;
    public static final Integer CODIGO_404 = 404;
    public static final Integer CODIGO_500 = 500;
    public static final Integer CODIGO_200 = 200; 
    public static final Integer CODIGO_401 = 401;
    public static final Integer CODIGO_402 = 402;
    public static final Integer CODIGO_403 = 403;
    public static final Integer CODIGO_405 = 405;
    public static final Integer CODIGO_406 = 406;
    public static final Integer CODIGO_407 = 407;
    
    
    
    public static final String CODIGO_01 = "No existe informaci\u00f3n para mostrar.";
    public static final String CODIGO_02 = "Folio incorrecto. Por favor, verifica t\u00fa informaci\u00f3n.";
    public static final String CODIGO_03 = "Actualiza tu versi\u00f3n de la aplicaci\u00f3n.";
    public static final String CODIGO_04 = "Caracteres no v\u00e1lidos. Por favor, verifica tu informaci\u00f3n.";
    public static final String CODIGO_05 = "Clave de elector incorrecta. Favor de verificar.";
    public static final String CODIGO_06 = "Formato de informaciÃ³n inv\u00e1lido. Favor de verificar.";
    public static final String CODIGO_07 = "L\u00edmite de caracteres excedido. Verifica tu informaci\u00f3n.";
    public static final String CODIGO_08 = "Folio incorrecto. Por favor, verifica t\u00fa informaci\u00f3n.";
    public static final String CODIGO_09 =  "Formato de fecha inv\u00e1lido. Favor de verificar.";
    public static final String CODIGO_10 = "La fecha ingresada no corresponde al periodo de captura.";
    public static final String CODIGO_11 = "Descarga incorrecta. int\u00e9ntalo m\u00e1s tarde.";
    public static final String CODIGO_12 = "Sincronizaci\u00f3n fallida. IntÃ©ntalo m\u00e1s tarde.";
    public static final String CODIGO_13 = "Sincronizaci\u00f3n exitosa.";
    public static final String CODIGO_14 = "Descarga exitosa.";
    public static final String CODIGO_15 = "Informaci\u00F3n inexistente.";
    public static final String CODIGO_16 = "No existen ciudadanos para mostrar.";
    public static final String CODIGO_17 = "Actualiza tu versi\u00F3n de la aplicaci\u00F3n.";
    
    public static final String CODIGO_18 = "Autenticaci\u00F3n incorrecta. Ingresa nuevamente tus datos.";
    public static final String CODIGO_19 = "Autenticaci\u00F3n inv\u00e1lida. Verifica tus datos.";
    public static final String CODIGO_20 = "El tiempo de autenticaci\u00F3n venci\u00F3. Int\u00e9ntalo nuevamente.";
    public static final String CODIGO_21 = "L\u00edmite de caracteres excedido. Verifica tu informaci\u00F3n."; 
    public static final String CODIGO_22 = "Ingresa los datos de autenticaci\u00F3n.";
    
    
    
	
    public static final String CODIGO_1 = "Faltan datos requeridos.";
    public static final String CODIGO_2 = "Nivel geografico inconsistente.";
//    public static final String CODIGO_3 = "Ocurrió un error en una operación sobre el gluster.";
    public static final String CODIGO_3 = "Ocurrió un error.";
//    public static final String CODIGO_4 = "Ocurrió un error en una operación sobre la Base de datos.";
    public static final String CODIGO_4 = "Ocurrió un error.";
//    public static final String CODIGO__400 = "Ocurrió un error, consulte el archivo log.";
    public static final String CODIGO__400 = "Ocurrió un error.";
    public static final String CODIGO__200 = "Registro de bitácora exitoso.";
    public static final String CODIGO__200_DETALLE1 = "Registro de bitácora exitoso. Base de datos[Sí] Gluster[Sí].";
    public static final String CODIGO__200_DETALLE2 = "Registro de bitácora exitoso. Base de datos[No] Gluster[Sí].";
    public static final Integer COD_1 = 1;
    public static final Integer COD_2 = 2;
    public static final Integer COD_3 = 3;
    public static final Integer COD_4 = 4;
    public static final Integer COD_400 = 400;
    public static final Integer COD_200 = 200;
    public static final String VERSION_WS_BITACORA = "v.1.0 Rev.6 20230306 - Derechos reservados INE 2023";
//    public static final String RUTA_BITACORAS = ApplicationUtil.getGlusterFirmas();
    //public static final String CARPETA_NOMBRE_WS= "BitacorasReportes";
    public static final String CARPETA_NOMBRE_WS= "";
}
