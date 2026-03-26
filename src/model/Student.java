package model;

public class Student {

	private int id;
	private String studentNo;
	private String name;
	private String gender;
	private int classId;
	private String className;

	public Student() {
	}

	public Student(int id, String studentNo, String name, String gender, int classId, String className) {
		super();
		this.id = id;
		this.studentNo = studentNo;
		this.name = name;
		this.gender = gender;
		this.classId = classId;
		this.className = className;
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStudentNo() {
		return studentNo;
	}

	public void setStudentNo(String studentNo) {
		this.studentNo = studentNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public int getClassId() {
		return classId;
	}

	public void setClassId(int classId) {
		this.classId = classId;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

}
