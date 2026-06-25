package LoopTasks.While;

import java.util.Scanner;

public class SumOfEveryoneNumber {
    public static void main(String[] args) {

        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }
        System.out.println(sum);
    }
}
