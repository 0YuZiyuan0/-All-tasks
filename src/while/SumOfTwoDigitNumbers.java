package LoopTasks.While;

import java.util.Scanner;

public class SumOfTwoDigitNumbers {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int temp = n;
        int sum = 0;
        while (n >= 10) {
            temp = n;
            sum = 0;

            while (temp > 0) {
                sum = sum + temp % 10;
                temp = temp / 10;
            }

            n = sum;         // кладем результат обратно в n
        }

        System.out.println(n);
}}
