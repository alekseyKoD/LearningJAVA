import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        String textFileName="library.txt";
        String binaryFileName="library.dat";

        System.out.println("📚 СИСТЕМА УЧЁТА БИБЛИОТЕКИ");

        while (running) {
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Добавить журнал");
            System.out.println("3. Показать каталог");
            System.out.println("4. Сохранить в TXT");
            System.out.println("5. Сохранить в BIN");
            System.out.println("6. Загрузить из BIN");
            System.out.println("7. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Очистка буфера

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id1 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Название: ");
                    String title1 = scanner.nextLine();
                    System.out.print("Год: ");
                    int year1 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Автор: ");
                    String author = scanner.nextLine();
                    manager.addPublication(new Book(id1, title1, year1, author));
                    break;

                case 2:
                    System.out.print("ID: ");
                    int id2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Название: ");
                    String title2 = scanner.nextLine();
                    System.out.print("Год: ");
                    int year2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Номер выпуска: ");
                    int issue = scanner.nextInt();
                    scanner.nextLine();
                    manager.addPublication(new Magazine(id2, title2, year2, issue));
                    break;

                case 3:
                    manager.showAll();
                    break;
                case 4:
                    manager.saveText(textFileName);
                    break;
                case 5:
                    manager.saveBinary(binaryFileName);
                    break;
                case 6:
                    manager.loadBinary(binaryFileName);
                    break;
                case 7:
                    running = false;
                    System.out.println("👋 Работа завершена.");
                    break;
                default:
                    System.out.println("⚠ Неверный выбор.");
            }
        }
        scanner.close();
    }
}