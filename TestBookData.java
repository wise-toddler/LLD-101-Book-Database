import java.util.HashSet;
import java.util.List;

public class TestBookData {
  public static void main(String[] args) {
    BookData bd = new BookData("bestsellers with categories.csv");
    List<Book> books = bd.getBookData();

    BookQueries query = new BookQueries(books);
    
    // Test: Get books and prices by author "JJ Smith"
    // HashSet<BookPrice> results = query.getBooksAndPricesByAuthor("JJ Smith");
    
    // Test: Count number of books by author "JJ Smith"  
    // int results = query.numberOfBooksByAuthor("JJ Smith");
    
    // Test: Get all unique authors
    // HashSet<String> results = query.countOfAuthors();
    
    // Test: Get book names by author "JJ Smith"
    // HashSet<String> results = query.namesOfBooksByAuthor("JJ Smith");
    
    // Test: Get all books with 4.7 rating (currently active)
    HashSet<String> results = query.booksByRating(4.7f);
    for (String book : results) {
      System.out.println(book);
    }
    
    // Test: Print all books data
    // for (Book b : books) {
    //   System.out.println(b);
    // }

  }
}