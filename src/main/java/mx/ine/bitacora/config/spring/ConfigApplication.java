package mx.ine.bitacora.config.spring;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


@Configuration
@Import({ConfigBeans.class,  ConfigSecurity.class, ConfigPersistenceMain.class,
	ConfigPersistenceMainAdminReportes.class, ConfigPersistenceMainAppMoviles.class, ConfigPersistenceMainINSA2Reportes.class})
public class ConfigApplication {

}
