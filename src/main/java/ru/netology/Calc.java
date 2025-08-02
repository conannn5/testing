package ru.netology;


public class Calc {

    public static int act(int a, int b, int act) {
        switch (act) {
            case 1:
                return addition(a, b);
            case 2:
                return subtraction(a, b);
            case 3:
                return multiplication(a, b);
            case 4:
                return division(a, b);

            default:
                System.out.println("нет такой опирации");
                break;
        }
        return Integer.MIN_VALUE;
    }

    private static int addition(int a, int b) {
        return a + b;
    }

    private static int subtraction(int a, int b) {
        return a - b;
    }

    private static int multiplication(int a, int b) {
        return a * b;
    }

    private static int division(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль недопустимо"); // Бросаем исключение
        }
        return a / b;
    }
}
