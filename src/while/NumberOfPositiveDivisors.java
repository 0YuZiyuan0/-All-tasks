package LoopTasks.While;

import java.util.Scanner;

public class NumberOfPositiveDivisors {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int count = 0;
        while (i<=n){
            if(n% i == 0){
                count++;
            }
            i++;
        }
        if(count == 2){
            System.out.println("Число простое!");
        }
       else System.out.println("Число не простое!");
    }
}
