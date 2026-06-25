package LoopTasks.While;

import java.util.Scanner;

public class SquaresOfNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        while (i <= n) {
            System.out.print(i);
            i++;
        }


    }
}

