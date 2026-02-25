package Task1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Book> list = new ArrayList<>();
        list.add(new Book("Java basics", "Ali"));
        list.add(new Book("Clean code", "Robert Martin"));
        list.add(new EBook("Clean code", "Robert Martin", "PDF"));
        for(Book b : list){
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
            System.out.println("Format: " + b.format);
        }
    }
}
