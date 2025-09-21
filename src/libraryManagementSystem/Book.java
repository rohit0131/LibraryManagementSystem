package libraryManagementSystem;

import java.sql.*;

public class Book {

    private Connection connection;
    public Book(Connection connection){
        this.connection=connection;
    }

    public void addBook(String title,int author_id){
        try {
            String addB = "insert into books (title,author_id) values( ?, ?)";
            PreparedStatement ps = connection.prepareStatement(addB);
            ps.setString(1, title);
            ps.setInt(2, author_id);
            int x = ps.executeUpdate();
            System.out.println((x > 0) ? "Book Added Succesfully" : "Error Book not Added");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
    public void updateBook(String title,int author_id ,int id) {
        try{
            String updateB=" update books  set title= ?,author_id =? where id=?";
            PreparedStatement ps=connection.prepareStatement(updateB);
            ps.setString(1,title);
            ps.setInt(2,author_id);
            ps.setInt(3,id);
            int x=ps.executeUpdate();
            System.out.println((x>0)?"Book Updated Succesfully":"Error Book Not Updated");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteBook(int id){
        try{
            String deleteB="delete from books where id=?";
            PreparedStatement ps=connection.prepareStatement(deleteB);
            ps.setInt(1,id);
            int x=ps.executeUpdate();
            System.out.println((x>0)? "Book Delete Succesfully ":"Error Book not Deleted");

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void displayAllBooks(){
        try{
            String query="select * from books";
            PreparedStatement ps=connection.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt(1);
                String name =rs.getString(2);
                int author_id=rs.getInt(3);
                System.out.print((id>0)?"Book_ID :"+id+"  Book Title :"+name+"  Author ID :"+author_id:"Data not found");
                System.out.println();
            }
           rs.close();

        }catch (SQLException e){
            e.printStackTrace();
        }

    }

}

