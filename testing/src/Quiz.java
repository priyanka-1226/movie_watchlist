import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Quiz {

    static String url = "jdbc:mysql://localhost:3306/jdbc_demo";
    static String user = "root";
    static String password = "ankita#1226?";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose an option: ");
        System.out.println("1. Insert question");
        System.out.println("2. Delete question");

        int choice = sc.nextInt();
        sc.nextLine(); 

        if (choice == 1) {
            System.out.print("Enter the maths question: ");
            String ques = sc.nextLine();

            System.out.print("Enter opt a: ");
            int a = sc.nextInt();

            System.out.print("Enter opt b: ");
            int b = sc.nextInt();

            System.out.print("Enter opt c: ");
            int c = sc.nextInt();

            System.out.print("Enter opt d: ");
            int d = sc.nextInt();

            sc.nextLine(); 
            System.out.print("Enter Correct choice: ");
            String f = sc.nextLine();

            insertQuiz(ques, a, b, c, d, f);
        }
        else if (choice == 2) {
            System.out.print("Enter question to delete: ");
            String ques = sc.nextLine();
            deleteQuiz(ques);
        }
        else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }


    public static void insertQuiz(String ques, int opt_a, int opt_b, int opt_c, int opt_d, String CA) {

        String sql = "INSERT INTO question_bank (ques, opt_a, opt_b, opt_c, opt_d, CA) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ques);
            ps.setInt(2, opt_a);
            ps.setInt(3, opt_b);
            ps.setInt(4, opt_c);
            ps.setInt(5, opt_d);
            ps.setString(6, CA);

            ps.executeUpdate();
            System.out.println("Question inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteQuiz(String ques) {

        String sql = "DELETE FROM question_bank WHERE ques = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ques);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Question deleted successfully!");
            } else {
                System.out.println("Question not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

