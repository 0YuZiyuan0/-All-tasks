package LoopTasks.While;

import java.util.Scanner;

public class NumberOfEvenNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int count = 0;
        while (i <= n) {
            if (i % 2 == 0) {
                count++;
            }
            i++;
        }
        System.out.print("Количество четных чисел от 1 до " + n + ": " + count);

    }
}
