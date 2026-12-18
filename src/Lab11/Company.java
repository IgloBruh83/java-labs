package Lab11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Company {
    private static final String EMPLOYEES = """
            SELECT e.id, e.surname, e.name, e.position, d.name AS department
            FROM employees e JOIN departments d ON e.department_id = d.id
            """;

    private static final String TASKS = """
            SELECT t.id, t.description, e.surname, e.name
            FROM tasks t JOIN employees e ON t.employee_id = e.id
            """;

    private final Connection connection;

    public Company(Connection connection) {
        this.connection = connection;
    }

    public void showEmployees() throws SQLException {
        try (PreparedStatement query = connection.prepareStatement(EMPLOYEES + "ORDER BY e.id")) {
            printEmployees(query);
        }
    }

    public void showDepartmentEmployees(int departmentId) throws SQLException {
        String sql = EMPLOYEES + "WHERE e.department_id = ? ORDER BY e.id";
        try (PreparedStatement query = connection.prepareStatement(sql)) {
            query.setInt(1, departmentId);
            printEmployees(query);
        }
    }

    private void printEmployees(PreparedStatement query) throws SQLException {
        try (ResultSet rows = query.executeQuery()) {
            while (rows.next()) {
                System.out.printf("%d. %s %s - %s (%s)%n", rows.getInt("id"),
                        rows.getString("surname"), rows.getString("name"),
                        rows.getString("position"), rows.getString("department"));
            }
        }
    }

    public void showTasks() throws SQLException {
        try (PreparedStatement query = connection.prepareStatement(TASKS + "ORDER BY t.id")) {
            printTasks(query);
        }
    }

    public void showEmployeeTasks(int employeeId) throws SQLException {
        String sql = TASKS + "WHERE t.employee_id = ? ORDER BY t.id";
        try (PreparedStatement query = connection.prepareStatement(sql)) {
            query.setInt(1, employeeId);
            printTasks(query);
        }
    }

    private void printTasks(PreparedStatement query) throws SQLException {
        try (ResultSet rows = query.executeQuery()) {
            while (rows.next()) {
                System.out.printf("%d. %s - %s %s%n", rows.getInt("id"),
                        rows.getString("description"), rows.getString("surname"),
                        rows.getString("name"));
            }
        }
    }

    public void addTask(int employeeId, String description) throws SQLException {
        String sql = "INSERT INTO tasks (employee_id, description) VALUES (?, ?)";
        try (PreparedStatement query = connection.prepareStatement(sql)) {
            query.setInt(1, employeeId);
            query.setString(2, description);
            query.executeUpdate();
        }
    }

    public boolean deleteEmployee(int employeeId) throws SQLException {
        try (PreparedStatement query = connection.prepareStatement("DELETE FROM employees WHERE id = ?")) {
            query.setInt(1, employeeId);
            return query.executeUpdate() == 1;
        }
    }
}
