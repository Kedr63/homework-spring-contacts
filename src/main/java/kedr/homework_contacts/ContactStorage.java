package kedr.homework_contacts;

import java.util.List;

public interface ContactStorage {

    void add(Contact contact);
    void deleteByEmail(String email);
    void printContacts();
    List<String> getContactsLines();
    List<Contact> getContactsList();



}
