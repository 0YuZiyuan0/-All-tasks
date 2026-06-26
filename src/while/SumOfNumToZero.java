package LoopTasks.While;

import java.util.Scanner;

public class SumOfNumToZero {
    public static void main(String[] args) {
        System.out.print("Введите число : ");
        Scanner cmd = new Scanner(System.in);
        int number = cmd.nextInt();
        int sum = 0;
        while (number != 0){
            sum+=number;
            System.out.println("Введите еще число: ");
            number = cmd.nextInt();
        }
        System.out.println("Сумма всех чисел : " + sum);
        cmd.close();
    }
}
