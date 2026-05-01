package librarymanagement.library;

public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private String subGenre;
    private String publisher;
    private boolean loaned;
    private int loanedCount;

    public Book(int id, String title, String author, String genre, String subGenre, String publisher) {
        setId(id);
        setTitle(title);
        setAuthor(author);
        setGenre(genre);
        setSubGenre(subGenre);
        setPublisher(publisher);
        setLoaned(false);
        setLoanedCount(0);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getSubGenre() {
        return subGenre;
    }

    public void setSubGenre(String subGenre) {
        this.subGenre = subGenre;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public boolean isLoaned() {
        return loaned;
    }

    public void setLoaned(boolean loaned) {
        this.loaned = loaned;
    }

    public int getLoanedCount() {
        return loanedCount;
    }

    public void setLoanedCount(int loanedCount) {
        this.loanedCount = loanedCount;
    }
}
