package Task1;

class Book {
    public String format;
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getFormat() {
        return "Generic book format";
    }
}
