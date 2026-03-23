import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {
    // Список хранит базовый тип, но внутри объекты разных классов
    private List<Publication> items;

    public LibraryManager() {
        this.items = new ArrayList<>();
    }

    public void addPublication(Publication pub) {
        // Имитация сканирования при добавлении
        pub.setLastScanDate("2025-01-01");
        items.add(pub);
        System.out.println("Добавлено: " + pub.getClass().getSimpleName());
    }

    public void showAll() {
        if (items.isEmpty()) {
            System.out.println("Пусто.");
            return;
        }
        for (Publication p : items) {
            // Полиморфный вызов toString() и getLoanPeriod()
            System.out.println(p);
        }
    }

    public void saveText(String filename) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            for (Publication p : items) {
                out.println(p.toString());
            }
            System.out.println("✓ Сохранено в " + filename);
        } catch (IOException e) {
            System.err.println("✗ Ошибка TXT: " + e.getMessage());
        }
    }

    public void saveBinary(String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(items);
            System.out.println("✓ Сохранено в " + filename);
        } catch (IOException e) {
            System.err.println("✗ Ошибка BIN: " + e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    public void loadBinary(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            items = (List<Publication>) ois.readObject();
            System.out.println("✓ Загружено из " + filename);

            // Демонстрация transient
            System.out.println("\n--- Проверка transient поля ---");
            for (Publication p : items) {
                if (p.getLastScanDate() == null) {
                    System.out.println("⚠ Объект '" + p.getLastScanDate() + "': lastScanDate = null (сброшено!)");
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("✗ Ошибка загрузки: " + e.getMessage());
        }
    }
}