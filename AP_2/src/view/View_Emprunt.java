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

public class View_Emprunt extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldAdherent;
	private JTextField textFieldCodeISBN;
	private JButton btnMenu;

	/**
	 * Create the frame.
	 * @throws SQLException 
	 * @throws ClassNotFoundException 
	 */
	public View_Emprunt(){
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setBounds(100, 100, 707, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(50,50,50));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNAdherent = new JLabel("N° Adhérent");
		lblNAdherent.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNAdherent.setBounds(280, 10, 120, 52);
		lblNAdherent.setForeground(Color.WHITE);
		contentPane.add(lblNAdherent);
		
		textFieldAdherent = new JTextField();
		textFieldAdherent.setFont(new Font("Tahoma", Font.PLAIN, 20));
		textFieldAdherent.setBounds(192, 72, 283, 52);
		textFieldAdherent.setOpaque(true);
		textFieldAdherent.setBorder(null);
		contentPane.add(textFieldAdherent);
		textFieldAdherent.setColumns(10);
		
		JLabel lblCodeIsbn = new JLabel("Code ISBN");
		lblCodeIsbn.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblCodeIsbn.setBounds(280, 162, 120, 52);
		lblCodeIsbn.setForeground(Color.WHITE);
		contentPane.add(lblCodeIsbn);
		
		textFieldCodeISBN = new JTextField();
		textFieldCodeISBN.setFont(new Font("Tahoma", Font.PLAIN, 20));
		textFieldCodeISBN.setColumns(10);
		textFieldCodeISBN.setBounds(192, 224, 283, 52);
		textFieldCodeISBN.setOpaque(true);
		textFieldCodeISBN.setBorder(null);
		contentPane.add(textFieldCodeISBN);
		
		JButton btnValider = new JButton("Emprunter");
		btnValider.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnValider.setBounds(264, 323, 136, 51);
		btnValider.setBackground(new Color(150,150,150));
		btnValider.setOpaque(true);
		btnValider.setBorderPainted(false);
		btnValider.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					String num = textFieldAdherent.getText();
					String isbn = textFieldCodeISBN.getText();
					String popup = mainMVC.getM().emprunter_livre(num, isbn);
					setVisible(false);
					View_Emprunt frame2 = new View_Emprunt();
					View_valide frame = new View_valide(popup);
				}catch(Exception e) {
					View_error frame = new View_error();
				}
				
			}
		});
		contentPane.add(btnValider);
		
		JButton btnMenu = new JButton("Menu");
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
