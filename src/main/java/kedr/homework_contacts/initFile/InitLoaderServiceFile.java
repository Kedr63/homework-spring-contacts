package kedr.homework_contacts.initFile;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Service
@Profile("init")
public class InitLoaderServiceFile implements InitLoaderService {

    @Value("classpath:${file.import}")
    Resource pathLoadFile;

    @Override
    public String readFileContent() throws IOException {

       if (pathLoadFile.exists()){
          try (InputStream inputStream = pathLoadFile.getInputStream()){
              return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
          }
       } else {
           throw new IOException("файл для инициализации не найден по пути: " + pathLoadFile.getFilename());
       }
    }
}