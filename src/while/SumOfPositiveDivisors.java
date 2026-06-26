package LoopTasks.While;

import java.util.Scanner;

public class SumOfPositiveDivisors {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int sum= 0;
        while (i<=n){
            if(n% i == 0){
                sum = sum + i;
            }
            i++;
        }
        System.out.println(sum);
    }
}
