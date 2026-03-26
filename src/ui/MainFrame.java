package ui;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import java.awt.Font;
import java.awt.Dimension;

public class MainFrame extends JFrame {

	private JPanel contentPane;
	private JTabbedPane tabbedPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrame() {
		setSize(new Dimension(700, 600));
		// 创建选项卡面板
		tabbedPane = new JTabbedPane();

		// 添加班级管理面板
		ClassPanel classPanel = new ClassPanel();
		StudentPanel studentPanel = new StudentPanel();
		tabbedPane.addTab("Class", classPanel);
		tabbedPane.addTab("Students", studentPanel);

		// 添加到主窗口
		getContentPane().add(tabbedPane, BorderLayout.CENTER);
	}

}
