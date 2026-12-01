import java.sql.*;

public class EmployeeDAO {

    // 1. ADD
    public void addEmployee(String name, String dept, double salary) {
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        try (Connection con = DB.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setDouble(3, salary);
            ps.executeUpdate();
            System.out.println("Employee added successfully!");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 2. VIEW ALL
    public void viewEmployees() {
        String sql = "SELECT * FROM employees ORDER BY id ASC";
        try (Connection con = DB.connect(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            printResultSet(rs);
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 3. SEARCH BY DEPARTMENT
    public void searchByDepartment(String dept) {
        String sql = "SELECT * FROM employees WHERE department LIKE ?";
        try (Connection con = DB.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + dept + "%");
            try (ResultSet rs = ps.executeQuery()) {
                printResultSet(rs);
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 4. UPDATE SALARY
    public void updateSalary(int id, double newSalary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        try (Connection con = DB.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Salary updated!" : "Employee ID not found.");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 5. DELETE
    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection con = DB.connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Employee deleted!" : "Employee ID not found.");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
    // 6. DEPARTMENT PAYROLL SUMMARY (SQL GROUP BY & AGGREGATES)
    public void viewDepartmentSummary() {
        String sql = """
                SELECT department,
                       COUNT(*) AS total_staff,
                       SUM(salary) AS total_payroll,
                       AVG(salary) AS avg_salary
                FROM employees
                GROUP BY department
                ORDER BY total_payroll DESC
                """;
        try (Connection con = DB.connect(); Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n---------------------------------------------------------------------");
            System.out.printf("%-18s | %-12s | %-15s | %-15s\n",
                    "Department", "Headcount", "Total Payroll", "Avg Salary");
            System.out.println("---------------------------------------------------------------------");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-18s | %-12d | %-15.2f | %-15.2f\n",
                        rs.getString("department"),
                        rs.getInt("total_staff"),
                        rs.getDouble("total_payroll"),
                        rs.getDouble("avg_salary"));
            }
            if (!found) {
                System.out.println("No employee records available.");
            }
            System.out.println("---------------------------------------------------------------------");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    // 7. EXPORT ALL EMPLOYEES TO CSV FILE
    public void exportToCSV(String fileName) {
        String sql = "SELECT * FROM employees ORDER BY id ASC";
        try (Connection con = DB.connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql);
             java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(fileName))) {

            writer.println("ID,Name,Department,Salary");
            int count = 0;
            while (rs.next()) {
                writer.printf("%d,\"%s\",\"%s\",%.2f\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
                count++;
            }
            System.out.println("Exported " + count + " records to " + fileName);
        } catch (Exception e) {
            System.out.println("Export Error: " + e.getMessage());
        }
    }

    private void printResultSet(ResultSet rs) throws SQLException {
        System.out.println("\n------------------------------------------------------------");
        System.out.printf("%-5s | %-20s | %-15s | %-10s\n", "ID", "Name", "Department", "Salary");
        System.out.println("------------------------------------------------------------");
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.printf("%-5d | %-20s | %-15s | %-10.2f\n",
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getDouble("salary"));
        }
        if (!found) {
            System.out.println("No matching employee records found.");
        }
        System.out.println("------------------------------------------------------------");
    }
}