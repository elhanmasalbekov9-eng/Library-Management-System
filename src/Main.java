import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryService library = new LibraryService(50);

        // Тестовые данные для быстрой проверки на защите
        library.addItem(new Book(1, "Преступление и наказание", "Ф. Достоевский", 672));
        library.addItem(new Magazine(2, "Forbes", 104));

        while (true) {
            System.out.println("\n=== МЕНЮ БИБЛИОТЕКИ ===");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Добавить журнал");
            System.out.println("3. Показать доступные экземпляры");
            System.out.println("4. Взять по ID");
            System.out.println("5. Вернуть по ID");
            System.out.println("6. Удалить по ID");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            if (choice == 0) {
                System.out.println("Выход из программы...");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Введите ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Название: ");
                    String title = scanner.nextLine();
                    System.out.print("Автор: ");
                    String author = scanner.nextLine();
                    System.out.print("Количество страниц: ");
                    int pages = scanner.nextInt();
                    library.addItem(new Book(bookId, title, author, pages));
                    break;
                case 2:
                    System.out.print("Введите ID: ");
                    int magId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Название журнала: ");
                    String magTitle = scanner.nextLine();
                    System.out.print("Номер выпуска: ");
                    int issue = scanner.nextInt();
                    library.addItem(new Magazine(magId, magTitle, issue));
                    break;
                case 3:
                    library.filterByStatus(true);
                    break;
                case 4:
                    System.out.print("Введите ID для выдачи: ");
                    library.borrowItem(scanner.nextInt());
                    break;
                case 5:
                    System.out.print("Введите ID для возврата: ");
                    library.returnItem(scanner.nextInt());
                    break;
                case 6:
                    System.out.print("Введите ID для удаления: ");
                    library.deleteById(scanner.nextInt());
                    break;
                default:
                    System.out.println("Неверный пункт меню, попробуйте снова.");
            }
        }
        scanner.close();
    }
}
