package mx.ine.bitacora.config.spring;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.datasource.lookup.JndiDataSourceLookup;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@PropertySource("classpath:ApplicationConfig.properties")
public class ConfigPersistenceMainAppMoviles {
	
	private final Environment environment;

    private final Properties hibernateProperties;
    
    public ConfigPersistenceMainAppMoviles (Environment environment, @Qualifier("hibernateProperties") Properties hibernateProperties) {
    	this.environment = environment;
        this.hibernateProperties = hibernateProperties;
    }
    
	/*
	 * //@Bean //transactionManagerAppMoviles public LocalSessionFactoryBean
	 * sessionFactoryAppMovil() { LocalSessionFactoryBean sessionFactory = new
	 * LocalSessionFactoryBean();
	 * sessionFactory.setDataSource(dataSourceAppMovil());
	 * sessionFactory.setPackagesToScan(new String[] { "mx.ine.bitacoraMovil.dto"
	 * }); sessionFactory.setHibernateProperties(hibernateProperties); return
	 * sessionFactory; }
	 */
    
    /**
     * Funci�n que obtiene la instancia del bean {@code dataSource}.
     *
     * @return la instancia del bean {@code dataSource}. 
     */
//    @Bean
//    public DataSource dataSourceAppMovil() {
//        JndiDataSourceLookup dataSourceLookup = new JndiDataSourceLookup();
//        String jndiDatasource = environment.getProperty("dataSource.jndiNameAppMoviles");
//        return dataSourceLookup.getDataSource(jndiDatasource);
//    }
    
//    @Bean
//    @Autowired
//    public HibernateTransactionManager transactionManagerAppMoviles( SessionFactory sessionFactoryAppMovil) {   
//       HibernateTransactionManager txManager = new HibernateTransactionManager();
//       txManager.setSessionFactory(sessionFactoryAppMovil);  
//       
//       return txManager;
//    }

}
