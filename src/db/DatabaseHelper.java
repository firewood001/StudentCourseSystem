package db;

import java.sql.*;

public class DatabaseHelper {
	private static final String DB_URL="jdbc:sqlite:student_course.db";
	private static Connection connection=null;
	
	public static Connection getConnection() {
		if(connection==null) {
			try {
				Class.forName("org.sqlite.JDBC");
				connection = DriverManager.getConnection(DB_URL);
				createTable();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
		return connection;
	}

	private static void createTable() {
		String createClassTable = "CREATE TABLE IF NOT EXISTS classes ("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
	                +" class_no TEXT UNIQUE NOT NULL, "
	                +" name TEXT NOT NULL, "
	                +" grade TEXT NOT NULL, "
	                +" major TEXT NOT NULL, "
	                +" created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
	                +" updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP "
	            +")";
		
		String createStudentTable="CREATE TABLE IF NOT EXISTS Students("
				+ "id INTEGER PRIMARY KEY AUTOINCREMENT, "
				+ "student_no TEXT UNIQUE NOT NULL, "
				+ "name TEXT NOT NULL, "
				+ "gender TEXT NOT NULL,"
				+ "class_id INTEGER, "
				+" created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                +" updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                +" FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE SET NULL "
				+ ")";
		
		String createStudentNoIndex = "CREATE INDEX IF NOT EXISTS idx_students_student_no ON students(student_no)";
		String createStudentClassIndex = "CREATE INDEX IF NOT EXISTS idx_students_class_id ON students(class_id)";
		String createClassNoIndex = "CREATE INDEX IF NOT EXISTS idx_classes_class_no ON classes(class_no)";
		
		try(Statement stmt = connection.createStatement()){
			stmt.execute(createClassTable);
			stmt.execute(createStudentTable);
			stmt.execute(createStudentNoIndex);
			stmt.execute(createStudentClassIndex);
			stmt.execute(createClassNoIndex);
			System.out.print("tables creation has been finished");
			insertSampleData();
		}
		catch(SQLException e) {
			System.err.println("tables creation fail: "+e.getMessage());
			e.printStackTrace();
			
		}
	}
	
	private static void insertSampleData() {
        try {
            // 检查班级表是否有数据
            String checkClassSql = "SELECT COUNT(*) FROM classes";
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(checkClassSql)) {
                if (rs.next() && rs.getInt(1) == 0) {
                    // 插入示例班级数据
                    String insertClasses = "INSERT INTO classes (class_no, name, grade, major) VALUES "
                        +"('CS202401', 'cs01', '2026', 'Computer&Science'), "
                        +"('CS202402', 'cs02', '2026', 'Computer&Science'), "
                        +"('SE202401', 'SE01', '2026', 'Software Engineer'), "
                        +"('AI202401', 'AI01', '2026', 'Artificial Intelligence') ";
                    stmt.execute(insertClasses);
                }
            }
            
            String checkStudentSql = "SELECT COUNT(*) FROM students";
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(checkStudentSql)) {
                if (rs.next() && rs.getInt(1) == 0) {
                    String insertStudents = "INSERT INTO students (student_no, name, gender, class_id) VALUES "
                        +"('2024001', 'Ada', 'F', 1), "
                        +"('2024002', 'Brown', 'M', 1), "
                        +"('2024003', 'Carol', 'F', 1), "
                        +"('2024004', 'Denver', 'F', 2), "
                        +"('2024005', 'Ella', 'F', 2), "
                        +"('2024006', 'Fire', 'M', 3), "
                        +"('2024007', 'Gary', 'M', 3), "
                        +"('2024008', 'Hellen', 'F', NULL)";
                    stmt.execute(insertStudents);
                }
            }
            
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
