package LoopTasks.For;

import java.util.Scanner;

public class AllEvenNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for(int i = 1;i<=n;i++){
            if(i%2==0){
                System.out.print(i + " ");
            }
        }
    }
}
