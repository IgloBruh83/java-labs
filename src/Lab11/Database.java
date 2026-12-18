package Lab11;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class Database {
    public static Connection connect() throws IOException, SQLException {
        Properties settings = new Properties();
        try (InputStream file = Database.class.getResourceAsStream("database.properties")) {
            if (file == null) {
                throw new IOException("Не знайдено database.properties");
            }
            settings.load(file);
        }
        String url = settings.getProperty("url");
        return DriverManager.getConnection(url, settings);
    }

    public static void initialize(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS departments (
                        id INTEGER PRIMARY KEY,
                        name CHAR(30) NOT NULL,
                        phone CHAR(15)
                    )
                    """);
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS employees (
                        id INTEGER PRIMARY KEY,
                        surname VARCHAR(20) NOT NULL,
                        name VARCHAR(10) NOT NULL,
                        position VARCHAR(20),
                        department_id INTEGER NOT NULL REFERENCES departments(id)
                    )
                    """);
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS tasks (
                        id INTEGER PRIMARY KEY,
                        description VARCHAR(50) NOT NULL,
                        employee_id INTEGER NOT NULL REFERENCES employees(id) ON DELETE CASCADE
                    )
                    """);

            try (ResultSet rows = statement.executeQuery("SELECT id FROM departments LIMIT 1")) {
                if (rows.next()) {
                    return;
                }
            }
            fillTables(statement);
        }
    }

    private static void fillTables(Statement statement) throws SQLException {
        statement.executeUpdate("""
                INSERT INTO departments (id, name, phone) VALUES
                    (1, 'Розробка', '101'),
                    (2, 'Тестування', '102')
                """);
        statement.executeUpdate("""
                INSERT INTO employees (id, surname, name, position, department_id) VALUES
                    (1, 'Коваль', 'Олег', 'Програміст', 1),
                    (2, 'Бондар', 'Анна', 'Інженер', 1),
                    (3, 'Мельник', 'Іван', 'Тестувальник', 2)
                """);
        statement.executeUpdate("""
                INSERT INTO tasks (description, employee_id) VALUES
                    ('Створити таблиці', 1),
                    ('Підключити датчик', 2),
                    ('Перевірити збереження даних', 3)
                """);
    }
}
