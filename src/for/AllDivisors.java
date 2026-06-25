package LoopTasks.For;

import java.util.Scanner;

public class AllDivisors {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        System.out.print("Делители числа " + n +": ");

        for(int i = 1; i<=n;i++){
            if(n% i == 0){
                System.out.print( i + " ");
            }
        }
    }
}
