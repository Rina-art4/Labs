public class Parrot extends Animal {
    private double wingSpan;

    public Parrot(String name, int age, String foodType, double wingSpan) {
        super(name, age, foodType);
        this.wingSpan = wingSpan;
    }

    @Override
    public void makeSound() {
        System.out.println("Результат: Кричит 'Попка дурак!'");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Вид: Попугай (Размах крыльев: " + wingSpan + " см)");
    }
}