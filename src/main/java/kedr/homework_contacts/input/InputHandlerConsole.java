package kedr.homework_contacts.input;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import kedr.homework_contacts.ContactStorage;
import kedr.homework_contacts.FileStorage;
import kedr.homework_contacts.config.AppDataConfig;
import kedr.homework_contacts.exception.WrongInputException;
import kedr.homework_contacts.utility.StringToContactMapper;
import org.springframework.stereotype.Service;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

@Service
public class InputHandlerConsole implements InputHandler {

    private ContactStorage contactStorage;
    private FileStorage fileStorage;
    private StringToContactMapper mapper;
    private final AppDataConfig dataConfig;


    public InputHandlerConsole(ContactStorage contactStorage, FileStorage fileStorage, StringToContactMapper mapper, AppDataConfig dataConfig) {
        this.contactStorage = contactStorage;
        this.fileStorage = fileStorage;
        this.mapper = mapper;
        this.dataConfig = dataConfig;
    }

    @Override
    @PostConstruct
    public void readerInfoFromUser() {
        String input;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println(dataConfig.getInputForm());
            input = scanner.nextLine();

            if (input.equals("exit")) {
                break;
            }
            if (input.equals("print")){
                contactStorage.printContacts();
                continue;
            }
            if (input.equals("delete contact")){
              //  Scanner scannerEmail = new Scanner(System.in);
               String email = scanner.nextLine();
               contactStorage.deleteByEmail(email);
               continue;
            }

            try {
                if (input.matches(dataConfig.getCheckInputFormRegex())) {
                    System.out.println("успешный ввод");
                    contactStorage.add(mapper.mappingInputToContact(input));
                } else
                    throw new WrongInputException(input + ": " + dataConfig.getException());

            } catch (WrongInputException w) {
                System.out.println(w.getMessage());
            }
        }
    }

    @Override
    @PreDestroy
    public void writeContactStorageToFile() throws IOException {
        System.out.println("end");

        Path path = Paths.get(fileStorage.getPath());
        if (!Files.exists(path)){
            Files.createFile(path);
        }

        List<String> lines = contactStorage.getContactsLines();
        for (String line : lines) {
            Files.writeString(path, line, StandardCharsets.UTF_8);
        }
    }

}
