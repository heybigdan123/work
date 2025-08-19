package mx.ine.bitacora.config.spring;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

/**
 * Clase de configuraci&oacute;n para establecer la conversi&oacute;n de objeto a json y viceversa.
 *
 * @author INE
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 22/08/2018
 */
@Configuration
@EnableWebMvc
@ComponentScan(basePackages = { "mx.ine.bitacora.ws" })
public class ConfigWebMvc extends WebMvcConfigurationSupport {
	
	@SuppressWarnings("unused")
	private final long MAX_AGE_SECS = 3600;
	
	/**
	 * Obtiene la instancia de la clase encargada leer y escribir JSON.
	 *
	 * @return instancia del bean {@code MappingJackson2HttpMessageConverter}.
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
	@Bean
    public MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
        MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter = new MappingJackson2HttpMessageConverter();
        mappingJackson2HttpMessageConverter.setObjectMapper(objectMapper());
        return mappingJackson2HttpMessageConverter;
    }
	
	/**
	 * Obtiene la instancia de la clase que provee la funcionalidad de escritura y lecutra de JSON.
	 *
	 * @return instancia del bean {@code ObjectMapper}.
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper objMapper = new ObjectMapper();
        objMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objMapper.registerModule(new JavaTimeModule());
        return objMapper;
    }
    
    /**
     * {@inheritDoc}
     */
//	@Override
//	public void addCorsMappings(CorsRegistry registry) {
//		registry.addMapping("/**")
//	        .allowedOrigins("*")
//	        .allowedMethods("POST")
//	        .maxAge(MAX_AGE_SECS);
//	}
	@Override
    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
//        	.allowedOrigins("*")
//        	.allowedMethods("GET, POST, PATCH, PUT, DELETE, OPTIONS")
//        	.allowedHeaders("Access-Control-Allow-Headers, "
//		        			+ "Access-Control-Allow-Origin, "
//		        			+ "Origin, "
//		        			+ "X-Requested-With, "
//		        			+ "Content-Type, "
//		        			+ "Accept, "
//		        			+ "Authorization")
//	        .allowCredentials(true)
//	        .maxAge(3600);
		  registry.addMapping("/**")
      	.allowedOrigins("*")
      	.allowedMethods("POST, GET")
      	.allowedHeaders("Access-Control-Allow-Headers, Access-Control-Request-Headers, Access-Control-Request-Method, Access-Control-Allow-Origin, Origin, CommonsUtils-Requested-With, Content-Type, Accept, Authorization, X-XSRF-TOKEN")
	        //.exposedHeaders("*")
	        .allowCredentials(true)
	        .maxAge(3600);
    }
	
	/**
	 * {@inheritDoc}
	 */
	@Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.add(new MappingJackson2HttpMessageConverter());
        //converters.a
        super.configureMessageConverters(converters);
    }
	
	

}
