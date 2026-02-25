package Task1;

public class EBook extends Book {
    String format;
    public EBook(String title, String author, String format) {
        super(title, author);
        this.format = format;
    }
    @Override
    public String getFormat(){
        return "Digital format";
    }
}
