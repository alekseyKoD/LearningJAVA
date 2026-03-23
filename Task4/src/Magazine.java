
public class Magazine extends Publication {
    private int issueNumber;

    public Magazine(int id, String title, int year, int issueNumber) {
        super(id, title, year);
        this.issueNumber = issueNumber;
    }

    @Override
    public int getLoanPeriod() {
        return 3; // Журналы только на 3 дня
    }

    @Override
    public String toString() {
        return super.toString() + " | Выпуск: #" + issueNumber;
    }
}