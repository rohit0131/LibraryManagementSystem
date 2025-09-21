package libraryManagementSystem;

import javax.naming.ldap.PagedResultsControl;
import java.sql.*;
public class Author {

    private Connection connection;
    public Author(Connection connection){
        this.connection=connection;
    }

    public void addAuthor(String name){
        try{
            String addA="insert into authors (name)values(?)";
            PreparedStatement ps=connection.prepareStatement(addA);

            ps.setString(1,name);
            int x=ps.executeUpdate();
            System.out.println((x>0)?"Author Added Succesfully":"Error Author not Added");
       }catch(SQLException e){
        e.printStackTrace();
        }
    }
         public void updateAuthor(String name,int id){
            try{
                String updateA=" update authors set name= ? where id =?";
                PreparedStatement ps=connection.prepareStatement(updateA);
                ps.setString(1,name);
                ps.setInt(2,id);

                int x=ps.executeUpdate();
                System.out.println((x>0)?"Author update Succesfully":"Error Author not Added");
            }catch(SQLException e){
                e.printStackTrace();
            }
        }

        public void deleteAuthor(int id){
        try{
            String deleteA="delete from authors where id=?";
            PreparedStatement ps=connection.prepareStatement(deleteA);
            ps.setInt(1,id);
            int x=ps.executeUpdate();
            System.out.println((x>0)? "Author Delete Succesfully ":"Error Author not Deleted");

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void displayAllAuthors(){
        try{
            String query="select * from authors";
            PreparedStatement ps=connection.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                int id=rs.getInt(1);
                String name =rs.getString(2);
                System.out.print((id>0)?"Author Name : "+name+" Author ID :"+id : "Author Data not found");
                System.out.println();
            }
            rs.close();


        }catch (SQLException e){
            e.printStackTrace();
        }

    }

}

