package LoopTasks.While;

import java.util.Scanner;

public class ReversNumber {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int temp = n;
        while (temp > 0){
            int digits = temp % 10;
            System.out.print(digits);
            temp = temp / 10;
        }
    }
}
