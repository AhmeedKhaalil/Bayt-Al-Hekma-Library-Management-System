package Library;
public class Book extends LibraryItem {
    private String author;
    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
    }
    @Override
    public String getType() {
        return "Book";
    }
    @Override
    public double getDailyFee() {
        return 0.50;
    }
    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
    public String getAuthor() {
        return author;
    }
}