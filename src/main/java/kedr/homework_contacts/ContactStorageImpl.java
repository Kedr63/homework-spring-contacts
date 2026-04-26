package kedr.homework_contacts;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ContactStorageImpl implements ContactStorage {

    private List<Contact> contactList;

    public ContactStorageImpl() {
        this.contactList = new ArrayList<>();
    }


    @Override
    public void add(Contact contact) {
        contactList.add(contact);
    }


    @Override
    public void deleteByEmail(String email) {
        int initSize = contactList.size();

        for (Contact contact : contactList){
            String realEmail = contact.getEmail();
            if (email.equals(realEmail)){
                contactList.remove(contact);
                System.out.println("contact delete");
                break;
            }
        }

        if (initSize == contactList.size()){
            System.out.println("нет контакта с таким email");
        }
    }

    @Override
    public void printContacts() {
        StringBuilder builder = new StringBuilder();
        for (Contact contact : contactList){
            builder.append(contact.getFullName()).append("|");
            builder.append(contact.getPhoneNumber()).append("|");
            builder.append(contact.getEmail()).append("\n");
        }
        System.out.println(builder);
    }

    @Override
    public List<String> getContactsLines() {
        List<String> contactToString = new ArrayList<>();
        StringBuilder builder = new StringBuilder();
        for (Contact contact : contactList){
            builder.append(contact.getFullName()).append(";");
            builder.append(contact.getPhoneNumber()).append(";");
            builder.append(contact.getEmail()).append("\n");
            contactToString.add(builder.toString());
        }

        return contactToString;
    }

    @Override
    public List<Contact> getContactsList() {
        return List.of();
    }
}
