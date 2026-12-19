
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentManager {

    public void addStudent(Student s) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students (name, roll_no, marks) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.name);
            ps.setInt(2, s.rollNo);
            ps.setInt(3, s.marks);

            ps.executeUpdate();

            IO.println("Student Added Successfully!");

            con.close();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }
    }

    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                IO.println("Name: " + rs.getString("name"));
                IO.println("Roll No: " + rs.getInt("roll_no"));
                IO.println("Marks: " + rs.getInt("marks"));
                IO.println("------------------");
            }

            con.close();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }
    }

    public void searchStudent(int rollNo) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, rollNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                IO.println("Name: " + rs.getString("name"));
                IO.println("Roll No: " + rs.getInt("roll_no"));
                IO.println("Marks: " + rs.getInt("marks"));
            } else {
                IO.println("Student Not Found!");
            }

            con.close();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }
    }

    public void updateStudent(int rollNo, String newName, int newMarks) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE students SET name = ?, marks = ? WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, newMarks);
            ps.setInt(3, rollNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                IO.println("Student Updated Successfully!");
            } else {
                IO.println("Student Not Found!");
            }

            con.close();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }
    }

    public void deleteStudent(int rollNo) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE roll_no = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, rollNo);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                IO.println("Student Deleted Successfully!");
            } else {
                IO.println("Student Not Found!");
            }

            con.close();

        } catch (Exception e) {
            IO.println(e.getMessage());
        }
    }
}
