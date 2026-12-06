package mate.academy.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionUtil {
    private static final Properties DB_PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConnectionUtil.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("Cannot find db.properties");
            }

            DB_PROPERTIES.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load database properties", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = DB_PROPERTIES.getProperty("db.url");
        String user = DB_PROPERTIES.getProperty("db.user");
        String password = DB_PROPERTIES.getProperty("db.password");

        return DriverManager.getConnection(url, user, password);
    }
}
