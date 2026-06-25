package LoopTasks.For;

import java.util.Scanner;

public class Rectangle2 {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for (int i = 1; i <= n; i++) {      // внешний цикл строки
            for (int j = 1; j <= n; j++) {  // внутренний цикл столбцы
                System.out.print("*");
            }
            System.out.println();           // переход на новую строку
        }
    }
}
