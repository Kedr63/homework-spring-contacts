package kedr.homework_contacts.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@ComponentScan("kedr.homework_contacts")
@Configuration
@PropertySource("classpath:application.yml")
public class DefaultAppConfig {

}
