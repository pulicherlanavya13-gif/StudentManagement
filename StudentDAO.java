import java.sql.*;

public class StudentDAO {

    
    public void insertstudent(Student s) {

        String query = "INSERT INTO students VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getDepartment());
            ps.setString(5, s.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    
    public void displayStudents() {

        String query1 = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(query1);
             ResultSet rs = ps1.executeQuery()) {

            System.out.println("All Students Records");

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("studentId"));
                System.out.println("Name: " + rs.getString("studentName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }
}