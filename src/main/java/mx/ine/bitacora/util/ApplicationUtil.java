package mx.ine.bitacora.util;

import java.io.File;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.naming.Context;
import javax.naming.InitialContext;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.support.ResourceBundleMessageSource;




public class ApplicationUtil {
	
	private static final Log logger = LogFactory.getLog(ApplicationUtil.class);
	
	private ApplicationUtil() { 
    }
	
	 public static String obtenVariableContexto(String varContext) {
		 String baseLdap = ""; 
		try {  
		    Context initialContext = new InitialContext();
		    // Contiene el valor de la variable de la base ldap
		    baseLdap = (String) initialContext.lookup(varContext);
		} catch (Exception e) { 
			logger.error("obtenVariableContexto error:" + e);
		}
		return baseLdap;
    }
	 
	public static String mensajeProperties(String llave) {
	    	
		/* Instancias */
		ResourceBundleMessageSource messageSource = null;
	
		try {
			messageSource = ((ResourceBundleMessageSource) ApplicationContextUtils.getApplicationContext().getBean("messageSource"));
			return messageSource.getMessage(llave, null, null);
		} catch (Exception e) {
			logger.error("Error:Utilidades-mensajeProperties =============================>>>>>>>>>>>>>>>>>", e);
			logger.error(e.toString());
			return null;
		}
	}
	
	public static boolean validateClaveElector(String claveElect) {
    	if (claveElect.length() != 18) {
    	    return false;
    	} else {
    	    String nombre = claveElect.substring(0, 6);
    	    String fecha = claveElect.substring(6, 12);
    	    String homonimia = claveElect.substring(12, 18);
    	    String str5 = claveElect.substring(15, 18); // Subcadena con 3 // caracteres (deben ser // solo dÃ­gitos)

    	    if (!nombre.matches("[a-zA-Z]*")) {
    	    	return false;
    	    }
    	    if (!fecha.matches("[0-9]*")) {
    	    	return false;
    	    }
//    	    else if (!validaDiaMes(fecha)) {
//    		logger.error("CLAVE : "+claveElect);
//    		return false;
//    	    }
    	    if (homonimia.matches("[0-9]{2}[a-zA-Z]{1}[0-9]{3}")) {
	    		int edo = Integer.parseInt(homonimia.substring(0, 2));
	    		String sexo = homonimia.substring(2, 3).toUpperCase();
	    		if ((edo < 1 || edo > 32) && edo != 88 && edo != 87) {
	    		    return false;
	    		}
	    		if (!sexo.equals("H") && !sexo.equals("M")) {
	    		    return false;
	    		}
	    		if (!str5.matches("[0-9]*")) {
	    		    return false;
	    		}
    	    } else {
    	    	return false;
    	    }
    	}
    	return true;
    }
	
    public static Boolean validaCadenasNoNulas(String cadenaEvaluar) {
		Boolean cadenaCorrecta = true;
		if (cadenaEvaluar == null || cadenaEvaluar.equalsIgnoreCase("") || cadenaEvaluar.isEmpty()) {
		    cadenaCorrecta = false;
		}
		return cadenaCorrecta;
    }
    
    public static Boolean validaNumerosNoNulos(Integer numeroEvaluar) {
		Boolean cadenaCorrecta = true;
		//|| numeroEvaluar.equals(0) ||numeroEvaluar==0
		if (numeroEvaluar == null ) {
		    cadenaCorrecta = false;
		}
		return cadenaCorrecta;
    }
    public static Boolean validaNumerosIgualCeros(Integer numeroEvaluar) {
  		Boolean cadenaCorrecta = false; 
  		if (numeroEvaluar != null && (numeroEvaluar.equals(0) || numeroEvaluar==0) ) {
  		    cadenaCorrecta = true;
  		}
  		return cadenaCorrecta;
      }
    
    public static Boolean validaLongitudCadena(String cadena, Integer longitud) {
		Boolean longitudCorrecta = false;
	
		if (cadena.trim().length() <= longitud) {
		    longitudCorrecta = true;
		}
		return longitudCorrecta;
    }
    
