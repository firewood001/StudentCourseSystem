package model;

public class Class {

	private int m_id;
	private String m_classNo;
	private String m_name;
	private String m_grade;
	private String m_major;

	public Class() {
	}

	public Class(String classNo, String name, String grade, String major) {
		m_classNo = classNo;
		m_name = name;
		m_grade = grade;
		m_major = major;
	}

	public int getId() {
		return m_id;
	}

	public void setId(int m_id) {
		this.m_id = m_id;
	}

	public String getClassNo() {
		return m_classNo;
	}

	public void setClassNo(String m_classNo) {
		this.m_classNo = m_classNo;
	}

	public String getName() {
		return m_name;
	}

	public void setName(String m_name) {
		this.m_name = m_name;
	}

	public String getGrade() {
		return m_grade;
	}

	public void setGrade(String m_grade) {
		this.m_grade = m_grade;
	}

	public String getMajor() {
		return m_major;
	}

	public void setMajor(String m_major) {
		this.m_major = m_major;
	}

	@Override
	public String toString() {
		return m_classNo + "-" + m_name;
	}
}
