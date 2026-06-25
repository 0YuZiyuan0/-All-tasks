package LoopTasks.While;

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int sum= 0;
        while (i<=n-1){
            if(n% i == 0){
                sum += i;
            }
            i++;
        }
        if(sum == n){
            System.out.print(n + " - это совершенное число!");
        }
        else {
            System.out.print(n + " - это не совершенное число!");
        }
    }
}
