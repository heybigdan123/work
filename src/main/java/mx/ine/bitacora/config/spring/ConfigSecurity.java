package mx.ine.bitacora.config.spring;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfFilter;

import mx.ine.bitacora.security.CsrfTokenResponseHeaderBindingFilter;
import mx.ine.bitacora.security.JwtAuthenticationEntryPoint;
import mx.ine.bitacora.security.JwtAuthenticationFilter;
import mx.ine.bitacora.security.RESTAuthenticationFailureHandler;
import mx.ine.bitacora.security.RESTAuthenticationSuccessHandler;

/**
 * Clase de configuraci&oacute;n que define las propiedades de la seguridad de
 * la aplicaci&oacute;n.
 *
 * @author alberto.balam
 * @copyright Direcci&oacute;n de sistemas - INE
 * @since 14/07/2019
 */
@Configuration
@EnableWebSecurity
@PropertySource("classpath:ApplicationConfig.properties")
@Order(1)
public class ConfigSecurity  {
	
	@SuppressWarnings("unused")
	private final Environment environment;

	
	@Autowired
	public ConfigSecurity(Environment environment) {
		this.environment = environment;
	}
	
	
//	@Autowired
//	private RESTAuthenticationEntryPoint authenticationEntryPoint;
	@Autowired
	private RESTAuthenticationFailureHandler authenticationFailureHandler;
	@Autowired
	private RESTAuthenticationSuccessHandler authenticationSuccessHandler;
	
		
//	@SuppressWarnings("unused")
//	@Override
//	  protected void configure(AuthenticationManagerBuilder builder) throws Exception {
//		  
//		  String passwdUser=this.environment.getProperty("passwdConfigSecUser");
//				JndiTemplate jndiPasswdUser=new JndiTemplate();
//			
//			 String passwdAdmin=this.environment.getProperty("passwdConfigSecAdmin");
//				JndiTemplate jndiPasswdAdmin=new JndiTemplate();
//		  
//	    builder.inMemoryAuthentication().withUser("wsBitacora").password(passwdUser).roles("USER").and().withUser("admin")
//	        .password(passwdAdmin).roles("ADMIN");
//	  }
	
	 @Bean
	    public InMemoryUserDetailsManager userDetailsService() {
		 
		 String passwdUser=this.environment.getProperty("passwdConfigSecUser");
		 
		 String passwdAdmin=this.environment.getProperty("passwdConfigSecAdmin");
		 
	        UserDetails user = User.withDefaultPasswordEncoder()
	            .username("wsBitacora")
	            .password(passwdUser)
	            .roles("USER")
	            .build();
	        
	        UserDetails admin = User.withDefaultPasswordEncoder()
		            .username("admin")
		            .password(passwdAdmin)
		            .roles("ADMIN")
		            .build();
	        
	        ArrayList<UserDetails> listaUsuarios = new ArrayList<UserDetails>();
	        listaUsuarios.add(user);
	        listaUsuarios.add(admin);
	        
	        return new InMemoryUserDetailsManager(listaUsuarios);
	    }
	
	
	
//	@Override
//    protected void configure(HttpSecurity http) throws Exception {      
//			
//
//		
//		http.csrf().disable().cors()
//		.and()
//    	.headers().and()
//    	.authorizeRequests()
//    	.antMatchers(HttpMethod.POST, "/ws/registraBitacora/**").permitAll()
//    	.antMatchers(HttpMethod.POST, "/ws/registraAccMod/**").permitAll()
//    	.antMatchers(HttpMethod.GET, "/ws/cert/**").permitAll()
////		.antMatchers(HttpMethod.OPTIONS,"/ws/**").permitAll()	
//		.anyRequest().authenticated();
//	    http.formLogin().successHandler(authenticationSuccessHandler);
//	    http.formLogin().failureHandler(authenticationFailureHandler);
//	    http.logout().logoutSuccessUrl("/");
//	    
//	    
//	    // CSRF tokens handling
//	    http.addFilterAfter(new CsrfTokenResponseHeaderBindingFilter(), CsrfFilter.class);
//		
////		and()
////		.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//    }
    
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http.csrf(c -> c.disable()).cors();
		http.authorizeRequests(auth ->
		auth.requestMatchers(HttpMethod.POST,"/ws/registraBitacora/**").permitAll()
		.requestMatchers(HttpMethod.POST,"/ws/registraAccMod/**").permitAll()
		.requestMatchers(HttpMethod.GET,"/ws/cert/**").permitAll()
		.anyRequest().authenticated());
		
