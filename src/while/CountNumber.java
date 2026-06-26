package LoopTasks.While;

import java.util.Scanner;

public class CountNumber {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int temp = n;
        int count = 0;
        while (temp>0){
            count++;
            temp= temp /10;
        }
        System.out.println(count);
        cmd.close();
    }
}
