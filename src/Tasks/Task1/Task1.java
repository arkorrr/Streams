package Tasks.Task1;

import java.util.Random;

public class Task1
{
    private static final int SIZE = 10;
    private static int[] array;
    private static int sum;
    private static double average;
    public static void main(String[] args) throws InterruptedException {

        Thread firstThread = new Thread(() ->
        {
            array = new int[SIZE];
            Random random = new Random();

            for (int i = 0; i < SIZE; i++)
            {
                array[i] = random.nextInt(100);
            }
            System.out.println("Массив заполнен");
        });

        Thread secondThread = new Thread(() ->
        {
            int s = 0;
            for (int num : array)
            {
                s += num;
            }
            sum = s;
            System.out.println("Сумма массива подсчитана.");
        });

        Thread thirdThread = new Thread(() ->
        {
            double a = 0;
            for (int num : array)
            {
                a += num;
            }
            average = a / SIZE;
            System.out.println("Среднее подсчитано.");
        });

        firstThread.start();
        firstThread.join();

        secondThread.start();
        secondThread.join();

        thirdThread.start();
        thirdThread.join();

        System.out.println("Массив: ");
        for (int num : array)
        {
            System.out.print(num + " ");
        }
        System.out.println("\nСумма: " + sum);
        System.out.println("Среднее: " + average);


    }
}
