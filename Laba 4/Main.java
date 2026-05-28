public class Main {
    public static void main(String[] args) {
        System.out.println("========== КАЛЬКУЛЯТОР ==========");
        
        test(10, 5, "+");
        test(10, 5, "-");
        test(10, 5, "*");
        test(10, 5, "/");
        test(10, 0, "/");
        test(10, 5, "^");
        test(10, 5, "%");
    }
    
    static void test(double a, double b, String op) {
        try {
            double res = Calculator.calculate(a, b, op);
            System.out.println(a + " " + op + " " + b + " = " + res);
        } catch (CustomUnsupportedOperationException e) {
            System.out.println(a + " " + op + " " + b + " = ОШИБКА: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println(a + " " + op + " " + b + " = ОШИБКА: " + e.getMessage());
        }
    }
}