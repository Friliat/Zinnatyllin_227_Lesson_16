package Zadanie_1;


import java.util.Scanner;

public class CleanInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine();
        System.out.print("Введите текст:");
        System.out.println(fixString(str));
    }

    public static String fixString(String str) {
        if (str.isBlank()) {
            return "Вы ничего не ввели!";
        } else {
            return str.trim();
        }
    }
}

