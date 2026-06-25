package LoopTasks.For;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for( int i= 1;i<=10;i++){
            System.out.println(n + " * " + i + " = " + n*i);
        }
    }
}
