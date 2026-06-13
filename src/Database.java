import java.sql.*;

public class Database {

    private Connection connection=null;

    static String url="jdbc:mysql://localhost:3306/class";
    static String username="root";
    static String password="password";

    public static void AddStudent(String name,int rollno,String gender,double marks) {

        String query="Insert into student ( student_name,student_rollno,gender,marks)values(?,?,?,?)";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            PreparedStatement ps= con.prepareStatement(query);
            ps.setString(1,name);
            ps.setInt(2,rollno);
            ps.setString(3,gender);
            ps.setDouble(4,marks);

            int affectroww=ps.executeUpdate();

            if(affectroww>0){
                System.out.println("Data Insert succesfully");
            }
            else{
                System.out.println("Data not Insert");
            }
            con.close();
        }

        catch(SQLException e){
            System.out.println("There is an Error"+e);
        }
        catch (Exception e){
            System.out.println(e);
        }

    }

    public static void DeleteStudent(int id) {
        String query="DELETE from student where student_id=? ";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);

            int affectedrow=ps.executeUpdate();

            if(affectedrow>0){
                System.out.println("Delete Succesfully");

            }
            else{
                System.out.println("Cannot delete");
            }
            con.close();
        }
        catch (SQLException e) {
            System.out.println("There is an error -->"+e);
        }
        catch (Exception e){
            System.out.println(e);
        }
    }

    public static void UpdateStudent(int id,double marks){
        String query="Update student Set marks=? where student_id=?";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps=con.prepareStatement(query);
            ps.setDouble(1,marks);
            ps.setInt(2,id);
            int affected_row=ps.executeUpdate();

            if(affected_row>0){
                System.out.println("Modify successfully");
            }
            else{
                System.out.println("Cannot Modify");
            }
            con.close();
        }
        catch(SQLException e){
            System.out.println("There is an error -->"+e);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void ShowStudent() {

        String query="Select * from student";
        try{
            Connection con=DriverManager.getConnection(url,username,password);
            PreparedStatement ps= con.prepareStatement(query);
            ResultSet resultSet= ps.executeQuery();
            while(resultSet.next()){
                int id=resultSet.getInt("student_id");
                String name=resultSet.getString("student_name");
               int roll= resultSet.getInt("student_rollno");
                String gender=resultSet.getString("gender");
                double marks=resultSet.getDouble("marks");

                System.out.println(id+" "+name+" "+roll+" "+gender+" "+marks);
            }
            con.close();
        }
        catch (SQLException e){
            System.out.println("There is an error-->"+e);
        }

        catch (Exception e) {
            System.out.println(e);
        }
    }
}
