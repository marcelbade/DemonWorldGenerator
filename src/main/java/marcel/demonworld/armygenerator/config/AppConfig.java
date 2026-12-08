package marcel.demonworld.armygenerator.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * Enables the use of application.properties
 */
@Configuration
@PropertySource("classpath:application.properties")
public class AppConfig {
}