package Task1;

public class PrintedBook extends Book {
    String coverType;
    public PrintedBook(String title, String author, String coverType){
        super(title, author);
        this.coverType = coverType;
    }
    @Override
    public String getFormat(){
        return "Paper format";
    }
}
