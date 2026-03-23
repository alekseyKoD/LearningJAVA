import java.io.Serializable;

// Базовый класс реализует Serializable, чтобы наследники тоже сериализовались
public abstract class Publication implements Serializable {
    private static final long serialVersionUID = 1L;

    protected int id;
    protected String title;
    protected int year;

    // Это поле НЕ сохранится в бинарный файл
    private transient String lastScanDate;

    public Publication(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.lastScanDate = "NOT_SCANNED";
    }

    // Абстрактный метод - реализация зависит от подкласса
    public abstract int getLoanPeriod();

    public void setLastScanDate(String date) {
        this.lastScanDate = date;
    }

    public String getLastScanDate() {
        return lastScanDate;
    }

    @Override
    public String toString() {
        return String.format("[%s] ID: %d | '%s' (%d г.) | Срок возврата: %d дн. | Скан: %s",
                this.getClass().getSimpleName(), id, title, year, getLoanPeriod(), lastScanDate);
    }
}