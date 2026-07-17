import java.sql.*;
public class DBConnection {
	static String url = "jdbc:mysql://127.0.0.1:3306/student_management_system";
	static String username = "root";
	static String password =  "1234";
    public static Connection getConnection() {

        try {

            Connection con =
                    DriverManager.getConnection(url, username, password);

            return con;

        }

        catch (Exception e) {

            System.out.println(e);

            return null;
        }

    }



}
