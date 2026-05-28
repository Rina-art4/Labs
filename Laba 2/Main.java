public class Main {
    public static void main(String[] args) {
      
        Cat cat = new Cat("Барсик", 2, "Корм", "Шотландская");
        Parrot parrot = new Parrot("Кеша", 10, "Семечки", 30.5);
        Fish fish = new Fish("Немо", 1, "Планктон", "Морская");

        System.out.println("=== Список животных в лаборатории ===");
        
        // Массив базового типа (Полиморфизм в действии)
        Animal[] animals = {cat, parrot, fish};

        for (Animal a : animals) {
            a.displayInfo();
            a.makeSound();
            System.out.println("------------------------------------");
        }

        // Проверка статической переменной
        System.out.println("Всего объектов создано: " + Animal.getAnimalCount());
    }
}