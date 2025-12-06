
class Book implements Comparable <Book>{
    private String title;
    private String author;
    private int price;
    private String category;

public Book (String title, String author, String category, int price){
    this.title = title;
    this.author = author;
    this.category = category;
    this.price = price;
}

public String getTitle () {return title;}
public String getAuthor () {return author;}
public int getPrice () {return price;}
public String getCategory () {return category;}
public String toString(){ return title;}
public int compareTo(Book  o){return title.compareTo(o.getTitle());}
//ha -1, akkor z-a rendez
// public int compareTo(Book  o){return -title.compareTo(o.getTitle());}
}