package LoopTasks.For;

public class Triangle {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {      // внешний цикл строки
            for (int j = 1; j <= 3 - i; j++) {  // внутренний цикл столбцы
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();           // переход на новую строку
        }
        for (int i = 1; i <= 2; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * (2 - i) + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

