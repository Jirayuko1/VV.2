package Login;
import java.sql.*;
public class Login {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/data";
        String user = "root";
        String password = "";
        
        try{
          Class.forName("com.mysql.cj.jdbc.Driver");
          Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Login Success !!! ");
            conn.close();
            
        }catch(Exception e){
          e.printStackTrace();
        }
    }
}
