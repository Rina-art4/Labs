public abstract class Animal {
    private String name;
    private int age;
    private String foodType;
    
    private static int animalCount = 0;

    
    public Animal(String name, int age, String foodType) {
        this.name = name;
        this.age = age;
        this.foodType = foodType;
        animalCount++; 
    }

    // Конструктор по умолчанию
    public Animal() {
        this("Неизвестно", 0, "Неизвестно");
    }

    // Геттеры и сеттеры (Инкапсуляция)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }

    public static int getAnimalCount() { return animalCount; }

    // Абстрактный метод (Полиморфизм)
    public abstract void makeSound();
    public void displayInfo() {
        System.out.print("Имя: " + name + " | Возраст: " + age + " | Еда: " + foodType + " | ");
    }
}