package LoopTasks.While;

import java.util.Scanner;

public class NumOfPositiveDivisors2 {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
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
        System.out.println(sum);
    }
}
