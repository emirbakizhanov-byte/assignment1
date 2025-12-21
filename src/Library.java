import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<Book>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1 Add book");
            System.out.println("2 Show books");
            System.out.println("3 Exit");

            int c = sc.nextInt();
            sc.nextLine();

            if (c == 1) {
                System.out.print("Title: ");
                String t = sc.nextLine();
                books.add(new Book(t));
            }

            if (c == 2) {
                for (int i = 0; i < books.size(); i++) {
                    System.out.println(books.get(i).id + " " + books.get(i).title);
                }
            }

            if (c == 3) {
                break;
            }
        }
    }
}
