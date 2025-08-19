package mx.ine.bitacora.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


@Component("springApplicationContextUtils")
@Scope("singleton")
public class ApplicationContextUtils implements ApplicationContextAware {
	
	/**
	 * Objeto que contiene la referencia al Applicaction Contex de Spring Framework.
	 */
	private static ApplicationContext applicationContext;
	
	/**
	 * Regresa el objeto que contiene la referencia al Applicaction Contex de 
	 * Spring Framework.
	 * 
	 * @return El valor del atributo <code>applicationContext</code>.
	 */
	public static ApplicationContext getApplicationContext() {
		return applicationContext;
	}
	
	/**
	 * Establece el objeto que contiene la referencia al Applicaction Contex de 
	 * Spring Framework.
	 * 
	 * @param applicationContext Objeto que contiene la referencia al Applicaction Contex de 
	 * Spring Framework.
	 */
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		 ApplicationContextUtils.applicationContext = applicationContext;
	}	

}
