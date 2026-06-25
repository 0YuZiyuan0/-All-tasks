
package LoopTasks.For;

import java.util.Scanner;

public class FromNineToOne {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        for(int i = n;i>=1;i--){
            System.out.print(i + " ");
        }
    }
}