    public static Boolean validaCaracteresEspecialesXss(String cadenaEvaluar, Integer validacionAdicional) {

    	Boolean cadenaSegura = true;
    	int longitudOriginal = cadenaEvaluar.trim().length();

    	String cleanValue = null;
    	if (cadenaEvaluar != null) {
    	    cleanValue = cadenaEvaluar.trim();
    	   
    	    cleanValue = cleanValue.replaceAll("\0", "");

    	    // Avoid anything between script tags
    	    Pattern scriptPattern = Pattern.compile("<script>(.*?)</script>",Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid anything in a src='...' type of expression
    	    scriptPattern = Pattern.compile("src[\r\n]*=[\r\n]*\\\'(.*?)\\\'",Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    scriptPattern = Pattern.compile("src[\r\n]*=[\r\n]*\\\"(.*?)\\\"",
    		    Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Remove any lonesome </script> tag
    	    scriptPattern = Pattern.compile("</script>", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Remove any lonesome <script ...> tag
    	    scriptPattern = Pattern.compile("<script(.*?)>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid eval(...) expressions
    	    scriptPattern = Pattern.compile("eval\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid expression(...) expressions
    	    scriptPattern = Pattern.compile("expression\\((.*?)\\)", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid javascript:... expressions
    	    scriptPattern = Pattern.compile("javascript:", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid vbscript:... expressions
    	    scriptPattern = Pattern.compile("vbscript:", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid onload= expressions
    	    scriptPattern = Pattern.compile("onload(.*?)=", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid scriptalert expressions
    	    scriptPattern = Pattern.compile("<scriptalert(.*?)>", Pattern.CASE_INSENSITIVE | Pattern.MULTILINE | Pattern.DOTALL);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	    // Avoid script expressions
    	    scriptPattern = Pattern.compile("script", Pattern.CASE_INSENSITIVE);
    	    if (scriptPattern.matcher(cleanValue).matches()) {
    	    	cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    }

    	    // Avoid script expressions
    	    scriptPattern = Pattern.compile("alert", Pattern.CASE_INSENSITIVE); 
    	    if (scriptPattern.matcher(cleanValue).matches()) {
    	    	cleanValue = scriptPattern.matcher(cleanValue).replaceAll(""); 
    	    }

    	    scriptPattern = Pattern.compile("[.*]/", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("INSERT INTO\\s", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("UPDATE", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("SELECT\\s{1,}", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("\\s{1,}WITH\\s{1,}", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("DELETE\\s{1,}", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");
    	    
    	    scriptPattern = Pattern.compile("\\s{1,}WHERE\\s{1,}", Pattern.CASE_INSENSITIVE);
    	    cleanValue = scriptPattern.matcher(cleanValue).replaceAll("");

    	}
    	if (longitudOriginal != cleanValue.trim().length()) {
    	    cadenaSegura = false;
    	}
    	return cadenaSegura;
    }
    
	public static Boolean validaFormatoFecha(String fecha) {
		Boolean fechaCorrecta = false;
		SimpleDateFormat formatoDeseado = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		if (fecha != null && !fecha.trim().equalsIgnoreCase("")) {
			try {
				Date fechaRecibida = formatoDeseado.parse(fecha);
				if (formatoDeseado.format(fechaRecibida).equals(fecha)) {
					fechaCorrecta = true;
				} else {
					fechaCorrecta = false;
				}
			} catch (Exception e) {
				fechaCorrecta = false;
			}
		} else {
		    fechaCorrecta = true;
		}
		return fechaCorrecta;
	}
  
	public static Boolean validaCaracteresNoValidos(String cadenaEvaluar){
		Boolean cadenaValida = true;
		Pattern patron = Pattern.compile("^[\\p{L}0-9\\.\\,\\;\\:\\-\\/\\#\\(\\)\\* ]+$");
		Matcher coincide = patron.matcher(cadenaEvaluar);
		if (!coincide.matches()) {
			cadenaValida = false;
		}
		return cadenaValida;
	}
	public static Boolean validaSolonNumeros(Integer cadenaEvaluar){
		Boolean cadenaValida = true;
		Pattern patron = Pattern.compile("[0-9]*");
		Matcher coincide = patron.matcher(cadenaEvaluar.toString());
		if (!coincide.matches()) {
			cadenaValida = false;
		}
		try {
			int num = cadenaEvaluar;
			if (num<0) {
				cadenaValida = false;
			}
		} catch (Exception e) {
			cadenaValida = false;
		}
		return cadenaValida;
	}
	
	public static Boolean isValorCorrecto(String cadena){	
		return cadena.equalsIgnoreCase("N") || cadena.equalsIgnoreCase("S");
	}
	public static Boolean isValorCorrectoRevisitado(String cadena){	
		return cadena.equalsIgnoreCase("N") || cadena.equalsIgnoreCase("C")|| cadena.equalsIgnoreCase("A");
	}
	public static Boolean isValorCorrectoNumero(Integer numero){	 
		return numero.equals(1) || numero.equals(2); 
	}
	public static Boolean isValorCorrectoNumero01(Integer numero){	
		return numero.equals(0) || numero.equals(1); 
	}
	
//	 public static String getGlusterFirmas() { 
//		 String path =obtenVariableContexto(mensajeProperties("gluster.registroBitacora"));
//		 if (path != null && !path.isEmpty() && (path.substring(path.length()-1).equals("/") || path.substring(path.length()-1).equals("\\") )) { 
//			 path =path.substring(0, path.length()-1); 
//		 }
//		 if (path != null && !path.isEmpty()) {
//			 path =path.trim()+File.separator/*+Constantes.INSA2+File.separator*/;
//		 }else {
//			 path="";
//		 }
//		 return path;
//	 }
	 
	 
	public static Timestamp convertStringToTimestamp(String fecha){
		try {
			SimpleDateFormat formatoDeseado = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date fechaDate = formatoDeseado.parse(fecha);	    
			return new Timestamp(fechaDate.getTime());
		} catch (Exception e) {
			return null;
		}
	}
	
	public static String reemplazarEscape (String cadena) {
		String cleanValue = null;
		try {
			if (cadena != null && !cadena.isEmpty()) {
				cleanValue = cadena.replaceAll("\\/", "/");
			}
			return cleanValue;
		} catch (Exception e) {
			return null;
		}
	}
	
	public static String reemplazarSaltoLinea (String cadena) {
		String cleanValue = null;
		try {
			if (cadena != null && !cadena.isEmpty()) {
				cleanValue = cadena.replaceAll("\n", "");
			}
			return cleanValue;
		} catch (Exception e) {
			return null;
		}
	}
	
	public static String reemplazarEspacios (String cadena) {
		String cleanValue = null;
		try {
			if (cadena != null && !cadena.isEmpty()) {
				cleanValue = cadena.replaceAll("\\/", "/").replaceAll(" ", "");
			}
			return cleanValue;
		} catch (Exception e) {
			return null;
		}
	}
	
	/**
     * Método para validar el tipo de casilla
     * @param tipoCasailla parametro con el valor de tipo casilla.
     * @return true si es valida
     */
    public static Boolean isValidoTipoCasilla(String tipoCasailla){
		Boolean isCorrecta = false;
		if("B".equals(tipoCasailla.toUpperCase()) || "C".equals(tipoCasailla.toUpperCase()) || "E".equals(tipoCasailla.toUpperCase()) || "S".equals(tipoCasailla.toUpperCase())){
		    return isCorrecta = true;
		}
		return  isCorrecta;
    }
    
    /**
     * Método para validar si una cadena es númerica
     * 
     * @param cadena
     *            string a validar que sea número
     * @return true si es númerico y false si no lo es.
     * 
     * @author Ricardo Rodrí­guez de los Santos.
     * @since 14/03/2017
     */
    public static boolean isNumeric(String cadena) {
		try {
		    Integer.parseInt(cadena);
		    return true;
		} catch (NumberFormatException nfe) {
		    return false;
		}
    }
	
    /**
     * Método que valida el formato de las fechas enviadas desde la aplicación
     * movil.
     * 
     * @param fecha
     * @return Boolean
     * @since 20/12/2016
     * @author Eduardo Pedroza Landa
     */
    public static Boolean validaFormatoHora(String fecha) {
		Boolean fechaCorrecta = false;
	
		// SimpleDateFormat formatoDeseado = new SimpleDateFormat("DD/MM/YYYY");
		SimpleDateFormat formatoDeseado = new SimpleDateFormat(
		        "HH:mm");
	
		if (fecha != null && !fecha.trim().equalsIgnoreCase("")) {
		    try {
			Date fechaRecibida = formatoDeseado.parse(fecha);
			if (formatoDeseado.format(fechaRecibida).equals(fecha)) {
			    fechaCorrecta = true;
			} else {
			    fechaCorrecta = false;
			}
		    } catch (Exception e) {
			fechaCorrecta = false;
		    }
		} else {
		    fechaCorrecta = true;
		}
	
		return fechaCorrecta;
    }
    
    /**
     * Método para validar que la cadena sea N o S
     * 
     * @param cadena
     * @return
     */
    public static Boolean isValorCorrectoTipoVisita(String cadena){
		Boolean cadenaCorrecta = false;
		if(cadena.equalsIgnoreCase("N") ||  cadena.equalsIgnoreCase("C")){
		    return cadenaCorrecta = true;
		}
		return cadenaCorrecta;
    }
    
    
}
