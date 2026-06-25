package LoopTasks.For;

public class Rectangle {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {      // внешний цикл строки
            for (int j = 1; j <= 5; j++) {  // внутренний цикл столбцы
                System.out.print("*");
            }
            System.out.println();           // переход на новую строку
        }
    }
}
