package LoopTasks.For;

import java.util.Scanner;

public class TheSumOfAllTheNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int sum = 0;
        for (int i = 1; i<=n;i++){
            sum +=i;
        }
        System.out.println("Сумма чисел от 1 до "+ n + ": " + sum);
    }
}
