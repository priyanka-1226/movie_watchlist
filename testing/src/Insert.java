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

        System.out.println("Choose an option: ");
        System.out.println("1. Insert movie");
        System.out.println("2. Delete movie");
        int choice = sc.nextInt();
        sc.nextLine(); 

        if (choice == 1) {
            System.out.print("Enter movie name: ");
            String movie = sc.nextLine();

            System.out.print("Enter genre: ");
            String genre = sc.nextLine();

            System.out.print("Enter rating: ");
            double rating = sc.nextDouble();
            sc.nextLine(); 

            System.out.print("Enter status: ");
            String status = sc.nextLine();

            insertMovie(movie, genre, rating, status);

        } else if (choice == 2) {
            System.out.print("Enter movie name to delete: ");
            String movie = sc.nextLine();

            deleteMovie(movie);

        } else {
            System.out.println(" Invalid choice.");
        }

        sc.close();
    }

    static void insertMovie(String movie, String genre, double rating, String status) {

        String sql = "INSERT INTO movie_watchlist (movie, genre, rating, status) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, movie);
            ps.setString(2, genre);
            ps.setDouble(3, rating);
            ps.setString(4, status);

            ps.executeUpdate();
            System.out.println(" Movie inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteMovie(String movie) {
        String sql = "DELETE FROM movie_watchlist WHERE movie = ?";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, movie);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println(" Movie deleted successfully!");
            } else {
                System.out.println(" Movie not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
