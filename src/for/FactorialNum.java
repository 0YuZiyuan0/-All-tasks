package LoopTasks.For;

import java.util.Scanner;

public class FactorialNum {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int multiply = 1;
        for(int i = 1; i<=n;i++){
            multiply =multiply *i;
        }
        System.out.println("Произведение чисел от 1 до " + n + ": " + multiply);
    }
}
