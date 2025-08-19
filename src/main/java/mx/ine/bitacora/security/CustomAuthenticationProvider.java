package mx.ine.bitacora.security;

import org.jboss.logging.Logger;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;


/**
 * Clase encargada de recuperar la informaci&oacute;n del usuario que esta intentando ingresar al sistema.
 *
 * @author Jos&eacute; Carlos Ortega Romano
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 23/06/2017
 */
@Service("authenticationProvider")
public class CustomAuthenticationProvider implements AuthenticationProvider {
	private static final Logger logger = Logger.getLogger(CustomAuthenticationProvider.class);
	
//	@Autowired
//    @Qualifier("userDetailsService")
//    private CustomUserDetailsService userDetailsService;
//	
//	/**
//     * {@inheritDoc}
//     */
//    @Override
//    public Authentication authenticate(Authentication authentication) throws BadCredentialsException {
//        try {
//            UserDetails userDetails = userDetailsService.cargarUsuario(authentication);
//
//            return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
////        } catch (ServiceAdminLdapException e) {
//        } catch (Exception e) {
//        	logger.error("Error CustomAuthenticationProvider - authenticate(): ", e);
//            throw new BadCredentialsException(e.getMessage());
//        }
//    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }
    
    @Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		// TODO Auto-generated method stub
		return null;
	}
}
