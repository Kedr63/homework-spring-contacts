package kedr.homework_contacts.input;

import java.io.IOException;

public interface InputHandler {

    void readerInfoFromUser() throws IOException;
    void writeContactStorageToFile() throws IOException;
   // Contact mappingInputToContact(String input);
}
