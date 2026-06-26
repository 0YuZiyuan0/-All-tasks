package LoopTasks.While;

import java.util.Random;
import java.util.Scanner;

public class SecretNum {
    public static void main(String[] args) {
        System.out.print("Угадайте число : ");
        Scanner cmd = new Scanner(System.in);
        int cmd2 = cmd.nextInt();
        Random rand = new Random();
        int secret = rand.nextInt(10) + 1;
        while (cmd2 != secret ){
            System.out.println("не угадал))");
            System.out.println("Попробуй еще: ");
            cmd2 = cmd.nextInt();
        }
        System.out.println("Поздравляю! Вы угадали!");

    }
}
