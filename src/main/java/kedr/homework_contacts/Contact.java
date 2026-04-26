package kedr.homework_contacts;

import lombok.Getter;
import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Scope("prototype")
@Component
public class Contact {

    private String fullName;
    private String phoneNumber;
    private String email;

}
