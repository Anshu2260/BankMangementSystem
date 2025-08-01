import java.sql.*;

public class Conn {
    Connection c;
    Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bnakmanagementsystem", "root", "Anshu@2260");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
