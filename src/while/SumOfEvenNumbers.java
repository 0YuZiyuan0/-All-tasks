package LoopTasks.While;

import java.util.Scanner;

public class SumOfEvenNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int sum = 0;
        while (i <= n) {
            if (i % 2 == 0) {
                sum += i;
            }
            i++;
        }
        System.out.println("Сумма четных чисел от 1 до " + n + ": " + sum);

    }
}

