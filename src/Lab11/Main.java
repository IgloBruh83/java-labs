package Lab11;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws IOException, SQLException {
        try (Connection connection = Database.connect()) {
            connection.setAutoCommit(false);
            try {
                Database.initialize(connection);
                connection.commit();
                demonstrate(new Company(connection));
            } finally {
                connection.rollback();
            }
            System.out.println("\nДемонстраційні зміни скасовано.");
        }
    }

    private static void demonstrate(Company company) throws SQLException {
        System.out.println("Усі співробітники");
        company.showEmployees();
        System.out.println("\nУсі завдання");
        company.showTasks();
        System.out.println("\nСпівробітники відділу №1");
        company.showDepartmentEmployees(1);

        company.addTask(1, "Налаштувати з'єднання з БД");
        System.out.println("\nЗавдання співробітника №1 після додавання");
        company.showEmployeeTasks(1);

        if (company.deleteEmployee(1)) {
            System.out.println("\nСпівробітники після видалення співробітника №1");
            company.showEmployees();
            System.out.println("\nЗавдання, що залишилися");
            company.showTasks();
        }
    }
}
