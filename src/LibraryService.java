public class LibraryService {
    private LibraryItem[] items;
    private int count;

    public LibraryService(int capacity) {
        items = new LibraryItem[capacity];
        count = 0;
    }

    // 1. Добавление с проверкой переполнения массива
    public void addItem(LibraryItem item) {
        if (count >= items.length) {
            System.out.println("Ошибка: библиотека переполнена!");
            return;
        }
        items[count++] = item;
        System.out.println("Успешно добавлено в библиотеку.");
    }

    // 2. Поиск по ID (ручной цикл)
    public LibraryItem findById(int id) {
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    // 3. Фильтрация по статусу (доступна / выдана)
    public void filterByStatus(boolean onlyAvailable) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (items[i].isAvailable() == onlyAvailable) {
                System.out.println(items[i].getItemDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Ничего не найдено по этому фильтру.");
        }
    }

    // 4. Ручное удаление со сдвигом элементов влево
    public void deleteById(int id) {
        int index = -1;
        for (int i = 0; i < count; i++) {
            if (items[i].getId() == id) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Ошибка: объект с ID " + id + " не найден.");
            return;
        }
        for (int i = index; i < count - 1; i++) {
            items[i] = items[i + 1];
        }
        items[--count] = null;
        System.out.println("Запись удалена.");
    }

    // 5. Бизнес-логика: выдача и возврат
    public void borrowItem(int id) {
        LibraryItem item = findById(id);
        if (item == null) {
            System.out.println("Ошибка: книга/журнал с таким ID не найдены.");
        } else if (item.borrowItem()) {
            System.out.println("Вы успешно взяли: " + item.getTitle());
        } else {
            System.out.println("Отказ: экземпляр уже на руках у другого читателя.");
        }
    }

    public void returnItem(int id) {
        LibraryItem item = findById(id);
        if (item == null) {
            System.out.println("Ошибка: объект не найден.");
        } else if (item.isAvailable()) {
            System.out.println("Этот экземпляр и так находится в библиотеке.");
        } else {
            item.returnItem();
            System.out.println("Спасибо! Вы вернули: " + item.getTitle());
        }
    }
}
