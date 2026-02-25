package Tasks.Task3;

import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Task3
{
    public static void main(String[] args) throws IOException
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к исходной директории: ");
        String source = scanner.nextLine();
        System.out.print("Введите путь к новой директории: ");
        String target = scanner.nextLine();

        Thread copyThread = new Thread(() ->
        {
            try
            {
                Files.walk(Paths.get(source)).forEach(path ->
                {
                    try
                    {
                        Path dest = Paths.get(target, path.toString().substring(source.length()));
                        if (Files.isDirectory(path))
                        {
                            Files.createDirectories(dest);
                        }
                        else
                        {
                            Files.copy(path, dest, StandardCopyOption.REPLACE_EXISTING);
                        }
                    } catch (IOException e)
                    {
                        e.printStackTrace();
                    }
                });
                System.out.println("Копирование завершено.");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });

        copyThread.start();
        try
        {
            copyThread.join();
        }
        catch (InterruptedException e)
        {
            e.printStackTrace();
        }
    }
}
