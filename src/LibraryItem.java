public abstract class LibraryItem implements Borrowable {
    private int id;
    private String title;
    private boolean isAvailable;

    public LibraryItem(int id, String title) {
        setId(id);
        setTitle(title);
        this.isAvailable = true;
    }

    public int getId() { return id; }
    public void setId(int id) {
        if (id > 0) {
            this.id = id;
        } else {
            System.out.println("Ошибка: ID должен быть положительным числом.");
        }
    }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        } else {
            this.title = "Без названия";
        }
    }

    public boolean isAvailable() { return isAvailable; }
    protected void setAvailable(boolean available) { this.isAvailable = available; }

    // Абстрактный метод — наследники переопределят его по-своему
    public abstract String getItemDetails();

    @Override
    public boolean borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    @Override
    public void returnItem() {
        isAvailable = true;
    }
}

