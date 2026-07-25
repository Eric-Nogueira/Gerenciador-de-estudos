package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class MainScreen {

	private JFrame frame;
	private JPanel mainpanel;
	private JPanel sidebar;
	private JPanel core;
	private JButton gerar;
	private JButton tabela;
	private JButton atrasos;
	private JLabel mainlabel;
	private JLabel description;
	
	public MainScreen() {
		initialize();
	}
	
	public void initialize() {
		frame = new JFrame();
		frame.setSize(600, 400);
		frame.setTitle("Gerenciador de Estudos");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setBackground(Color.darkGray);
		frame.setLocationRelativeTo(null);
		
		mainpanel = new JPanel();
		mainpanel.setLayout(new BorderLayout());
		
		sidebar = krtSidebar();
		
		gerar = krtBtn("Gerar");
		
		sidebar.add(gerar);
		sidebar.add(Box.createVerticalStrut(25));
		
		tabela = krtBtn("Tabela");
		
		sidebar.add(tabela);
		sidebar.add(Box.createVerticalStrut(25));
		
		atrasos = krtBtn("Atrasos");
		
		sidebar.add(atrasos);
		sidebar.add(Box.createVerticalStrut(25));
		
		core = krtCore();

		frame.add(mainpanel); 
		
		mainpanel.add(sidebar, BorderLayout.WEST); 
		mainpanel.add(core, BorderLayout.CENTER);
	}
	
	public void show() {
		frame.setVisible(true);
	}
	
	public JPanel krtSidebar() {

		sidebar = new JPanel();
		sidebar.setBackground(Color.BLACK);
		sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
		sidebar.setPreferredSize(new Dimension(200, 400));
		sidebar.setBorder(new EmptyBorder(200, 10, 10, 10));
		
		return sidebar;
	}
	
	public JButton krtBtn(String btnName) {
		JButton btn = new JButton(btnName);
		btn.setFont(new Font("Arial", Font.BOLD, 16));
		btn.setBackground(null);
		btn.setForeground(Color.WHITE);
		btn.setBorder(null);
		btn.setFocusPainted(false);
		
		return btn;
	}
	
	public JPanel krtCore() {
		core = new JPanel();
		core.setLayout(new BoxLayout(core, BoxLayout.Y_AXIS));
		core.setBackground(Color.darkGray);
		core.setBorder(new EmptyBorder(250, 50, 10, 10));
		
		mainlabel = new JLabel("Gerenciador de estudos - ENEM");
		mainlabel.setForeground(Color.WHITE);
		mainlabel.setFont(new Font("Arial", Font.BOLD, 36));
		
		core.add(mainlabel);
		
		sidebar.add(Box.createVerticalStrut(25));
		
		description = new JLabel("Gerencie os seus estudos para o ENEM");
		description.setForeground(Color.WHITE);
		description.setFont(new Font("Arial", Font.BOLD, 24));
		
		core.add(description);
		
		return core;
	}

}