import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class StudentDAO {
    public void addStudent(Student student) {
        Connection con = DBconnection.getConnection();
        String sql = "INSERT INTO student(name, department, year, email, phone) VALUES(?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getYear());
            ps.setString(4, student.getEmail());
            ps.setString(5, student.getPhone());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            } else {
                System.out.println("Failed to Add Student!");
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
    public void viewStudents() {
        Connection con = DBconnection.getConnection();
        String sql = "SELECT * FROM student";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            System.out.println("ID\tName\tDepartment\tYear\tEmail\tPhone");
            System.out.println("--------------------------------------------------------------");
            while (rs.next()) {
                System.out.println(
    rs.getInt("id") + "\t" +
    rs.getString("name") + "\t" +
    rs.getString("department") + "\t" +
    rs.getInt("year") + "\t" +
    rs.getString("email") + "\t" +
    rs.getString("phone")
);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void updateStudent(Student student) {
        Connection con = DBconnection.getConnection();
        String sql = "UPDATE student SET name=?, department=?, year=?, email=?, phone=? WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getYear());
            ps.setString(4, student.getEmail());
            ps.setString(5, student.getPhone());
            ps.setInt(6, student.getId());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Failed to Update Student!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteStudent(int id) {
        Connection con = DBconnection.getConnection();
        String sql = "DELETE FROM student WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}