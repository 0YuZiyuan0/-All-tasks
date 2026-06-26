package LoopTasks.While;

import java.util.Scanner;

public class PowerOfANumber {
    public static void main(String[] args) {
        System.out.println("Введите основание: ");
        Scanner cmd = new Scanner(System.in);
        int base = cmd.nextInt();
        System.out.println("Введите показатель: ");
        int exponent = cmd.nextInt();
        long result = 1L;
        int i = 1;

        while (i<=exponent){
            result = result* base;
            i++;
        }
        System.out.println(result);
    }
}
