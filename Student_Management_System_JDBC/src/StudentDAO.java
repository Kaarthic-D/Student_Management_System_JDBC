import java.sql.*;
import java.util.ArrayList;
public class StudentDAO {
    public static void addStudent(Student s) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "insert into students values(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, s.getid());

            ps.setString(2, s.getname());

            ps.setInt(3, s.getage());

            ps.setInt(4, s.getmarks());

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
    public static void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "select * from students";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " " +
                        rs.getString("student_name") + " " +
                        rs.getInt("student_age") + " " +
                        rs.getInt("student_marks")
                );

            }

            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
    public void updateStudentMarks(int id, int marks) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "update students set student_marks=? where student_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, marks);

            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Updated Successfully");

            else

                System.out.println("Student Not Found");

            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
    public void deleteStudent(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "delete from students where student_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)

                System.out.println("Deleted Successfully");

            else

                System.out.println("Student Not Found");

            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
    public void enrollStudent(Student s, int courseId) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            // Turn off auto commit
            con.setAutoCommit(false);

            // Insert into students
            String studentQuery = "INSERT INTO students VALUES(?,?,?,?)";

            PreparedStatement ps1 = con.prepareStatement(studentQuery);

            ps1.setInt(1, s.getid());
            ps1.setString(2, s.getname());
            ps1.setInt(3, s.getage());
            ps1.setDouble(4, s.getmarks());

            ps1.executeUpdate();

            // Insert into enrollment
            String enrollQuery = "INSERT INTO enrollment VALUES(?,?)";

            PreparedStatement ps2 = con.prepareStatement(enrollQuery);

            ps2.setInt(1, s.getid());
            ps2.setInt(2, courseId);

            ps2.executeUpdate();

            // Save both queries
            con.commit();

            System.out.println("Student enrolled successfully.");

        } catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back.");
                }

            } catch (Exception ex) {

                System.out.println(ex);

            }

            System.out.println(e);

        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (Exception e) {

                System.out.println(e);

            }

        }

    }
    public void addStudentsBatch(ArrayList<Student> students) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            for (Student s : students) {

                ps.setInt(1, s.getid());
                ps.setString(2, s.getname());
                ps.setInt(3, s.getage());
                ps.setDouble(4, s.getmarks());

                ps.addBatch();

            }

            ps.executeBatch();

            System.out.println("Batch Insert Successful.");

            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);

        }

    }
    public void scrollAndUpdateStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(
                    query,
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE
            );

            ResultSet rs = ps.executeQuery();

            // First Row
            rs.first();
            System.out.println("First Student : " + rs.getString("student_name"));

            // Last Row
            rs.last();
            System.out.println("Last Student : " + rs.getString("student_name"));

            // Previous Row
            rs.previous();
            System.out.println("Previous Student : " + rs.getString("student_name"));

            // Go to second row
            rs.absolute(2);
            System.out.println("Second Student : " + rs.getString("student_name"));

            // Update marks of second row
            rs.updateDouble("student_marks", 100);

            rs.updateRow();

            System.out.println("Marks Updated Successfully.");

            rs.close();
            ps.close();
            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
    public void displayMetadata() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            ResultSetMetaData metaData = rs.getMetaData();

            int columnCount = metaData.getColumnCount();

            System.out.println("Number of Columns : " + columnCount);

            for (int i = 1; i <= columnCount; i++) {

                System.out.println("Column " + i + " : " + metaData.getColumnName(i));

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }

}
