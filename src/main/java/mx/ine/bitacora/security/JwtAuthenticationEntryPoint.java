/**
 * @(#)ConfigApplication.java 22/08/2018
 * <p>
 * Copyright (C) 2017 Instituto Nacional Electoral (INE).
 * <p>
 * Todos los derechos reservados.
 */
package mx.ine.bitacora.security;

import java.io.IOException;
import java.io.OutputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.jboss.logging.Logger;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import mx.ine.bitacora.model.response.ModelInformacionWS;
import mx.ine.bitacora.model.response.ModelResponse;
import mx.ine.bitacora.util.Constantes;



/**
 * Manejador de petici&oacute;n sin autorizaci&oacute;.
 *
 * @author INE
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 22/08/2018
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
	private static final Logger logger = Logger.getLogger(JwtAuthenticationEntryPoint.class);
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public void commence(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
			AuthenticationException e) throws IOException, ServletException {
		
		httpServletResponse.setContentType(MediaType.APPLICATION_JSON_VALUE);  
		String message= "";
		if ( httpServletResponse.getStatus() ==401) {//Firma de token invalido
			message =Constantes.CODIGO_18;
		} else if (httpServletResponse.getStatus() ==402) {//Token invalido
			message =Constantes.CODIGO_19;
		} else if (httpServletResponse.getStatus() ==403) {//Token caducado
			message =Constantes.CODIGO_20;
		} else if (httpServletResponse.getStatus() ==405) {//Token no soportado
			message =Constantes.CODIGO_21;
		} else if (httpServletResponse.getStatus() ==406) {//Usuario de token invalido
			message =Constantes.CODIGO_19;
		} else {//Error al validar el token
			message =Constantes.CODIGO_22;
		}
		//httpServletResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Sin acceso");
		ModelResponse modelResponse = new ModelResponse();
		modelResponse.setWsrest(new ModelInformacionWS());
		modelResponse.setCode(Constantes.CODIGO_400);
		modelResponse.setStatus(Constantes.ESTATUS_ERROR);
		modelResponse.setMessage("");
		modelResponse.setCausa(message);
		OutputStream out = httpServletResponse.getOutputStream();
	    out.write(new ObjectMapper().writeValueAsBytes(modelResponse));
	    out.flush();
	}
}