		http.formLogin().successHandler(authenticationSuccessHandler);
	    http.formLogin().failureHandler(authenticationFailureHandler);
	    http.logout().logoutSuccessUrl("/");
	    
	    http.addFilterAfter(new CsrfTokenResponseHeaderBindingFilter(), CsrfFilter.class);
		
		return http.build();
	}
	
	
	
//	@Override
//    protected void configure(HttpSecurity httpSecurity) throws Exception {      
//
//			
//		httpSecurity.csrf().disable()
//		.cors().and()
//    	.headers().and()
//    	.authorizeRequests()
//    	.antMatchers(HttpMethod.POST, "/ws/registraBitacora/**").permitAll()
//    	.antMatchers(HttpMethod.POST, "/ws/registraAccMod/**").permitAll()
//		.antMatchers(HttpMethod.GET, "/ws/cert/**").permitAll()
//		.antMatchers(HttpMethod.OPTIONS,"/ws/**").permitAll()			
//    	.anyRequest().authenticated().and()
//		.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//
//
//    }
	
	/**
	 * Manejador de petici&oacute;n sin autorizaci&oacute;.
	 */
	@SuppressWarnings("unused")
	@Autowired
	private JwtAuthenticationEntryPoint unauthorizedHandler;
	
	/**
	 * Obtiene la instancia del bean encargado de autenticar el JWT.
	 *
	 * @return instancia del bean {@code JwtAuthenticationFilter}.
	 *
	 * @author INE
	 * @since 22/08/2018
	 */
	@Bean
	public JwtAuthenticationFilter jwtAuthenticationFilter() {
		return new JwtAuthenticationFilter();
	}

//	/**
//     * {@inheritDoc}
//     */
//	@Bean(BeanIds.AUTHENTICATION_MANAGER)
//	@Override
//	public AuthenticationManager authenticationManagerBean() throws Exception {
//		return super.authenticationManagerBean();
//	}
	
	
	
//	@Bean
//   	CorsConfigurationSource corsConfigurationSource() {
//		
////		  CorsConfiguration configuration = new CorsConfiguration();
////		  configuration.setAllowedOrigins(Arrays.asList( "http://localhost:3000",
////		  "https://localhost:8443", "https://pru-pef21-deceyecintra-ws.ine.mx",
////		  "https://reportes-deceyec-pruebas.ine.mx",
////		  "https://reportes-deceyec-capacita.ine.mx",
////		  "https://reportes-deceyec-seguridad.ine.mx", "https://reclutaseycae.ine.mx/"
////		  /*,"*"*/
////		  )); configuration.setAllowedMethods(Arrays.asList("POST",
////		  "GET","OPTIONS"));
////		  configuration.setAllowedHeaders(Arrays.asList("Access-Control-Allow-Headers",
////		  "Access-Control-Request-Headers", "Access-Control-Request-Method",
////		  "Access-Control-Allow-Origin", "Origin", "X-Requested-With", "Content-Type",
////		  "Accept")); UrlBasedCorsConfigurationSource source = new
////		  UrlBasedCorsConfigurationSource(); source.registerCorsConfiguration("/**",
////		 configuration); return source;
//		
//		
//		CorsConfiguration configuration = new CorsConfiguration();
////		configuration.setAllowedOrigins(Arrays.asList("*"));
//		configuration.setAllowedOrigins(Arrays.asList("null","https://localhost:8443"));
//		configuration.setAllowCredentials(true);
//		configuration.setAllowedMethods(Arrays.asList("POST","OPTIONS"));
//		configuration.setAllowedHeaders(Arrays.asList("Access-Control-Allow-Headers", "Access-Control-Request-Headers",
//				"Access-Control-Request-Method", "Access-Control-Allow-Origin", "Origin", "X-Requested-With",
//				"Content-Type", "Accept", "Authorization"));
//		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//		source.registerCorsConfiguration("/**", configuration);
//		return source;
//   	}
	
	
	
}
