package LoopTasks.While;

import java.util.Scanner;

public class SumOfMultiplesOfThree {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        System.out.print("Числа кратные 5: ");
        int sum = 0;
        while (i <= n) {
            if (i % 5 == 0) {
                System.out.print(i + " + ");
                sum += i;
            }
            i++;
        }
        System.out.print(" = " + sum);

    }
}