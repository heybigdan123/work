package mx.ine.bitacora.config.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.core.env.Environment;
import org.springframework.jndi.JndiTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.scheduling.annotation.EnableAsync;

@Configuration
@PropertySource("classpath:ApplicationConfig.properties")
@ComponentScan(basePackages = {"mx.ine.reportes.pao","mx.ine.bitacora","mx.ine.insa2.historicos","mx.ine.insa2.sincroniza","mx.ine.service.movil", "mx.ine.bitacoraMovil", 
		"mx.ine.bitacoraMovil.dao", "mx.ine.bitacoraMovil.as"})  
@EnableAsync
public class ConfigBeans {
	
	private final Environment environment;
    private final JndiTemplate jndiTemplate;
    
    /**
     * Constructor con par&aacute;metros.
     *
     * @param environment objeto que contiene las propiedades de la aplicaci&oacute;n.
     *
     * @author alberto.balam
     * @since 14/07/2019
     */
    @Autowired
    public ConfigBeans(Environment environment) {
        this.environment = environment;
        this.jndiTemplate = new JndiTemplate();
    }
    
    /**
     * Funci&oacute;n que obtiene la instancia del bean {@code messageSource}.
     *
     * @return la instancia del bean {@code messageSource}.
     *
     * @author alberto.balam
     * @since 14/07/2019
     */
    @Bean (name ="messageSource")
    public MessageSource messageSource() {
        ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
        messageSource.setDefaultEncoding("UTF-8");
        String[] arrayBaseNames = { "GenericConstants", "MessageResources","ApplicationConfig"};
        messageSource.setBasenames(arrayBaseNames);
        return messageSource;
    }
    
    /**
     * Funci&oacute;n que obtiene la instancia del bean {@code rutaGluster}.
     *
     * @return la instancia del bean {@code rutaGluster}.
     *
     * @throws NamingException en caso de ocurrir un error al obtener el valor del JNDI.
     * @author alberto.balam
     * @throws javax.naming.NamingException 
     * @since 14/07/2019
     */
//   // @Bean
//    public String rutaGluster() throws javax.naming.NamingException {
//        String jndiRutaGluster = environment.getProperty("jndi.gluster.path");
//        return jndiTemplate.lookup(jndiRutaGluster, String.class);
//    }
    
    /**
	 * 
	 * M�todo que se agrega por el jar de funciones
	 * comunes. Se mandan los valores en nulos.
	 * 
     * Funci�n que obtiene la instancia del bean {@code mailSender}.
     *
     * @return Instancia del bean {@code mailSender}.
     *
     * @author INE
     * @since 17/10/2018
     */
    @Bean
    public JavaMailSender mailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        mailSender.setDefaultEncoding("UTF-8");
        mailSender.setHost(null);
        mailSender.setUsername(null);
        mailSender.setPassword(null);

        return mailSender;
    }
    
    @Bean(name="urlWSCSRFBitacora")
    public String urlWSCSRFBitacora() {
    	return environment.getProperty("#{urlWSCSRFbitacora}");
    }
    
    @Bean(name="passwdUser")
    public String passwdUser() {
    	return environment.getProperty("#{passwdConfigSecUser}");
    }
    
    @Bean(name="passwdAdmin")
    public String passwdAdmin() {
    	return environment.getProperty("#{passwdConfigSecAdmin}");
    }
    
    /**
     * Funci&oacute;n que obtiene la instancia del bean {@code appMovilK}.
     *
     * @return la instancia del bean {@code appMovilK}.
     *
     * @throws NamingException en caso de ocurrir un error al obtener el valor del JNDI.
     * @author julio.lopez
     * @throws javax.naming.NamingException 
     * @since 21/08/2019
     */
	/*
	 * @Bean public String appMovilK() throws javax.naming.NamingException { String
	 * appMovilK = environment.getProperty("app.appMovilK"); return
	 * jndiTemplate.lookup(appMovilK, String.class); }
	 */
    
    
	/*
	 * @Bean public String validarToken() throws javax.naming.NamingException {
	 * String validarToken = environment.getProperty("app.validarToken"); return
	 * jndiTemplate.lookup(validarToken, String.class); }
	 */

}
