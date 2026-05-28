import java.util.*;

public class SalesTracker {
    private TreeMap<String, Integer> sales = new TreeMap<>();

    // Добавить продажу
    public void addSale(String product) {
        sales.put(product, sales.getOrDefault(product, 0) + 1);
    }

    public void printSales() {
        if (sales.isEmpty()) {
            System.out.println("Продаж нет.");
            return;
        }
        System.out.println("=== Проданные товары (по алфавиту) ===");
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            System.out.println(entry.getKey() + " – " + entry.getValue() + " шт.");
        }
    }

    public int totalItems() {
        int total = 0;
        for (int count : sales.values()) {
            total += count;
        }
        return total;
    }

    public String mostPopular() {
        if (sales.isEmpty()) return null;
        String best = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : sales.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                best = entry.getKey();
            }
        }
        return best + " (" + maxCount + " шт.)";
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SalesTracker tracker = new SalesTracker();

        System.out.println("=== Учёт продаж (TreeMap) ===");
        System.out.println("Команды: add <товар>, list, total, popular, exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) break;

            if (input.startsWith("add ")) {
                String product = input.substring(4);
                tracker.addSale(product);
                System.out.println("Продажа добавлена: " + product);
            } else if (input.equalsIgnoreCase("list")) {
                tracker.printSales();
            } else if (input.equalsIgnoreCase("total")) {
                System.out.println("Всего продано товаров: " + tracker.totalItems());
            } else if (input.equalsIgnoreCase("popular")) {
                System.out.println("Наиболее популярный: " + tracker.mostPopular());
            } else {
                System.out.println("Неизвестная команда");
            }
        }
        scanner.close();
    }
}