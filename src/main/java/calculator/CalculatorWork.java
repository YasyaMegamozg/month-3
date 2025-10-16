package calculator;

public class CalculatorWork {
    public static double compute (double a, double b, String operation){
        if (operation.equals("+")) {
            return a + b;
        } else if (operation.equals("-")) {
            return a - b;
        } else if (operation.equals("*")) {
            return a * b;
        } else if (operation.equals("/")) {
            if (b == 0) throw new ArithmeticException("Деление на ноль!");
            return a / b;
        } else {
            throw new IllegalArgumentException("Неизвестная операция: " + operation);
        }
    }
}
