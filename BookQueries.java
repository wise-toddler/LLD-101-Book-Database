import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

class BookPrice {
  private String name;
  private float price;

  BookPrice(String name, float price) {
    this.name = name;
    this.price = price;
  }

  public String getName() {
    return name;
  }

  public float getPrice() {
    return price;
  }

  @Override
  public String toString() {
    return "BookPrice{name='" + name + "', price=" + price + "}";
  }

}

public class BookQueries {
  private List<Book> books;

  BookQueries(List<Book> books) {
    this.books = books;
  }

  public int numberOfBooksByAuthor(String author) {
    HashSet<String> uniqueBooks = new HashSet<>();
    for (Book book : books) {
      if (book.getAuthor().equals(author)) {
        uniqueBooks.add(book.getName());
      }
    }
    return uniqueBooks.size();
  }

  public HashSet<String> countOfAuthors() {
    HashSet<String> authors = new HashSet<>();
    for (Book book : books) {
      authors.add(book.getAuthor());
    }
    return authors;
  }

  public HashSet<String> namesOfBooksByAuthor(String author) {
    HashSet<String> bookNames = new HashSet<>();
    for (Book book : books) {
      if (book.getAuthor().equals(author)) {
        bookNames.add(book.getName());
      }
    }
    return bookNames;
  }

  public HashSet<String> booksByRating(float rating) {
    HashSet<String> bookNames = new HashSet<>();
    for (Book book : books) {
      if (Float.compare(book.getUserRating(), rating) == 0) {
        bookNames.add(book.getName());
      }
    }
    return bookNames;
  }

  public HashSet<BookPrice> getBooksAndPricesByAuthor(String author) {
    HashSet<BookPrice> bookPrices = new HashSet<>();
    for (Book book : books) {
      if (book.getAuthor().equals(author)) {
        bookPrices.add(new BookPrice(book.getName(), book.getPrice()));
      }
    }
    return bookPrices;
  }

}
