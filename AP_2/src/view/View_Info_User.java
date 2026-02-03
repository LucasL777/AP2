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

import javax.swing.JButton;
import javax.swing.JTextField;

public class View_Info_User extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Create the frame.
	 */
	public View_Info_User() throws ClassNotFoundException, SQLException {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setBounds(100, 100, 707, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(50,50,50));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNom = new JLabel("Nom : ");
		lblNom.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNom.setBounds(67, 194, 118, 48);
		lblNom.setForeground(Color.WHITE);
		contentPane.add(lblNom);
		
		JLabel lblPrenom = new JLabel("Prénom : ");
		lblPrenom.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPrenom.setBounds(373, 194, 118, 48);
		lblPrenom.setForeground(Color.WHITE);
		contentPane.add(lblPrenom);
		
		JLabel lblNbLivreEmprunt = new JLabel("Nb livre emprunté :  ");
		lblNbLivreEmprunt.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNbLivreEmprunt.setBounds(67, 277, 188, 48);
		lblNbLivreEmprunt.setForeground(Color.WHITE);
		contentPane.add(lblNbLivreEmprunt);
		
		JButton btnMenu = new JButton("Menu");
		btnMenu.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnMenu.setBounds(537, 10, 146, 48);
		btnMenu.setForeground(new Color(50,50,50));
		btnMenu.setOpaque(true);
		btnMenu.setBorderPainted(false);
		btnMenu.setBackground(new Color(150, 150, 150));
		btnMenu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				setVisible(false);
				try {
					View_Accueil frame = new View_Accueil();
				} catch (ClassNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		});
		contentPane.add(btnMenu);
		
		JLabel lblNom1 = new JLabel("");
		lblNom1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNom1.setBounds(132, 200, 279, 37);
		lblNom1.setForeground(Color.WHITE);
		contentPane.add(lblNom1);
		
		JLabel lblPrenom1 = new JLabel("");
		lblPrenom1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblPrenom1.setBounds(464, 200, 279, 37);
		lblPrenom1.setForeground(Color.WHITE);
		contentPane.add(lblPrenom1);
		
		JLabel lblNB = new JLabel("");
		lblNB.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNB.setBounds(265, 283, 87, 37);
		lblNB.setForeground(Color.WHITE);
		contentPane.add(lblNB);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 20));
		textField.setBounds(69, 53, 322, 48);
		textField.setOpaque(true);
		textField.setBorder(null);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNAdherent = new JLabel("N°Adhérent");
		lblNAdherent.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNAdherent.setBounds(67, 10, 146, 33);
		lblNAdherent.setForeground(Color.WHITE);
		contentPane.add(lblNAdherent);
		
		JButton btnRechercher = new JButton("Rechercher");
		btnRechercher.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnRechercher.setBounds(156, 111, 146, 33);
		btnRechercher.setForeground(new Color(50,50,50));
		btnRechercher.setOpaque(true);
		btnRechercher.setBorderPainted(false);
		btnRechercher.setBackground(new Color(150, 150, 150));
		btnRechercher.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				String num = textField.getText();
				int i = 0;
				int taille = mainMVC.getM().getListAdherent().size(); 				
				while(i<=taille-1) {
					if(mainMVC.getM().getListAdherent().get(i).getNum().equals(num)) {
						lblNom1.setText(mainMVC.getM().getListAdherent().get(i).getNom());
						lblPrenom1.setText(mainMVC.getM().getListAdherent().get(i).getPrenom());
						int nombre = mainMVC.getM().getListAdherent().get(i).getEmprunts().size();
						lblNB.setText(Integer.toString(nombre));

					}
					i=i+1;
				}
			}
		});
		contentPane.add(btnRechercher);
	}

	
}
