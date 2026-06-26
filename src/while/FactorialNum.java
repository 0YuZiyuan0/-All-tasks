package LoopTasks.While;

import java.util.Scanner;

public class FactorialNum {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int multiply = 1;
        while (i<=n){
            multiply =multiply *i;
            i++;
        }
        System.out.println(multiply);
        cmd.close();
    }
}
