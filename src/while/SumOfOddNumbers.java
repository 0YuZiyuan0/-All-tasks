package LoopTasks.While;

import java.util.Scanner;

public class SumOfOddNumbers {
    public static void main(String[] args) {
        System.out.print("Введите число: ");
        Scanner cmd = new Scanner(System.in);
        int n = cmd.nextInt();
        int i = 1;
        int sum = 0;
        System.out.print("Нечетные числа: " );
        while(i<=n){
            if(i % 2 != 0){
                sum+=i;
                System.out.print(i + " + " );
            }
            i++;
        }
        System.out.println( " = "+ sum);
        System.out.println("Сумма нечетных чисел: " + sum);

    }
}
