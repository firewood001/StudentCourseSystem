package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import db.DatabaseHelper;
import model.Student;

public class StudentDao {
	// 添加学生
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (student_no, name, gender, class_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getStudentNo());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getGender());
            if (student.getClassId() > 0) {
                pstmt.setInt(4, student.getClassId());
            } else {
                pstmt.setNull(4, Types.INTEGER);
            }
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 删除学生
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 更新学生
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET student_no = ?, name = ?, gender = ?, class_id = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getStudentNo());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getGender());
            if (student.getClassId() > 0) {
                pstmt.setInt(4, student.getClassId());
            } else {
                pstmt.setNull(4, Types.INTEGER);
            }
            pstmt.setInt(5, student.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 查询所有学生（带班级名称）
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT s.*, c.name as class_name FROM students s LEFT JOIN classes c ON s.class_id = c.id ORDER BY s.id";
        try (Statement stmt = DatabaseHelper.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Student student = extractStudentFromResultSet(rs);
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
    
    // 按班级查询学生（一对多查询：查询某个班级的所有学生）
    public List<Student> getStudentsByClassId(int classId) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT s.*, c.name as class_name FROM students s LEFT JOIN classes c ON s.class_id = c.id WHERE s.class_id = ? ORDER BY s.student_no";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, classId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Student student = extractStudentFromResultSet(rs);
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
    
    // 搜索学生（按学生号、姓名或班级）
    public List<Student> searchStudents(String keyword) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT s.*, c.name as class_name FROM students s LEFT JOIN classes c ON s.class_id = c.id " +
                    "WHERE s.student_no LIKE ? OR s.name LIKE ? OR c.name LIKE ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            String searchKey = "%" + keyword + "%";
            pstmt.setString(1, searchKey);
            pstmt.setString(2, searchKey);
            pstmt.setString(3, searchKey);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Student student = extractStudentFromResultSet(rs);
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }
    
    // 从ResultSet提取学生对象
    private Student extractStudentFromResultSet(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setStudentNo(rs.getString("student_no"));
        student.setName(rs.getString("name"));
        student.setGender(rs.getString("gender"));
        int classId = rs.getInt("class_id");
        if (!rs.wasNull()) {
            student.setClassId(classId);
        }
        student.setClassName(rs.getString("class_name"));
        return student;
    }
}
