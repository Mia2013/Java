import java.util.*;

public class BookStore {
    private List<Book> bookList;
    private Map<String, List<Book>> catalogue;
    public static void main(String[] args) {
        new BookStore().start();
    }

    public BookStore(){
        bookList = new ArrayList<>();
        catalogue = new HashMap<>();
    }

    public  void start(){
        
        System.out.println("Libri");
        // Book aBook = new Book("Harry Potter", "J.K.Rowling", "Fiction", 5000);
        // System.out.println("Title: " + aBook.getTitle());
        // bookList.add(aBook);
        bookList.add(new Book("Harry Potter", "J.K.Rowling", "Fiction", 5000) );
        bookList.add(new Book("Lord of the rings", "Tolkien", "Fiction", 3000) );
        bookList.add(new Book("Word war II", "X.Y.Someone", "History", 5000) );
        System.out.println(bookList.size());

        for(int i = 0; i < bookList.size(); i++){
            Book temp = bookList.get(i);
            System.out.println(temp.getAuthor() + ": " + temp.getTitle() + ", " + temp.getPrice() + " Ft");
        }

        Book bookToBuy = bookList.get(1);

        int index = bookList.indexOf(bookToBuy);
        if(index >= 0){
            System.out.println("book: " + bookList.get(index).getTitle() + " is sold.");
            bookList.remove(index);
        }

      
        for(int i = 0; i < bookList.size(); i++){
            Book temp = bookList.get(i);
            String category = temp.getCategory();
            if(!catalogue.containsKey(category)){
                catalogue.put(category, new ArrayList<Book>());
            }
            catalogue.get(category).add(temp);
        }
        System.out.println(catalogue);

        Collections.sort(bookList);
        System.out.println(bookList);
    }
}