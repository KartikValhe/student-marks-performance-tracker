import java.sql.*;
import java.util.Properties;
import java.io.FileInputStream;

public class DBConnection {
    private static Connection conn = null;

    public static Connection getConnection() {
        if (conn != null) return conn;
        try {
            Properties props = new Properties();
            FileInputStream in = new FileInputStream("config.properties"); // not in repo
            props.load(in);
            in.close();

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password");

            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
