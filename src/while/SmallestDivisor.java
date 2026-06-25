package LoopTasks.While;

import java.util.Scanner;

public class SmallestDivisor {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 2;
        System.out.print("Наименьший делитель (кроме 1): ");

        while (i<=n){
            if(n% i == 0){

                break;
            }
            i++;
        }

    }
}

