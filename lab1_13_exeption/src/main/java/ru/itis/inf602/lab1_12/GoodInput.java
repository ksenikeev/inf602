package ru.itis.inf602.lab1_12;

import java.util.InputMismatchException;
import java.util.Scanner;

public class GoodInput {
    static void main(String[] args) {
        System.out.println("Вычисление целочисленного деления");
        boolean goodInput = false;
        while(!goodInput) {
            System.out.println("Введите два числа:");
            try {
                Scanner scanner = new Scanner(System.in);
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                System.out.println("частное a/b = " + (a / b)); // если здесь произойдет ошибка (выброс исключения),
                // то произойдет переход к catch
                goodInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Вы ввели не целое число - повторите");
            } catch (ArithmeticException e) {
                System.out.println("Выражение невозможно вычислить " + e.getMessage());
            }
        }
    }
}
