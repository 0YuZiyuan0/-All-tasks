package LoopTasks.For;

public class SteppedLayout {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {      // внешний цикл строки
            for (int j = 1; j<=i; j++) {  // внутренний цикл столбцы
                System.out.print("*");
            }
            System.out.println();           // переход на новую строку
        }
    }
}
