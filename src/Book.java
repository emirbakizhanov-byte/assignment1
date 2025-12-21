public class Book {

    int id;
    static int nextId = 1;
    String title;
    boolean available;

    Book(String t) {
        id = nextId;
        nextId++;
        title = t;
        available = true;
    }
}
