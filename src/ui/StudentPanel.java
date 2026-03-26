package ui;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import dao.ClassDao;
import dao.StudentDao;
import model.Student;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;

public class StudentPanel extends JPanel {

	private JTextField tfStudentNo, tfName;
	private JComboBox<String> cbGender;
	private JComboBox<ClassComboItem> cbClass;

	private DefaultTableModel tableModel;
	private JTable studentTable;

	private JButton btnAdd, btnUpdate, btnDelete, btnClear, btnSearch;
	private JTextField tfSearch;

	private StudentDao studentDao;
	private ClassDao classDao;

	private int selectedIndex = -1;
	private int selectedId;

	private static class ClassComboItem{
		private int id;
		private String name;
		
		public ClassComboItem(int id, String name) {
			this.id = id;
			this.name=name;
		}
		
		public int getId() {return id;}
		
		@Override
		public String toString() {
			return name;
		}
	}
	
	/**
	 * Create the panel.
	 */
	public StudentPanel() {
		studentDao = new StudentDao();
		classDao = new ClassDao();

		initComponent();

		loadStudentData();
		loadClassComboBox();
	}

	private void initComponent() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		JPanel formPanel = new JPanel(new GridBagLayout());
		formPanel.setBorder(BorderFactory.createTitledBorder("Student"));

		GridBagConstraints gbcLblStudentNo = new GridBagConstraints();
		gbcLblStudentNo.insets = new Insets(5, 5, 5, 5);
		gbcLblStudentNo.gridx = 0;
		gbcLblStudentNo.gridy = 0;
		formPanel.add(new JLabel("StudentNo"), gbcLblStudentNo);

		GridBagConstraints gcbTfStudentNo = new GridBagConstraints();
		gcbTfStudentNo.insets = new Insets(5, 5, 5, 5);
		gcbTfStudentNo.gridx = 1;
		gcbTfStudentNo.gridy = 0;
		tfStudentNo = new JTextField(15);
		formPanel.add(tfStudentNo, gcbTfStudentNo);

		GridBagConstraints gbcLblName = new GridBagConstraints();
		gbcLblName.insets = new Insets(5, 5, 5, 5);
		gbcLblName.gridx = 0;
		gbcLblName.gridy = 1;
		formPanel.add(new JLabel("Name"), gbcLblName);

		GridBagConstraints gbcTfName = new GridBagConstraints();
		gbcTfName.insets = new Insets(5, 5, 5, 5);
		gbcTfName.gridx = 1;
		gbcTfName.gridy = 1;
		tfName = new JTextField(15);
		formPanel.add(tfName, gbcTfName);

		GridBagConstraints gbcLblGender = new GridBagConstraints();
		gbcLblGender.insets = new Insets(5, 5, 5, 5);
		gbcLblGender.gridx = 0;
		gbcLblGender.gridy = 2;
		formPanel.add(new JLabel("Gender"), gbcLblGender);

		GridBagConstraints gbcTfGender = new GridBagConstraints();
		gbcTfGender.insets = new Insets(5, 5, 5, 5);
		gbcTfGender.gridx = 1;
		gbcTfGender.gridy = 2;
		String[] items = {"M", "F"};
		cbGender = new JComboBox<>(items);
		formPanel.add(cbGender, gbcTfGender);

		GridBagConstraints gbcLblClass = new GridBagConstraints();
		gbcLblClass.insets = new Insets(5, 5, 5, 5);
		gbcLblClass.gridx = 0;
		gbcLblClass.gridy = 3;
		formPanel.add(new JLabel("Class"), gbcLblClass);

		GridBagConstraints gbcCbClass = new GridBagConstraints();
		gbcCbClass.insets = new Insets(5, 5, 5, 5);
		gbcCbClass.gridx = 1;
		gbcCbClass.gridy = 3;
		cbClass = new JComboBox<>();
		cbClass.setPreferredSize(new Dimension(120, 25));
		formPanel.add(cbClass, gbcCbClass);

		JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
		btnAdd = new JButton("Add");
		btnUpdate = new JButton("Modify");
		btnDelete = new JButton("Delete");
		btnClear = new JButton("Clear");

		btnPanel.add(btnAdd);
		btnPanel.add(btnUpdate);
		btnPanel.add(btnDelete);
		btnPanel.add(btnClear);

		GridBagConstraints gbcBtns = new GridBagConstraints();
		gbcBtns.insets = new Insets(5, 5, 5, 5);
		gbcBtns.gridx = 0;
		gbcBtns.gridy = 4;
		gbcBtns.gridwidth = 6;

		formPanel.add(btnPanel, gbcBtns);

