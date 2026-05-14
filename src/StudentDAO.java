import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String CREATE_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "course VARCHAR(100) NOT NULL, " +
                    "marks INT NOT NULL, " +
                    "attendance INT NOT NULL" +
                    ")";

    private static final String INSERT_STUDENT_SQL =
            "INSERT INTO students (name, course, marks, attendance) VALUES (?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT * FROM students";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM students WHERE id = ?";
    private static final String UPDATE_MARKS_SQL = "UPDATE students SET marks = ? WHERE id = ?";
    private static final String DELETE_SQL = "DELETE FROM students WHERE id = ?";

    /**
     * Create the students table if it does not already exist.
     */
    public void createStudentTableIfNeeded() {
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to create student table because database connection failed.");
            return;
        }
        try (PreparedStatement statement = connection.prepareStatement(CREATE_TABLE_SQL)) {
            statement.execute();
        } catch (SQLException e) {
            System.out.println("Error creating students table: " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }

    /**
     * Insert a new student into the database.
     *
     * @param student Student object containing data to save
     * @return true when insert succeeds, false otherwise
     */
    public boolean addStudent(Student student) {
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to add student because database connection failed.");
            return false;
        }
        try (PreparedStatement statement = connection.prepareStatement(INSERT_STUDENT_SQL)) {
            statement.setString(1, student.getName());
            statement.setString(2, student.getCourse());
            statement.setInt(3, student.getMarks());
            statement.setInt(4, student.getAttendance());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
            return false;
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }

    /**
     * Retrieve all students from the database.
     *
     * @return list of Student objects
     */
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to fetch students because database connection failed.");
            return students;
        }
        try (PreparedStatement statement = connection.prepareStatement(SELECT_ALL_SQL);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                students.add(mapRowToStudent(resultSet));
            }
        } catch (SQLException e) {
            System.out.println("Error reading students: " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
        return students;
    }

    /**
     * Find a student by ID.
     *
     * @param id student id
     * @return Student object or null if not found
     */
    public Student getStudentById(int id) {
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to search student because database connection failed.");
            return null;
        }
        try (PreparedStatement statement = connection.prepareStatement(SELECT_BY_ID_SQL)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRowToStudent(resultSet);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching student: " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
        return null;
    }

    /**
     * Update the marks for a student by ID.
     *
     * @param id      student id
     * @param newMarks new marks value
     * @return true if update succeeded
     */
    public boolean updateStudentMarks(int id, int newMarks) {
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to update student because database connection failed.");
            return false;
        }
        try (PreparedStatement statement = connection.prepareStatement(UPDATE_MARKS_SQL)) {
            statement.setInt(1, newMarks);
            statement.setInt(2, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating marks: " + e.getMessage());
            return false;
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }

    /**
     * Delete a student record by ID.
     *
     * @param id student id
     * @return true if delete succeeded
     */
    public boolean deleteStudent(int id) {
        Connection connection = DBConnection.getConnection();
        if (connection == null) {
            System.out.println("Unable to delete student because database connection failed.");
            return false;
        }
        try (PreparedStatement statement = connection.prepareStatement(DELETE_SQL)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
            return false;
        } finally {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }

    private Student mapRowToStudent(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String name = resultSet.getString("name");
        String course = resultSet.getString("course");
        int marks = resultSet.getInt("marks");
        int attendance = resultSet.getInt("attendance");
        return new Student(id, name, course, marks, attendance);
    }
}
