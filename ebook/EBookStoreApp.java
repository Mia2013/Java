
import java.util.*;
import java.io.*;

// FŐOSZTÁLY - Ennek a nevével mentsd el a fájlt: EBookStoreApp.java
public class EBookStoreApp {

    static Scanner scanner = new Scanner(System.in);
    static BookStore bookStore = new BookStore(); // Itt jön létre a tároló és a dummy adatok

    public static void main(String[] args) {

        // NINCS fájlbetöltés induláskor, csak a dummy adatok vannak a memóriában.
        boolean fut = true;
        while (fut) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Lista (Minden)");
            System.out.println("2 - Lista (Tipus szerint)");
            System.out.println("3 - Uj felvetele");
            System.out.println("4 - Kilepes es Mentes");
            System.out.print("Valasztas: ");

            String valasztas = scanner.nextLine();

            if (valasztas.equals("1")) {
                listAll();
            } else if (valasztas.equals("2")) {
                listByType();
            } else if (valasztas.equals("3")) {
                addNewItem();
            } else if (valasztas.equals("4")) {
                bookStore.saveToFile("adatok.txt"); // Csak kilépéskor mentünk
                fut = false;
            } else {
                System.out.println("Rossz gomb.");
            }
        }
    }

    static void listAll() {
        System.out.println("\n--- MINDEN ---");
        for (ClassicBook b : bookStore.getBooks()) {
            System.out.println(b);
        }
        for (VoiceBook v : bookStore.getVoiceBooks()) {
            System.out.println(v);
        }
        for (Newspaper n : bookStore.getNewsPapers()) {
            System.out.println(n);
        }
    }

    static void listByType() {
        System.out.print("Mit? (1-Konyv, 2-Hangos, 3-Ujsag): ");
        String tipus = scanner.nextLine();

        if (tipus.equals("1")) {
            for (ClassicBook b : bookStore.getBooks()) {
                System.out.println(b);
            }
        } else if (tipus.equals("2")) {
            for (VoiceBook v : bookStore.getVoiceBooks()) {
                System.out.println(v);
            }
        } else if (tipus.equals("3")) {
            for (Newspaper n : bookStore.getNewsPapers()) {
                System.out.println(n);
            }
        }
    }

    static void addNewItem() {
        System.out.print("Tipus? (1-Konyv, 2-Hangos, 3-Ujsag): ");
        String tipus = scanner.nextLine();
        System.out.print("Szerzo: ");
        String author = scanner.nextLine();
        System.out.print("Cim: ");
        String title = scanner.nextLine();

        if (tipus.equals("1")) {
            bookStore.addBook(new ClassicBook(author, title)); 
        }else if (tipus.equals("2")) {
            bookStore.addVoiceBook(new VoiceBook(author, title)); 
        }else if (tipus.equals("3")) {
            bookStore.addNewsPaper(new Newspaper(author, title));
        }

        System.out.println("Kesz.");
    }
}

// --- INNENTŐL JÖNNEK A SEGÉDOSZTÁLYOK (EGY FÁJLBAN MINDEN!) ---
class BookStore {
    private List<ClassicBook> books = new ArrayList<>();
    private List<VoiceBook> voiceBooks = new ArrayList<>();
    private List<Newspaper> newsPapers = new ArrayList<>();

    // KONSTRUKTOR - Itt hozzuk létre a DUMMY adatokat
    public BookStore() {
        books.add(new ClassicBook("J.K. Rowling", "Harry Potter"));
        voiceBooks.add(new VoiceBook("Stephen Fry", "Hangos Harry Potter"));
        newsPapers.add(new Newspaper("Szerkesztoseg", "Napi Hírek"));
    }

    public List<ClassicBook> getBooks() {
        return books;
    }

    public List<VoiceBook> getVoiceBooks() {
        return voiceBooks;
    }

    public List<Newspaper> getNewsPapers() {
        return newsPapers;
    }

    public void addBook(ClassicBook b) {
        books.add(b);
    }

    public void addVoiceBook(VoiceBook v) {
        voiceBooks.add(v);
    }

    public void addNewsPaper(Newspaper n) {
        newsPapers.add(n);
    }

    public void saveToFile(String filename) {
        try {
            FileWriter fw = new FileWriter(filename);
        
            for (int i = 0; i < books.size(); i++) {
                // Itt le kell kérni az elemet az index alapján
                ClassicBook b = books.get(i);
                fw.write("Classic:" + b.toString() + "\n");
            }
            for (VoiceBook v : voiceBooks) {
                fw.write("Voice:" + v.toString() + "\n");
            }
            for (Newspaper n : newsPapers) {
                fw.write("Newspaper:" + n.toString() + "\n");
            }
            fw.close();
            System.out.println("Mentve.");
        } catch (IOException e) {
            System.out.println("Hiba mentéskor.");
        }
    }
}

abstract class Book {

    protected String author;
    protected String title;

    public Book(String author, String title) {
        this.author = author;
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String toString() {
        return getType() + ": " + author + " - " + title;
    }

    public abstract String getType();
}

class ClassicBook extends Book {

    public ClassicBook(String author, String title) {
        super(author, title);
    }

    public String getType() {
        return "Konyv";
    }
}

class VoiceBook extends Book {

    public VoiceBook(String author, String title) {
        super(author, title);
    }

    public String getType() {
        return "Hangos";
    }
}

class Newspaper extends Book {

    public Newspaper(String author, String title) {
        super(author, title);
    }

    public String getType() {
        return "Ujsag";
    }
}
