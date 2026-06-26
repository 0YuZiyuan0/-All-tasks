package LoopTasks.While;

import java.util.Scanner;

public class PalindromNumber {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int original = n;
        int temp = n;
        int reversed = 0;
        while (temp > 0) {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp = temp / 10;
        }

        if (original == reversed) {
            System.out.println(original + " - это палиндром!");
        } else {
            System.out.println(original + " - это не палиндром!");
        }

        cmd.close();
    }
}