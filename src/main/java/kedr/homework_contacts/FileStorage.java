package kedr.homework_contacts;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
@Getter
public class FileStorage {

    @Value("${file.path}")
    private String path;

//    public String getPath() {
//        return path;
//    }
}
