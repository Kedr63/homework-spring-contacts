package kedr.homework_contacts;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main_test {
    public static void main(String[] args) throws IOException {
        Contact contact = new Contact();
        ContactStorageImpl contactStorage = new ContactStorageImpl();
        String name = "121212";
        //   String file = "/home/kedr/my_space/Skillbox/MyLearns_Spring/MyLearn_Spring/01_Intro_Spring_IoC_DI/homework_1.8/src/main/resources/default-contacts.txt";
        String file = "data/Contacts.txt";
        Path path = Paths.get(file);

        if (!Files.exists(path)) {
            Files.createFile(path);
            Files.writeString(path, name, StandardCharsets.UTF_8);

        } else {
            Files.writeString(path, name, StandardCharsets.UTF_8);
        }

        String tel = "+79991001001";
        if (tel.matches("\\+[7|8][0-9]{10}")) {
            System.out.println("input tel");
            contact.setPhoneNumber(tel);
            contactStorage.add(contact);
        }

    }
}
