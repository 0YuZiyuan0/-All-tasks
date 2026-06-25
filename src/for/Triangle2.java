package LoopTasks.For;

import java.util.Scanner;

public class Triangle2 {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j<=n-i; j++) {
                System.out.print(" ");
            }
            System.out.print("Й");
            for (int j = 1; j <= i-1; j++) {
                System.out.print("О");
            }
            if (i > 1) {
                System.out.print("Й");
            }

            System.out.println();
        }
    }
}
