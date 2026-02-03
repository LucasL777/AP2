package view;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.mainMVC;

import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JTextField;
import javax.swing.JButton;

public class View_Restituer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField isbn_field;
	private JButton btnMenu;

	
	/**
	 * Create the frame.
	 */
	public View_Restituer() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setBounds(100, 100, 707, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(50,50,50));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel code_isbn = new JLabel("Code ISBN");
		code_isbn.setFont(new Font("Tahoma", Font.PLAIN, 20));
		code_isbn.setBounds(273, 42, 102, 58);
		code_isbn.setForeground(Color.WHITE);
		contentPane.add(code_isbn);
		
		isbn_field = new JTextField();
		isbn_field.setFont(new Font("Tahoma", Font.PLAIN, 20));
		isbn_field.setBounds(180, 110, 304, 50);
		isbn_field.setOpaque(true);
		isbn_field.setBorder(null);
		contentPane.add(isbn_field);
		isbn_field.setColumns(10);
		
		JButton btnValider = new JButton("Restituer");
		btnValider.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnValider.setBounds(240, 252, 177, 58);
		btnValider.setOpaque(true);
		btnValider.setBorderPainted(false);
		btnValider.setBackground(new Color(150,150,150));
		btnValider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String isbn = isbn_field.getText();
					String popup = mainMVC.getM().restituer_livre(isbn);
					setVisible(false);
					View_Emprunt frame2 = new View_Emprunt();
					View_valide frame = new View_valide(popup);
				}catch (Exception e2) {
					View_error frame = new View_error();
				}
				
			}
			
		});
		contentPane.add(btnValider);
		
		btnMenu = new JButton("Menu");
		btnMenu.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnMenu.setBounds(553, 10, 130, 52);
		btnMenu.setBackground(new Color(150,150,150));
		btnMenu.setOpaque(true);
		btnMenu.setBorderPainted(false);
		btnMenu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				try {
					View_Accueil frame = new View_Accueil();
				} catch (ClassNotFoundException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		contentPane.add(btnMenu);
	}
	
	public JButton getbtnMenu() {
		return btnMenu;
	}
}
