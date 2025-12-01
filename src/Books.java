public class Books {
    String name;
    int id;
    String author;
    boolean isIssued;

    Books (int id ,String name ,String author){
        this.id = id;
        this.author = author;
        this.name = name;
        this.isIssued = false;
    }
}
