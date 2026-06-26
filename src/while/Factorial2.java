package LoopTasks.While;

import java.util.Scanner;

public class Factorial2 {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int multiply = 1;
        while (i<=n){
            multiply*=i;
            i++;
        }
        System.out.println("Произведение чисел от 1 до " + n + ": " + multiply);
        cmd.close();
    }
}
