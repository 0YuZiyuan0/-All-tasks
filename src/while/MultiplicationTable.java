package LoopTasks.While;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int number = cmd.nextInt();
        int i = 1;
        while(i<=10){
            System.out.println(number + " * " + i + " = " + number*i);
            i++;
        }
        cmd.close();
    }
}
