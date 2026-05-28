public class Fish extends Animal {
    private String waterType;

    public Fish(String name, int age, String foodType, String waterType) {
        super(name, age, foodType);
        this.waterType = waterType;
    }

    @Override
    public void makeSound() {
        System.out.println("Результат: Молчит (пускает пузыри)");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Вид: Рыбка (Среда: " + waterType + ")");
    }
}