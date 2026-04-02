import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add\n2.Display\n3.Issue\n4.Return\n5.Search\n6.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Title: ");
                    String t = sc.nextLine();
                    System.out.print("Author: ");
                    String a = sc.nextLine();
                    lib.addBook(new Book(id, t, a));
                    break;

                case 2:
                    lib.displayBooks();
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    int mid = sc.nextInt();
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();
                    lib.issueBook(mid, bid);
                    break;

                case 4:
                    System.out.print("Member ID: ");
                    int rm = sc.nextInt();
                    System.out.print("Book ID: ");
                    int rb = sc.nextInt();
                    lib.returnBook(rm, rb);
                    break;

                case 5:
                    System.out.print("Enter title: ");
                    String search = sc.nextLine();
                    lib.searchBook(search);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}