/**
 * @(#)JwtAuthenticationFilter.java 22/08/2018
 * <p>
 * Copyright (C) 2017 Instituto Nacional Electoral (INE).
 * <p>
 * Todos los derechos reservados.
 */
package mx.ine.bitacora.security;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import mx.ine.bitacora.util.Constantes;
//import mx.ine.service.movil.dto.DTOResultado;


/**
 * Filtro para validar el JWT.
 * @author INE
 * @copyright Direcci&oacute;n de Sistemas - INE
 * @since 22/08/2018
 */
//@CommonsLog
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	@Autowired
    private JwtTokenProvider tokenProvider;
	
//	@Autowired
//    private CustomUserDetailsService customUserDetailsService;
//	
	/**
	 * {@inheritDoc}
	 */
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			if (request.getMethod().equalsIgnoreCase(RequestMethod.OPTIONS.name()))
				return;
			
			String jwt = getJwtFromRequest(request);
			
			if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
				//DTOResultado user = tokenProvider.getUserFromJWT(jwt);
				
			//	UserDetails userDetails = customUserDetailsService.cargarUsuarioToken(user);
				UserDetails userDetails= null;
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());				
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
		} catch(SignatureException ex) {
//			logger.error("Firma de token invalido ");
			response.setStatus(Constantes.CODIGO_401);
		} catch(MalformedJwtException ex) {
//			logger.error("Token invalido");
			response.setStatus(Constantes.CODIGO_402);
		} catch(ExpiredJwtException ex) {
//			logger.error("Token caducado");
			response.setStatus(Constantes.CODIGO_403);
		} catch(UnsupportedJwtException ex) {
//			logger.error("Token no soportado");
			response.setStatus(Constantes.CODIGO_405);
		} catch(IllegalArgumentException ex) {
//			logger.error("Usuario de token invalido");
			response.setStatus(Constantes.CODIGO_406);
		} catch(Exception ex) {
//			logger.error("Error al validar el token", ex);
			response.setStatus(Constantes.CODIGO_407);
		}
		
		filterChain.doFilter(request,  response);
	}
	
	/**
	 * Recupera el JWT de la petici&oacute;n.
	 *
	 * @param request petici&oacute;n.
	 * @return JWT.
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
	private String getJwtFromRequest(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authorization");
		if (StringUtils.hasText(bearerToken)) {
            return bearerToken;
        }
        return null;
	}
}
