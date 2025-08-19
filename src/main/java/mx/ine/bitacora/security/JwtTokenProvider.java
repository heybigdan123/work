/**
 * @(#)JwtTokenProvider.java 22/08/2018
 * <p>
 * Copyright (C) 2017 Instituto Nacional Electoral (INE).
 * <p>
 * Todos los derechos reservados.
 */
package mx.ine.bitacora.security;

import org.jboss.logging.Logger;
import org.springframework.stereotype.Component;

/**
 * Construye el JWT.
 * 
 * @author INE
 * @copyright Direcci&oacute;n de Sistemas - INE
 * @since 22/08/2018
 */
@Component
//@CommonsLog
public class JwtTokenProvider { 
	
	private static final Logger logger = Logger.getLogger(JwtTokenProvider.class);
	
	/**
	 * Llave para firmar el JWT.
	 */
	/*
	 * @Autowired private String appMovilK;
	 */
	
	
	/**
	 * Obtiene el usuario contenido en el JWT.
	 *
	 * @param token JWT.
	 * @return usuario.
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
//	@SuppressWarnings("unchecked")
//	public DTOResultado getUserFromJWT(String token) {
//		//Claims claims = Jwts.parser() .setSigningKey(appMovilK) .parseClaimsJws(token) .getBody();
//		Claims claims =null;
//		//DTOResultado dtoResultado = new DTOResultado();
////		dtoResultado.setUid(claims.getSubject());
////		dtoResultado.setCn((String)claims.get(Constantes.NOMBRE));
////		dtoResultado.setIdEdo((Integer)claims.get(Constantes.ID_ESTADO));
////		dtoResultado.setIdDto((Integer)claims.get(Constantes.ID_DISTRITO));
//		List<String> lista = new ArrayList<>();
//		try {// validar si el token trae lista de roles 
//			lista = (List<String>) claims.get(Constantes.ROL);
//		} catch (Exception e) {
//			String rol =  (String) claims.get(Constantes.ROL);
//			lista.add(rol);
//		}
//		dtoResultado.setRoles(lista) ;
//		dtoResultado.setTituloPersonal((String)claims.get(Constantes.PUESTO));
//		dtoResultado.setOu((String)claims.get(Constantes.AREA_ADSCRIPCION));
//		dtoResultado.setMail((String)claims.get(Constantes.CORREO));
//		
//		return dtoResultado;
//	}
	
	/**
	 * Valida el JWT recibido.
	 *
	 * @param authToken JWT
	 * @return si es v&aacute;lido o no el JWT
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
	public boolean validateToken(String authToken) {
		//Jwts.parser().setSigningKey(appMovilK).parseClaimsJws(authToken);
		return true;
	}

		
	
}