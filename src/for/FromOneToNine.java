package LoopTasks.For;

import java.util.Scanner;

public class FromOneToNine {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for(int i = 1;i<=n;i++){
            System.out.print(i + " ");
        }
    }
}
