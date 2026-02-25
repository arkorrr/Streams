package Tasks.Task2;

import java.io.*;
import java.util.*;

public class Task2
{
    public static void main(String[] args) throws Exception
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String path = scanner.nextLine();

        File file = new File(path);

        Thread writer = new Thread(() -> {
            try (PrintWriter pw = new PrintWriter(file)) {
                Random random = new Random();
                for (int i = 0; i < 10; i++)
                {
                    pw.println(random.nextInt(20));
                }
                System.out.println("Файл заполнен числами.");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });

        Thread primes = new Thread(() ->
        {
            try (Scanner sc = new Scanner(file);
                 PrintWriter pw = new PrintWriter("primes.txt"))
            {
                while (sc.hasNextInt())
                {
                    int num = sc.nextInt();
                    if (isPrime(num))
                    {
                        pw.println(num);
                    }
                }
                System.out.println("Простые числа записаны в primes.txt");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });

        Thread factorials = new Thread(() ->
        {
            try (Scanner sc = new Scanner(file);
                 PrintWriter pw = new PrintWriter("factorials.txt"))
            {
                while (sc.hasNextInt())
                {
                    int num = sc.nextInt();
                    pw.println(num + "! = " + factorial(num));
                }
                System.out.println("Факториалы записаны в factorials.txt");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });

        writer.start();
        writer.join();

        primes.start();
        factorials.start();

        primes.join();
        factorials.join();

        System.out.println("Операции завершены.");
    }

    private static boolean isPrime(int n)
    {
        if (n < 2)
            return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
        {
            if (n % i == 0) return false;
        }
        return true;
    }

    private static long factorial(int n)
    {
        long res = 1;
        for (int i = 2; i <= n; i++)
            res *= i;
        return res;
    }
}
