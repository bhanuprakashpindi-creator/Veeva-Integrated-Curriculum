package Part_1.Digital_Library_Catalog;

public class Book implements Searchable{


    private String isbn ;
    private  String title;
    private String author ;
    private int borrowCount;

    public Book(String isbn, String title, String author, int borrowCount) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.borrowCount = borrowCount;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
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

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        this.borrowCount = borrowCount;
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        if (author.toLowerCase().contains(keyword.toLowerCase()) || title.toLowerCase().contains(keyword.toLowerCase()))
            return true;
        return false;
    }

}
