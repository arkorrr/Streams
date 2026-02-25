package Tasks.Task4;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Task4
{
    public static void main(String[] args) throws Exception
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите путь к директории: ");
        String dir = scanner.nextLine();
        System.out.print("Введите слово для поиска: ");
        String word = scanner.nextLine();

        File mergedFile = new File("merged.txt");

        Thread searchThread = new Thread(() ->
        {
            try (PrintWriter pw = new PrintWriter(mergedFile))
            {
                Files.walk(Paths.get(dir)).filter(Files::isRegularFile).forEach(path ->
                {
                    try
                    {
                        List<String> lines = Files.readAllLines(path);
                        for (String line : lines)
                        {
                            if (line.contains(word))
                            {
                                pw.println(line);
                            }
                        }
                    }
                    catch (IOException e)
                    {
                        e.printStackTrace();
                    }
                });
                System.out.println("Файлы объединены в merged.txt");
            }
            catch (IOException e)
            {
                e.printStackTrace();
            }
        });

        Thread filterThread = new Thread(() ->
        {
            try
            {
                searchThread.join();
                List<String> forbidden = Files.readAllLines(Paths.get("forbidden.txt"));
                List<String> lines = Files.readAllLines(mergedFile.toPath());
                try (PrintWriter pw = new PrintWriter("filtered.txt"))
                {
                    for (String line : lines)
                    {
                        for (String bad : forbidden)
                        {
                            line = line.replace(bad, "");
                        }
                        pw.println(line);
                    }
                }
                System.out.println("Фильтрация завершена. Результат в filtered.txt");
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        });

        searchThread.start();
        filterThread.start();

        searchThread.join();
        filterThread.join();

        System.out.println("Все операции завершены.");
    }
}
