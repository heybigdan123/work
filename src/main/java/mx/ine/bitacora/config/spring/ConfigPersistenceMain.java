package mx.ine.bitacora.config.spring;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@PropertySource("classpath:ApplicationConfig.properties")
public class ConfigPersistenceMain {
	
	private final Environment environment;
	
	/**
     * Constructor con par&aacute;metros.
     *
     * @param environment objeto que contiene las propiedades de la aplicaci&oacute;n.
     *
     * @author alberto.balam
     * @since 14/07/2019
     */
    @Autowired
    public ConfigPersistenceMain(Environment environment) {
        this.environment = environment;
    }
    
    /**
     * Funci&oacute;n que obtiene la instancia del bean {@code hibernateBatchSize}.
     *
     * @return la instancia del bean {@code hibernateBatchSize}.
     *
     * @author alberto.balam
     * @since 14/07/2019
     */
    @Bean
    public String hibernateBatchSize() {
        return environment.getProperty("hibernate.batch_size");
    }
    
    /**
     * Funci&oacute;n que determina las propiedades que se utilizar&aacute;n para la conexi&oacute;n de la base de
     * datos.
     *
     * @return las propiedades que se utilizar&aacute;n para la conexi&oacute;n de la base de datos.
     *
     * @author alberto.balam
     * @since 14/07/2019
     */
    @Bean
    public Properties hibernateProperties() {
        Properties properties = new Properties();
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.Oracle12cDialect");
        properties.setProperty("hibernate.show_sql", "true");
        properties.setProperty("hibernate.format_sql", "true");
        properties.setProperty("hibernate.use_sql_comments", "true");
        properties.setProperty("hibernate.ejb.naming_strategy", "org.hibernate.cfg.ImprovedNamingStrategy");
        properties.setProperty("hibernate.transaction.manager_lookup_class",
                "org.jboss.cache.transaction.JBossTransactionManagerLookup");
        properties.setProperty("hibernate.jdbc.batch_size", hibernateBatchSize());
        properties.setProperty("hibernate.max_fetch_depth", "1");
        properties.setProperty("hibernate.order_inserts", "true");
        properties.setProperty("hibernate.order_updates", "true");
        properties.setProperty("hibernate.transaction.jta.platform",
                "org.hibernate.service.jta.platform.internal.JBossAppServerJtaPlatform");
        properties.setProperty("hibernate.generate_statistics", "false");
        properties.setProperty("org.hibernate.flushMode", "AUTO");

        return properties;
    }
    
}
