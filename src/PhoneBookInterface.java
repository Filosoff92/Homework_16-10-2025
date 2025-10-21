import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

interface PhoneBookInterface {
    void add(String lastName, String phoneNumber);
    List<String> get(String lastName);
}

class PhoneBook implements PhoneBookInterface {
    private Map<String, List<String>> phoneBook = new HashMap<>();

    @Override
    public void add(String lastName, String phoneNumber) {
        phoneBook.computeIfAbsent(lastName, k -> new ArrayList<>()).add(phoneNumber);
    }

    @Override
    public List<String> get(String lastName) {
        return phoneBook.getOrDefault(lastName, new ArrayList<>());
    }

    public static void main(String[] args) {
        PhoneBook myPhoneBook = new PhoneBook();

        myPhoneBook.add("Ivanov", "123-456");
        myPhoneBook.add("Petrov", "234-567");
        myPhoneBook.add("Ivanov", "345-678");
        myPhoneBook.add("Sidorov", "456-789");

        System.out.println("Телефоны Ivanov: " + myPhoneBook.get("Ivanov"));
        System.out.println("Телефоны Petrov: " + myPhoneBook.get("Petrov"));
        System.out.println("Телефоны Sidorov: " + myPhoneBook.get("Sidorov"));
        System.out.println("Телефоны Smirnov: " + myPhoneBook.get("Smirnov"));
    }
}
