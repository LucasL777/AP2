package view;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.mainMVC;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Font;

public class View_Accueil extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Create the frame.
	 * @throws SQLException 
	 * @throws ClassNotFoundException 
	 */
	public View_Accueil() throws ClassNotFoundException, SQLException {
		mainMVC.getM().getall();
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 707, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(50, 50, 50));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnEmprunter = new JButton("Emprunter");
		btnEmprunter.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnEmprunter.setBounds(408, 71, 171, 83);
		btnEmprunter.setBackground(new Color(39, 174, 96));
		btnEmprunter.setForeground(Color.WHITE);
		btnEmprunter.setOpaque(true);
		btnEmprunter.setBorderPainted(false);
		btnEmprunter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				View_Emprunt frame = new View_Emprunt();
			}
		});
		contentPane.add(btnEmprunter);
		
		JButton btnRestituer = new JButton("Restituer");
		btnRestituer.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnRestituer.setBounds(408, 210, 171, 83);
		btnRestituer.setBackground(new Color(230, 126, 34));
		btnRestituer.setForeground(Color.WHITE);
		btnRestituer.setOpaque(true);
		btnRestituer.setBorderPainted(false);
		btnRestituer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				View_Restituer frame = new View_Restituer();
			}
		});
		contentPane.add(btnRestituer);
		
		JButton btnInformations = new JButton("Informations");
		btnInformations.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnInformations.setBounds(97, 71, 171, 83);
		btnInformations.setBackground(new Color(74, 144, 226));
		btnInformations.setForeground(Color.WHITE);
		btnInformations.setOpaque(true);
		btnInformations.setBorderPainted(false);
		btnInformations.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				try {
					View_Info_User frame = new View_Info_User();
				} catch (ClassNotFoundException | SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		contentPane.add(btnInformations);
		
		JButton btnCatalogue = new JButton("Catalogue");
		btnCatalogue.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnCatalogue.setBounds(97, 210, 171, 83);
		btnCatalogue.setBackground(new Color(74, 144, 226));
		btnCatalogue.setForeground(Color.WHITE);
		btnCatalogue.setOpaque(true);
		btnCatalogue.setBorderPainted(false);
		btnCatalogue.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				View_Catalogue frame = new View_Catalogue();
			}
		});
		contentPane.add(btnCatalogue);
		
	}
	
}
