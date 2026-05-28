public class Calculator {

    public static double calculate(double a, double b, String op) 
            throws CustomUnsupportedOperationException {

        if (op.equals("+")) {
            return a + b;
        } else if (op.equals("-")) {
            return a - b;
        } else if (op.equals("*")) {
            return a * b;
        } else if (op.equals("/")) {
            if (b == 0) {
                throw new ArithmeticException("На ноль делить нельзя!");
            }
            return a / b;
        } else {
            throw new CustomUnsupportedOperationException("Операция '" + op + "' не поддерживается");
        }
    }
}