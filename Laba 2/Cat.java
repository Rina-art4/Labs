public class Cat extends Animal {
    private String breed;

    public Cat(String name, int age, String foodType, String breed) {
        super(name, age, foodType); 
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println("Результат: Мяукает");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Вид: Кошка (Порода: " + breed + ")");
    }
}