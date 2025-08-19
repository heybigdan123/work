package mx.ine.bitacora.security;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.jboss.logging.Logger;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class XSSPreventionFilter implements Filter {
	
	private static final Logger LOGGER = Logger.getLogger(XSSPreventionFilter.class);
	
	/**
     * Variable del modo de operaci&oacute;n del filtro
     * <p>
     * <ul> <li>0 - Filtro deshabilitado.</li> <li>1 - Filtro habilitado. Si se detecta un ataque cross-site scripting,
     * para detener el ataque, el navegador desinfectar&aacute; la p&aacute;gina.</li> <li>1; mode=block - Filtro
     * habilitado. En lugar de desinfectar la p&aacute;gina, cuando se detecta un ataque XSS, el navegador
     * evitar&aacute; la representaci&oacute;n de la p&aacute;gina.</li> <li>1; report=http://[DOMINIO]/report_URI -
     * Filtro habilitado. El navegador desinfectar&aacute; la p&aacute;gina e informar&aacute; de la infracci&oacute;n.
     * Esta es una funci&oacute;n de Chromium que utiliza informes de violaci&oacute;n de CSP para enviar detalles a un
     * URI de su elecci&oacute;n.</li> </ul>
     */
    private String mode = "1";
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        LOGGER.trace("Inicializando el filtro XSSFilter");

        String configMode = filterConfig.getInitParameter("mode");
        if (StringUtils.isNotBlank(configMode)) {
            mode = configMode;
        }
    }
	
    /**
     * {@inheritDoc}
     */
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        LOGGER.trace("Procesando el filtro XSSFilter");
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        XSSRequestWrapper wrapper = new XSSRequestWrapper(httpServletRequest);
        httpServletResponse.setHeader("X-XSS-Protection", mode);

        String uriAux = wrapper.getRequestURI();
        String uri = wrapper.stripXSS(uriAux);

        if (uriAux != null && uri != null && !uriAux.equalsIgnoreCase(uri) && !httpServletResponse.isCommitted()) {
            throw new ServletException("Se encontraron smbolos no permitidos");
        }

        filterChain.doFilter(wrapper, httpServletResponse);
        
        try {
            if(!httpServletResponse.isCommitted()){
	        	httpServletResponse.resetBuffer();
				httpServletResponse.setStatus(400);
				httpServletResponse.setContentType("application/json");
				httpServletResponse.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Se encontraron smbolos no permitidos");  
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void destroy() {
        LOGGER.trace("Destruyendo el filtro XSSFilter");
    }
    
    
}
