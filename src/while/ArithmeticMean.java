package LoopTasks.While;

import java.util.Scanner;

public class ArithmeticMean {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int sum = 0;
        while (i <= n) {
                sum += i;
            i++;

        }
        double j = (double) sum /n;
        System.out.println("Сумма чисел от 1 до " + n +": "+ sum);
        System.out.println("Количество чисел: " + n);
        System.out.println("Среднее арифметическое: " + j);

    }
}
