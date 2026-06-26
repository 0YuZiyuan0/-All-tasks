package LoopTasks.While;

import java.util.Scanner;

public class FromOneToN {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n= cmd.nextInt();
        int sum = 0;
        int i = 1;
        while (i <= n){
             sum = sum + i;
             i++;
        }
        System.out.println(sum);

        cmd.close();
    }
}
