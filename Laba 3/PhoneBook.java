import java.util.HashMap;

public class PhoneBook {
    private final HashMap<String, Contact> phoneBook = new HashMap<>();

    // Добавление контакта по номеру телефона (ключ)
    public void addContact(String phoneNumber, Contact contact) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Номер телефона не может быть пустым");
        }
        if (contact == null) {
            throw new IllegalArgumentException("Контакт не может быть null");
        }
        phoneBook.put(phoneNumber, contact);
        System.out.println("Контакт добавлен: " + phoneNumber + " -> " + contact.getName());
    }

    // Поиск контакта по номеру телефона
    public Contact findContact(String phoneNumber) {
        Contact contact = phoneBook.get(phoneNumber);
        if (contact == null) {
            System.out.println("Контакт с номером " + phoneNumber + " не найден");
        }
        return contact;
    }

    // Удаление контакта по номеру телефона
    public Contact removeContact(String phoneNumber) {
        Contact removed = phoneBook.remove(phoneNumber);
        if (removed != null) {
            System.out.println("Контакт удален: " + phoneNumber + " -> " + removed.getName());
        } else {
            System.out.println("Контакт с номером " + phoneNumber + " не найден");
        }
        return removed;
    }

    // Проверка существования контакта
    public boolean containsContact(String phoneNumber) {
        return phoneBook.containsKey(phoneNumber);
    }

    // Получение количества контактов
    public int size() {
        return phoneBook.size();
    }

    // Вывод всех контактов
    public void printAllContacts() {
        if (phoneBook.isEmpty()) {
            System.out.println("Телефонная книга пуста");
            return;
        }

        System.out.println("\n=== Телефонная книга ===");
        for (HashMap.Entry<String, Contact> entry : phoneBook.entrySet()) {
            System.out.println("Номер: " + entry.getKey() + " | " + entry.getValue());
        }
        System.out.println("Всего контактов: " + size());
    }
}