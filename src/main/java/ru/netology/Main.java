package ru.netology;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Введите второе число: ");
        int b = sc.nextInt();
        System.out.println("Выберите действие:\n"+
                "1 - Сложение\n"+
                "2 - Вычитание\n"+
                "3 - Умножение\n"+
                "4 - Деление");
        int act = sc.nextInt();
        Calc.act(a, b, act);
    }
}
