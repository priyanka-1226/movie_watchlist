import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Insert {

    static String url = "jdbc:mysql://localhost:3306/jdbc_demo";
    static String user = "root";
    static String password = "ankita#1226?";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Choose an option: ");
            System.out.println("1. Insert Student");
            System.out.println("2. Delete Student");

            int choice = Integer.parseInt(sc.nextLine().trim());

            if (choice == 1) {

                System.out.print("Enter First Name: ");
                String firstName = sc.nextLine().trim();

                System.out.print("Enter Password: ");
                String pass = sc.nextLine().trim();

                System.out.print("Enter Email: ");
                String email = sc.nextLine().trim();

                System.out.print("Enter Phone Number: ");
                String phnNo = sc.nextLine().trim();

                System.out.print("Enter Marks: ");
                int marks = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Enter Duration: ");
                int duration = Integer.parseInt(sc.nextLine().trim());

                System.out.print("Enter Status: ");
                String status = sc.nextLine().trim();

                insertStudent(firstName, pass, email, phnNo, marks, duration, status);

            } 
            else if (choice == 2) {

                System.out.print("Enter Roll No to delete: ");
                int rollNo = Integer.parseInt(sc.nextLine().trim());

                deleteStudent(rollNo);

            } 
            else {
                System.out.println("Invalid choice.");
            }

        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter valid numeric input.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }

    // ================= INSERT STUDENT =================
    static void insertStudent(String firstName, String pass, String email,
                              String phnNo, int marks, int duration, String status) {

        String sql = "INSERT INTO students_details " +
                     "(first_name, pass, email, phn_no, marks, duration, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, pass);
            ps.setString(3, email);
            ps.setString(4, phnNo);
            ps.setInt(5, marks);
            ps.setInt(6, duration);
            ps.setString(7, status);

            ps.executeUpdate();
            System.out.println("✅ Student inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE STUDENT =================
    static void deleteStudent(int rollNo) {

        String sql = "DELETE FROM students_details WHERE roll_no = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rollNo);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Student deleted successfully!");
            } else {
                System.out.println("❌ Student not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
