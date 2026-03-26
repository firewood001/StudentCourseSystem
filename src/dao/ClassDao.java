package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DatabaseHelper;

public class ClassDao {
	public boolean addClass(model.Class clazz) {
		String sql = "INSERT INTO classes (class_no, name, grade, major) VALUES (?, ?, ?, ?)";
		
		try(PreparedStatement pstmt=DatabaseHelper.getConnection().prepareStatement(sql)){
			pstmt.setString(1, clazz.getClassNo());
			pstmt.setString(2, clazz.getName());
			pstmt.setString(3, clazz.getGrade());
			pstmt.setString(4, clazz.getMajor());
			
			return pstmt.executeUpdate()>0;
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean deleteClass(int id) {
		String sql = "DELETE FROM classes WHERE id=?";
		try(PreparedStatement pstmt=DatabaseHelper.getConnection().prepareStatement(sql)){
			pstmt.setInt(1, id);
			return pstmt.executeLargeUpdate()>0;
		}
		catch(SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean updateClass(model.Class clazz) {
		String sql = "UPDATE classes SET class_no = ?, name = ?, grade = ?, major = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, clazz.getClassNo());
            pstmt.setString(2, clazz.getName());
            pstmt.setString(3, clazz.getGrade());
            pstmt.setString(4, clazz.getMajor());
            pstmt.setInt(5, clazz.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
	}
	
	public List<model.Class> getAllClasses() {
        List<model.Class> classes = new ArrayList<>();
        String sql = "SELECT * FROM classes ORDER BY id";
        try (Statement stmt = DatabaseHelper.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                model.Class clazz = new model.Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassNo(rs.getString("class_no"));
                clazz.setName(rs.getString("name"));
                clazz.setGrade(rs.getString("grade"));
                clazz.setMajor(rs.getString("major"));
                classes.add(clazz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return classes;
    }
	
	public model.Class getClassById(int id) {
        String sql = "SELECT * FROM classes WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                model.Class clazz = new model.Class();
                clazz.setId(rs.getInt("id"));
                clazz.setClassNo(rs.getString("class_no"));
                clazz.setName(rs.getString("name"));
                clazz.setGrade(rs.getString("grade"));
                clazz.setMajor(rs.getString("major"));
                return clazz;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
	
	public int getStudentCount(int classId) {
        String sql = "SELECT COUNT(*) FROM students WHERE class_id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, classId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
	
	public List<model.Class> searchClasses(String keyword){
	    String sql = "SELECT * FROM classes WHERE class_no LIKE ? OR name LIKE ? ORDER BY Id";
	    List<model.Class> classes = new ArrayList<>();
	    try(PreparedStatement stmt = DatabaseHelper.getConnection().prepareStatement(sql)){
	        String searchKey = "%" + keyword + "%";
	        stmt.setString(1, searchKey);
	        stmt.setString(2, searchKey);

	        ResultSet rs = stmt.executeQuery();
	        while(rs.next()){
	            model.Class cls = new model.Class();
	            cls.setId(rs.getInt("Id"));
	            cls.setClassNo(rs.getString("class_no"));
	            cls.setGrade(rs.getString("grade"));
	            cls.setName(rs.getString("name"));
	            cls.setMajor(rs.getString("major"));
	            classes.add(cls);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return classes;
	}
}