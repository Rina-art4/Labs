public class Main {
    public static void main(String[] args) {

        System.out.println("=== Задание 1. Собственная HashTable ===");
        HashTable<String, Integer> table = new HashTable<>(16);

        table.put("apple", 5);
        table.put("banana", 3);
        table.put("orange", 7);

        System.out.println("Размер таблицы: " + table.size());
        System.out.println("Значение по ключу banana: " + table.get("banana"));

        table.put("banana", 10);
        System.out.println("Обновленное значение banana: " + table.get("banana"));

        System.out.println("Удалено значение по ключу apple: " + table.remove("apple"));
        System.out.println("Размер таблицы после удаления: " + table.size());
        System.out.println("Пуста ли таблица? " + table.isEmpty());

        System.out.println("\n=== Задание 2. Телефонная книга (HashMap) ===");
        PhoneBook phoneBook = new PhoneBook();

        // Добавление контактов
        phoneBook.addContact("+7-999-123-45-67", 
            new Contact("Иван Петров", "ivan@example.com", "+7-999-123-45-67", "Москва, ул. Тверская, 10"));
        phoneBook.addContact("+7-999-234-56-78", 
            new Contact("Мария Сидорова", "maria@example.com", "+7-999-234-56-78", "Санкт-Петербург, Невский пр., 25"));
        phoneBook.addContact("+7-999-345-67-89", 
            new Contact("Алексей Иванов", "alex@example.com", "+7-999-345-67-89", "Новосибирск, ул. Ленина, 5"));

        // Вывод всех контактов
        phoneBook.printAllContacts();

        // Поиск контакта
        System.out.println("\nПоиск контакта по номеру +7-999-234-56-78:");
        Contact found = phoneBook.findContact("+7-999-234-56-78");
        if (found != null) {
            System.out.println("Найден: " + found);
        }

        // Проверка существования
        System.out.println("\nСуществует ли контакт +7-999-111-11-11? " + 
            phoneBook.containsContact("+7-999-111-11-11"));

        // Удаление контакта
        System.out.println("\nУдаление контакта +7-999-123-45-67:");
        phoneBook.removeContact("+7-999-123-45-67");

        // Вывод после удаления
        phoneBook.printAllContacts();

        // Демонстрация обработки ошибок
        System.out.println("\nПопытка добавить контакт с пустым номером:");
        try {
            phoneBook.addContact("", new Contact("Тест", "test@example.com", "", ""));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}