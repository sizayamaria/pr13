import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class prr12 {

    static Scanner sc = new Scanner(System.in);
    static String file = "text.txt"; // файл для роботи

    public static void main(String[] args) {

        while (true) {
            showMenu();

            try {
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {
                    writeLines();
                }
                else if (choice == 2) {
                    readFile();
                }
                else if (choice == 3) {
                    readRange(); //
                }
                else if (choice == 4) {
                    System.out.println("Вихід");
                    break;
                }
                else {
                    throw new IllegalArgumentException("Немає такого пункту");
                }

            } catch (NumberFormatException e) {
                System.out.println("Потрібно ввести число");
            }
            catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void showMenu() {
        System.out.println("Меню");
        System.out.println("1 - Записати кілька рядків у файл");
        System.out.println("2 - Прочитати весь файл");
        System.out.println("3 - Прочитати діапазон рядків");
        System.out.println("4 - Вийти");
        System.out.print("Ваш вибір: ");
    }

    static void writeLines() {

        // try-with-resources автоматично закриває файл
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {

            System.out.print("Скільки рядків додати: ");
            int count = Integer.parseInt(sc.nextLine());

            for (int i = 1; i <= count; i++) {
                System.out.print("Введіть рядок " + i + ": ");
                String text = sc.nextLine();

                writer.write(text); // запис рядка у файл
                writer.newLine();   // перехід на новий рядок

                System.out.println("Записано рядок №" + i);
            }

        } catch (IOException e) {
            System.out.println("Помилка запису у файл");
        }
    }

    static void readFile() {

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            int lineNumber = 1; // лічильник рядків

            // читаємо файл построчно
            while ((line = reader.readLine()) != null) {
                System.out.println(lineNumber + ": " + line); // вивід з номером
                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання файлу");
        }
    }

    static void readRange() {

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            System.out.print("Початковий рядок: ");
            int start = Integer.parseInt(sc.nextLine());

            System.out.print("Кінцевий рядок: ");
            int end = Integer.parseInt(sc.nextLine());

            String line;
            int lineNumber = 1;

            // проходимо по всьому файлу і вивоимо тільки потрібні рядки
            while ((line = reader.readLine()) != null) {

                if (lineNumber >= start && lineNumber <= end) {
                    System.out.println(lineNumber + ": " + line);
                }

                lineNumber++;
            }

        } catch (IOException e) {
            System.out.println("Помилка читання файлу");
        }
    }
}