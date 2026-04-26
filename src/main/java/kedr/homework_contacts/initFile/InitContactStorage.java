package kedr.homework_contacts.initFile;

import jakarta.annotation.PostConstruct;
import kedr.homework_contacts.ContactStorage;
import kedr.homework_contacts.utility.StringToContactMapper;
import lombok.AllArgsConstructor;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@AllArgsConstructor
@Profile("init")
public class InitContactStorage {

    private ContactStorage contactStorage;
    private InitLoaderService initLoaderServiceFIle;
    private StringToContactMapper mapper;

    @PostConstruct
    public void fillContactStorage() throws IOException {

        String linesFile = initLoaderServiceFIle.readFileContent();
        List<String> lines =Arrays.asList(linesFile.split("\n"));
        lines.forEach(line -> contactStorage.add(mapper.mappingInputToContact(line)));
    }
}
