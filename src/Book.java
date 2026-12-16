public class Book extends LibraryItem {
    private String author;
    private int pages;

    // Основной конструктор
    public Book(int id, String title, String author, int pages) {
        super(id, title);
        this.author = author;
        setPages(pages);
    }

    // Перегруженный конструктор (Полиморфизм)
    public Book(int id, String title, String author) {
        this(id, title, author, 100);
    }

    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            System.out.println("Ошибка: количество страниц должно быть > 0.");
        }
    }

    @Override
    public String getItemDetails() {
        return "[Книга] ID: " + getId() + " | Название: " + getTitle() +
                " | Автор: " + author + " | Стр.: " + pages +
                " | Статус: " + (isAvailable() ? "Доступна" : "Выдана");
    }
}

