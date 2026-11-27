package Part_1.Digital_Library_Catalog;

import Part_1.Digital_Library_Catalog.Exceptions.DuplicateIsbnException;
import Part_1.Digital_Library_Catalog.Exceptions.IsbnException;
import Part_1.Digital_Library_Catalog.Exceptions.NoBookFoundException;

import java.util.*;

public class LibraryCatalog {
    static Set<Book> booksSet=new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do
        {
            System.out.println("1.Add Book\n2.Search A Book\n3.Get Most Borrowed Book\n4.EXIT");
            System.out.println("Enter The Option: ");
            choice=sc.nextInt();
            sc.nextLine();
            switch (choice)
            {
                case 1:
                    addBook();
                    break;
                case 2:
                    System.out.println("Enter The KeyWord To Search:");
                    String keyWord=sc.nextLine();
                    List<Book> books = searchBooks(keyWord);
                    if (books.isEmpty()) throw new NoBookFoundException("No Book Found With KeyWord: "+keyWord);
                    else display(books);
                    break;
                case 3:
                    getMostBorrowedBook().ifPresentOrElse(book -> System.out.println("Most Borrowed: "+book.getTitle()),()-> System.out.println("No Book Found"));
                case 4:
                    sc.close();
                    System.out.println("Logging Out, Thank You!!");
                    break;
                default:
                    System.out.println("Enter Valid Option!");
                    break;
            }
        }
        while (choice!=4);
    }
    public static  void addBook()
    {
        System.out.println("Enter The Book's isbn: ");
        String isbn=sc.nextLine();
        if (isbn.isEmpty())
        {
            throw new IsbnException("ISBN Should Not Be Empty!");
        }
        System.out.println("Enter The Title Of The Book: ");
        String title=sc.nextLine();
        System.out.println("Enter The Author Name: ");
        String author=sc.nextLine();
        System.out.println("Enter The BorrowCount: ");
        int borrowCount=sc.nextInt();
        sc.nextLine();

        Optional<Book> book = booksSet.stream().filter(book1 -> book1.getIsbn().equals(isbn)).findFirst();
        if (book.isPresent())
        {
            throw new DuplicateIsbnException("Duplicate Isbn !!!");
        }
        Book newBook=new Book(isbn,title,author,borrowCount);
        booksSet.add(newBook);
        System.out.println("Book Added SuccessFully!!!");
    }

    public static List<Book> searchBooks(String keyword)
    {
        return booksSet.stream()
                .filter(book -> book.matchesKeyword(keyword))
                .sorted(Comparator.comparingInt(Book::getBorrowCount).reversed()).toList();
    }
    public static Optional<Book> getMostBorrowedBook()
    {
       return booksSet.stream()
               .sorted(Comparator.comparingInt(Book::getBorrowCount)
                       .reversed()).findFirst();
    }
    public static void display(List<Book> books) {
       List updatedBooks =  books.stream().map(book -> book.getTitle()+ '('+book.getBorrowCount()+')').toList();
        System.out.println("Search Results: "+updatedBooks);
    }
}
