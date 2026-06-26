package LoopTasks.While;

import java.util.Scanner;

public class PositiveDivisorsSpaces {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        System.out.print("Делитель числа " + n + ": ");

        while (i<=n){
            if(n% i == 0){
                System.out.print(i + " ");
            }
            i++;
        }

    }
}

