package LoopTasks.While;

import java.util.Scanner;

public class LowerNum {
    public static void main(String[] args) {
        System.out.println("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = n;
        while (i>=1){
            System.out.println(i);
            i--;
        }
        cmd.close();
    }
}
