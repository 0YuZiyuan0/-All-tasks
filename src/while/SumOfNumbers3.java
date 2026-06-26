package LoopTasks.While;

import java.util.Scanner;

public class SumOfNumbers3 {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int number = cmd.nextInt();
        int i = 1;
        int sum = 0;
        while (i <= number) {
            if (i % 2 != 0) {
                sum = sum + i;
            }
            i++;
        }
        System.out.println(sum);
        cmd.close();
    }
}

