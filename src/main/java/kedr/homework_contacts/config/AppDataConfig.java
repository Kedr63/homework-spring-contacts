package kedr.homework_contacts.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
public class AppDataConfig {

    @Value("${app.inputForm}")
    private String inputForm;
    @Value("${app.checkInputFormRegex}")
    private String checkInputFormRegex;
    @Value("${app.exception}")
    private String exception;

}