		// student tables
		String[] columns = { "ID", "StudentNo", "Name", "Gender", "Class" };
		tableModel = new DefaultTableModel(columns, 0) {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		studentTable = new JTable(tableModel);
		studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		studentTable.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				onTableRowSelected();
			}
		});

		JScrollPane scrollPane = new JScrollPane(studentTable);
		scrollPane.setBorder(BorderFactory.createTitledBorder("Student List"));

		JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		searchPanel.setBorder(BorderFactory.createTitledBorder("Query"));
		tfSearch = new JTextField(15);
		btnSearch = new JButton("Query");
		JButton btnRefresh = new JButton("Refresh");
		
		searchPanel.add(new JLabel("Keyword:"));
		searchPanel.add(tfSearch);
		searchPanel.add(btnSearch);
		searchPanel.add(btnRefresh);
		
		add(formPanel, BorderLayout.NORTH);
		add(scrollPane, BorderLayout.CENTER);
		add(searchPanel, BorderLayout.SOUTH);
		
		btnAdd.addActionListener(e->addStudent());
		btnUpdate.addActionListener(e->updateStudent());
		btnDelete.addActionListener(e->deleteStudent());
		btnClear.addActionListener(e->clearForm());
		btnSearch.addActionListener(e->searchStudents());
		btnRefresh.addActionListener(e->loadStudentData());
		
		studentTable.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount()==2) {
					onTableRowSelected();
				}
			}
		});
	}

	private void addStudent() {
		String studentNo = tfStudentNo.getText().trim();
        String name = tfName.getText().trim();
        String gender = (String) cbGender.getSelectedItem();
        
        ClassComboItem classItem = (ClassComboItem)cbClass.getSelectedItem();//key-value item --> ClassComboItem(int id, String name)
        int classId = (classItem != null && classItem.getId()>0)?classItem.getId():null;
        
        if(studentNo.isEmpty()||name.isEmpty()) {
        	JOptionPane.showMessageDialog(this, "StudentNo and Name are not allowed to be empty");
        	return;
        }
        
        Student student = new Student();
        student.setStudentNo(studentNo);
        student.setName(name);
        student.setGender(gender);
        student.setClassId(classId);
        
        if(studentDao.addStudent(student)) {
        	JOptionPane.showMessageDialog(this, "inserted sucessfully");
        	clearForm();
        	loadStudentData();
        }
        else {
        	JOptionPane.showMessageDialog(this, "insertion failed. Maybe there is a same student");
        }
	}

	private void updateStudent() {
		if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a modifying student");
            return;
        }
        
        String studentNo = tfStudentNo.getText().trim();
        String name = tfName.getText().trim();
        String gender = (String) cbGender.getSelectedItem();
        ClassComboItem classItem = (ClassComboItem) cbClass.getSelectedItem();
        Integer classId = (classItem != null && classItem.getId() > 0) ? classItem.getId() : null;
        
        if (studentNo.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "StudentNo & Name are not allowed to be empty");
            return;
        }
        
        Student student = new Student();
        student.setId(selectedId);
        student.setStudentNo(studentNo);
        student.setName(name);
        student.setGender(gender);
        student.setClassId(classId);
        if (studentDao.updateStudent(student)) {
            JOptionPane.showMessageDialog(this, "Modified successfully");
            clearForm();
            loadStudentData();
            selectedId = -1;
        } else {
            JOptionPane.showMessageDialog(this, "Modification failed");
        }
	}

	private void deleteStudent() {
		if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Please select the deleting student");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure to delete the student£¿", "Confirm",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (studentDao.deleteStudent(selectedId)) {
                JOptionPane.showMessageDialog(this, "Deleted successfully");
                clearForm();
                loadStudentData();
                selectedId = -1;
            } else {
                JOptionPane.showMessageDialog(this, "Deletion failed");
            }
        }
	}

	private void clearForm() {
		tfStudentNo.setText("");
        tfName.setText("");
        cbGender.setSelectedIndex(0);
        if (cbClass.getItemCount() > 0) {
            cbClass.setSelectedIndex(0);
        }
        studentTable.clearSelection();
        selectedId = -1;
        tfStudentNo.requestFocus();
	}

	private void searchStudents() {
		String keyword = tfSearch.getText().trim();
		if(keyword.isEmpty()) {
			loadStudentData();
			return;
		}
		
		tableModel.setRowCount(0);
		List<Student> students = studentDao.searchStudents(keyword);
		for(Student s:students) {
			tableModel.addRow(new Object[] {
				s.getId(),
				s.getStudentNo(),
				s.getName(),
				s.getGender(),
				s.getClassName()
			});
		}
	}

	private void onTableRowSelected() {
		int selectedRow = studentTable.getSelectedRow();
		if(selectedRow>=0) {
			selectedId = (int)tableModel.getValueAt(selectedRow, 0);
			tfStudentNo.setText((String) tableModel.getValueAt(selectedRow, 1));
            tfName.setText((String) tableModel.getValueAt(selectedRow, 2));
            cbGender.setSelectedItem(tableModel.getValueAt(selectedRow, 3));
            
            String className = (String) tableModel.getValueAt(selectedRow, 4);
            
            for(int i =0;i<cbClass.getItemCount();i++) {
            	ClassComboItem item = cbClass.getItemAt(i);
            	if(item.toString().equals(className)) {
            		cbClass.setSelectedIndex(i);
            		break;
            	}
            }
		}
		
	}
	
	private void loadStudentData() {
		tableModel.setRowCount(0);
		List<Student> students = studentDao.getAllStudents();
		for(Student s: students) {
			tableModel.addRow(new Object[] {
				s.getId(),
				s.getStudentNo(),
				s.getName(),
				s.getGender(),
				s.getClassName()
			});
		}
	}

	private void loadClassComboBox() {
		cbClass.removeAllItems();
		cbClass.addItem(new ClassComboItem(0, "unsigned"));
		List<model.Class> classes = classDao.getAllClasses();
		for(model.Class c : classes) {
			cbClass.addItem(new ClassComboItem(c.getId(), c.getName()));
		}
	}
	
	public void showStudentsByClass(int classId, String className) {
		tfSearch.setText("");
		tableModel.setRowCount(0);
		List<Student> students = studentDao.getStudentsByClassId(classId);
		for(Student s: students) {
			tableModel.addRow(new Object[] {
				s.getId(),
				s.getStudentNo(),
				s.getName(),
				s.getGender(),
				s.getClassName()
			});
		}
		if(students.isEmpty()) {
			JOptionPane.showMessageDialog(this, className+" No students");
		}
		else {
			JOptionPane.showMessageDialog(this, "Students: "+students.size());
		}
	}
}
