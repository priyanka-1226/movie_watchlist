import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class App {

    static String url = "jdbc:mysql://localhost:3306/jdbc_demo";
    static String user = "root";
    static String pass = "ankita#1226?";

    public static void main(String[] args) {
        readStudents(); 
    }

    static void readStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("---- Students (READ) ----");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + ", " +
                    rs.getString("name") + ", " +
                    rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
