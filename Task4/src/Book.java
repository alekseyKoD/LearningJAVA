public class Book extends Publication {
    private String author;

    public Book(int id, String title, int year, String author) {
        super(id, title, year);
        this.author = author;
    }

    @Override
    public int getLoanPeriod() {
        return 14; // Книги дают на 2 недели
    }

    @Override
    public String toString() {
        return super.toString() + " | Автор: " + author;
    }
}
