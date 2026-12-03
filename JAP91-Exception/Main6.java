//SQLException
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;

public class Main6 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/startersql",
                "root",
                "your_password"
            );

            Statement st = con.createStatement();

            st.executeQuery("SELEC * FROM users");

            System.out.println("Query successful");

            con.close();

        } catch (SQLException e) {
            System.out.println("SQL error occurred");
        }
    }
}