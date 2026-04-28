package kedr.homework_contacts.utility;


import kedr.homework_contacts.Contact;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public abstract class StringToContactMapper {

    /**  Здесь в метод класса StringToContactMapper (singleton) внедряю бин Contact (prototype).
     * Для этого применяется @Lookup в созданном
     * абстракном методе и основной класс делается тоже абстрактным */
    public Contact mappingInputToContact(String input) {
        Contact contact = createContact();
        List<String> dataList = Arrays.stream(input.split(";")).toList();
        for (int i = 0; i < dataList.size(); i++) {
            if (i == 0) {
                contact.setFullName(dataList.get(i).trim());
            }
            if (i == 1) {
                contact.setPhoneNumber(dataList.get(i).trim());
            }
            if (i == 2) {
                contact.setEmail(dataList.get(i).trim());
            }
        }
        return contact;
    }

    @Lookup
    protected abstract Contact createContact();  // https://giga.chat/link/gcswMYbgYW  (см. пример про \Теперь при каждом вызове car.addPassenger() будет создаваться новый Passenger​\
}
