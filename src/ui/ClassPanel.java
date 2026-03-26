package ui;

import javax.swing.table.DefaultTableModel;

import dao.ClassDao;

import java.awt.*;

import javax.swing.*;
import java.util.List;

public class ClassPanel extends JPanel {
	private JTextField tfClassNo, tfName, tfGrade, tfMajor;
	private JButton btnAdd,btnUpdate,btnDelete,btnClear,btnViewStudents,btnSearch;

	private DefaultTableModel tableModel;
	private JTable classTable;
	private JTextField tfSearch;
	
	private ClassDao classDao=new ClassDao();
	
	private int selectedId = -1;
	/**
	 * Create the panel.
	 */
	public ClassPanel() {
		initComponent();
	}

	private void initComponent() {
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(1, 1, 1, 1));

		// 顶部：输入表单
		GridBagLayout gbl_formPanel = new GridBagLayout();
		gbl_formPanel.columnWeights = new double[]{0.0, 0.0};
		gbl_formPanel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0};
		JPanel formPanel = new JPanel(gbl_formPanel);
		formPanel.setBorder(BorderFactory.createTitledBorder("Class Info"));
		
		// 班级编号
		GridBagConstraints gbcClassName = new GridBagConstraints();
		gbcClassName.anchor = GridBagConstraints.WEST;
		gbcClassName.insets = new Insets(5, 5, 5, 5);
		gbcClassName.gridx = 0;
		gbcClassName.gridy = 0;
		JLabel label = new JLabel("ClassNo:");
		formPanel.add(label, gbcClassName);

		GridBagConstraints gcbClassNo = new GridBagConstraints();
		gcbClassNo.insets = new Insets(5, 5, 5, 5);
		gcbClassNo.anchor = GridBagConstraints.WEST;
		gcbClassNo.gridx = 1;
		gcbClassNo.gridy = 0;
		tfClassNo = new JTextField(15);
		formPanel.add(tfClassNo, gcbClassNo);

		// 班级名称
		GridBagConstraints gbcLabelName = new GridBagConstraints();
		gbcLabelName.insets = new Insets(5, 5, 5, 5);
		gbcLabelName.gridx = 0;
		gbcLabelName.gridy = 1;
		JLabel label_1 = new JLabel("Name:");
		formPanel.add(label_1, gbcLabelName);

		GridBagConstraints gbcTxtName = new GridBagConstraints();
		gbcTxtName.insets = new Insets(5, 5, 5, 5);
		gbcTxtName.gridx = 1;
		gbcTxtName.gridy = 1;
		tfName = new JTextField(15);
		formPanel.add(tfName, gbcTxtName);

		// 年级
		GridBagConstraints gbcLabelGrade = new GridBagConstraints();
		gbcLabelGrade.insets = new Insets(5, 5, 5, 5);
		gbcLabelGrade.gridx = 0;
		gbcLabelGrade.gridy = 2;
		JLabel label_2 = new JLabel("Grade:");
		formPanel.add(label_2, gbcLabelGrade);

		GridBagConstraints gbcTxtGrade = new GridBagConstraints();
		gbcTxtGrade.insets = new Insets(5, 5, 5, 5);
		gbcTxtGrade.gridx = 1;
		gbcTxtGrade.gridy = 2;
		tfGrade = new JTextField(15);
		formPanel.add(tfGrade, gbcTxtGrade);

		// 专业
		GridBagConstraints gbcLabelMajor = new GridBagConstraints();
		gbcLabelMajor.insets = new Insets(5, 5, 0, 5);
		gbcLabelMajor.gridx = 0;
		gbcLabelMajor.gridy = 3;
		JLabel label_3 = new JLabel("Major:");
		formPanel.add(label_3, gbcLabelMajor);

		GridBagConstraints gbcTxtMajor = new GridBagConstraints();
		gbcTxtMajor.insets = new Insets(5, 5, 0, 5);
		gbcTxtMajor.gridx = 1;
		gbcTxtMajor.gridy = 3;
		tfMajor = new JTextField(15);
		formPanel.add(tfMajor, gbcTxtMajor);
		
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Modify");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnViewStudents = new JButton("Students");
        
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnViewStudents);
        buttonPanel.add(btnClear);
        
        GridBagConstraints gbcBtns = new GridBagConstraints();
        gbcBtns.gridx=0;
        gbcBtns.gridy=4;
        gbcBtns.gridwidth=4;
        formPanel.add(buttonPanel, gbcBtns);
		
        String[] columns = {"ID", "ClassNo", "Name", "Grade", "Major", "Student Count"};
        tableModel = new DefaultTableModel(columns,0){
        	@Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        classTable = new JTable(tableModel);
        classTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        classTable.getSelectionModel().addListSelectionListener(e->{
        	if(!e.getValueIsAdjusting()) { //Make sure the key or mouse action is finished
        		onTableRowSelected();
        	}
        });
        
        JScrollPane scrollPane = new JScrollPane(classTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Class List"));
        
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBorder(BorderFactory.createTitledBorder("Query"));
        tfSearch = new JTextField(15);
        btnSearch = new JButton("Search");
        JButton btnRefresh = new JButton("Refresh");
        
        searchPanel.add(new JLabel("Search"));
        searchPanel.add(tfSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnRefresh);
        
		add(formPanel, BorderLayout.NORTH);
		add(scrollPane, BorderLayout.CENTER);
		add(searchPanel, BorderLayout.SOUTH);
		
		btnAdd.addActionListener(e->addClass());
		btnUpdate.addActionListener(e->updateClass());
		btnDelete.addActionListener(e->deleteClass());
		btnClear.addActionListener(e->clearForm());
		btnSearch.addActionListener(e->searchClasses());
		btnRefresh.addActionListener(e->loadClassData());
		btnViewStudents.addActionListener(e->viewStudents());
	}

	private void viewStudents() {
		if(selectedId == -1) {
			JOptionPane.showMessageDialog(this, "Please select a class");
			return;
		}
		String className = (String)tableModel.getValueAt(classTable.getSelectedRow(),2);
		JTabbedPane parent = (JTabbedPane)getParent();
		StudentPanel studentPanel = (StudentPanel)parent.getComponentAt(1);
		if(selectedId!=-1) {
			studentPanel.showStudentsByClass(selectedId, className);
		}
		parent.setSelectedIndex(1);
	}

	private Object loadClassData() {
		tableModel.setRowCount(0);
		List<model.Class> classes = classDao.getAllClasses();
		for(model.Class c : classes) {
			int studentCount = classDao.getStudentCount(c.getId());
			tableModel.addRow(new Object[] {
					c.getId(),c.getClassNo(),c.getName(),c.getGrade(),c.getMajor(),studentCount
			});
		}
		
		return null;
	}

	private void clearForm() {
		tfClassNo.setText("");
		tfName.setText("");
		tfGrade.setText("");
		tfMajor.setText("");
		classTable.clearSelection();
		selectedId = -1;
		tfClassNo.setText("");
	}

	private void searchClasses() {
		String keyword = tfSearch.getText().trim();
		if(keyword.isEmpty()) {
			loadClassData();
			return;
		}
		
		tableModel.setRowCount(0);
		List<model.Class> classes = classDao.searchClasses(keyword);
		for(model.Class c:classes) {
			int studentCount = classDao.getStudentCount(c.getId());
			tableModel.addRow(new Object[] {
					c.getId(),c.getClassNo(),c.getName(),c.getGrade(),c.getMajor(),studentCount
			});
		}
		if(classes.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Cannot find any class");
		}
	}

	private void deleteClass() {
		if(selectedId==-1) {
			JOptionPane.showMessageDialog(this,"Please select the deleting class");
			return;
		}
		
		int studentCount = classDao.getStudentCount(selectedId);
		String message = studentCount>0?"The class still has "+studentCount+" students，all the students will be unassigned。\n Are you sure?":"";
		int confirm = JOptionPane.showConfirmDialog(this,  message, "确认删除", JOptionPane.YES_NO_OPTION);
		
		if(confirm==JOptionPane.YES_OPTION) {
			if(classDao.deleteClass(selectedId)) {
				JOptionPane.showMessageDialog(this, "Delete successfully");
				clearForm();
				loadClassData();
				selectedId=-1;
			}
			else {
				JOptionPane.showMessageDialog(this,"Deletion failed");
			}
		}
	}

	private void updateClass() {
		if(selectedId == -1) {
			JOptionPane.showMessageDialog(this, "Please select a modifying class");
			return;
		}
		
		String classNo = tfClassNo.getText().trim();
		String name = tfName.getText().trim();
		String grade = tfGrade.getText().trim();
		String major = tfMajor.getText().trim();
		
		if(classNo.isEmpty()||name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "ClassNo & Name are not allow to be empty");
			return;
		}
		
		model.Class clazz = new model.Class(classNo, name, grade, major);
		
		clazz.setId(selectedId);
        
        if (classDao.updateClass(clazz)) {
            JOptionPane.showMessageDialog(this, "modified sucessfully");
            clearForm();
            loadClassData();
            selectedId = -1;
        } else {
            JOptionPane.showMessageDialog(this, "modification failed");
        }
	}

	private void addClass() {
		String classNo = tfClassNo.getText().trim();
		String name = tfName.getText().trim();
		String grade = tfGrade.getText().trim();
		String major = tfMajor.getText().trim();
		
		if(classNo.isEmpty()||name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "ClassNo & Name are not allow to be empty");
			return;
		}
		
		model.Class clazz = new model.Class(classNo, name, grade, major);
		if(classDao.addClass(clazz)) {
			JOptionPane.showMessageDialog(this, "inserted sucessfully");
			clearForm();
			loadClassData();
		}else {
			JOptionPane.showMessageDialog(this, "insertion failed, maybe there is a same classNo");
		}
	}

	private void onTableRowSelected() {
		int selectedRow = classTable.getSelectedRow();
		if(selectedRow>=0) {
			selectedId = (int)tableModel.getValueAt(selectedRow, 0);
			tfClassNo.setText((String)tableModel.getValueAt(selectedRow, 1));
			tfName.setText((String)tableModel.getValueAt(selectedRow, 2));
			tfGrade.setText((String)tableModel.getValueAt(selectedRow, 3));
			tfMajor.setText((String)tableModel.getValueAt(selectedRow, 4));
		}
	}
}