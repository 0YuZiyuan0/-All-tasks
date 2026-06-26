package LoopTasks.For;

import java.util.Scanner;

public class Triangle2 {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            System.out.print("Й");


            int oCount;
            if (i == 1) {
                oCount = 0;
            } else if (i == 2) {
                oCount = 1;
            } else if (i == 3) {
                oCount = 3;
            } else {
                oCount = i + (i - 3);
            }


            for (int j = 1; j <= oCount; j++) {
                System.out.print("О");
            }

            if (i > 1) {
                System.out.print("Й");
            }

            System.out.println();
        }
    }
}