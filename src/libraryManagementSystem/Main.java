package libraryManagementSystem;

import java.sql.Connection;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        DBConnector connector = new DBConnector();
        Connection connection = connector.getConnection();

        if(connection != null){
            System.out.println("Connection Successful");
        }
        Author author=new Author(connection);
        Book book = new Book(connection);

        Scanner scanner = new Scanner(System.in);

        int choice;
      do {
          System.out.println("\n Menu : Labrary Management System");
          System.out.println("1. Add Author");
          System.out.println("2. Update Author");
          System.out.println("3. Delete Author");
          System.out.println("4. List Of All Authors");
          System.out.println("5. Add Book");
          System.out.println("6. Update Book");
          System.out.println("7. Delete Book");
          System.out.println("8. List Of All Books");
          System.out.println("9. Exit");

          System.out.println("Enter Your Choice :");


          choice=scanner.nextInt();
          scanner.nextLine();
          switch (choice){
              case 1:
                  System.out.println("Enter Author Name");
                  String authorName=scanner.nextLine();
                  author.addAuthor(authorName);
                  System.out.println("Author Added Successfully....");
                  break;

              case 2:
                  System.out.println("Enter Author Name");
                  String newAuthorName=scanner.nextLine();
                  System.out.println("Enter Author ID");
                  int  authorID= scanner.nextInt();
                  author.updateAuthor(newAuthorName,authorID);
                  System.out.println("Author Updated Successfully");
                  break;

              case 3:
                  System.out.println("Enter Author ID");
                  int authorToDeleteID=scanner.nextInt();
                  author.deleteAuthor(authorToDeleteID);
                  System.out.println("Author Deleted Successfully");
                  break;

              case 4:
                  System.out.println("List of All Authors :");
                  author.displayAllAuthors();
                  break;

              case 5:
                  System.out.println("Enter Book Title");
                  String bookTitle=scanner.nextLine();
                  System.out.println("Enter Author ID");
                  int authorIdForBook= scanner.nextInt();
                  book.addBook(bookTitle,authorIdForBook);
                  System.out.println("Book Added Successfully");
                  break;

              case 6:
                  System.out.println("Enter Book Title");
                  String newBookTitle=scanner.nextLine();
                  System.out.println("Enter Author ID");
                  int newAuthorIdForBook= scanner.nextInt();
                  System.out.println("Enter Book ID");
                  int bookID= scanner.nextInt();
                  book.updateBook(newBookTitle,newAuthorIdForBook,bookID);
                  System.out.println("Book Added Successfully");
                  break;

              case 7:
                  System.out.println("Enter Book ID To Delete");
                  int bookToDeleteID=scanner.nextInt();
                  book.deleteBook(bookToDeleteID);
                  System.out.println("Book Deleted Successfully");
                  break;

              case 8:
                  System.out.println("List of All Books :");
                  book.displayAllBooks();
                  break;

              case 9:
                  System.out.println("Exiting .... \n Thank You For Visiting!!");
                  break;


              default:
                  System.out.println("Invalid Choice.plese try again");
                  break;

          }

      }while (choice !=9);
      connector.closeConnection();
    }
}