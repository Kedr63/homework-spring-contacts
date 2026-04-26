package kedr.homework_contacts;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class ProfilePrinter {
    @Autowired
    private Environment env;

    @PostConstruct
    public void print() {
        System.out.println("Реально активные профили: " + String.join(", ", env.getActiveProfiles()));
    }
}
