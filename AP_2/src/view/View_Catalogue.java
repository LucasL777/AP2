package view;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.mainMVC;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import javax.swing.JLabel;

public class View_Catalogue extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnMenu;
	private JLabel lblListLivre2;
	/**
	 * @wbp.nonvisual location=63,544
	 */
	private final JLabel label = new JLabel("New label");

	/**
	 * Create the frame.
	 */
	public View_Catalogue() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		setBounds(100, 100, 707, 432);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(50,50,50));

		setContentPane(contentPane);
		
		btnMenu = new JButton("Menu");
		btnMenu.setBounds(553, 10, 130, 52);
		btnMenu.setFont(new Font("Tahoma", Font.PLAIN, 20));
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
		contentPane.setLayout(null);
		contentPane.add(btnMenu);
		
		JLabel lblListLivre = new JLabel();
		lblListLivre.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblListLivre.setBounds(31, 34, 207, 351);
		lblListLivre.setForeground(Color.WHITE);
		contentPane.add(lblListLivre);
		
		JLabel lblListLivre2 = new JLabel();
		lblListLivre2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblListLivre2.setBounds(287, 34, 207, 351);
		lblListLivre2.setForeground(Color.WHITE);
		contentPane.add(lblListLivre2);
		
		StringBuilder value = new StringBuilder("<html>");
		StringBuilder value2 = new StringBuilder("<html>");
		value.append("Livres disponibles :").append("<br><br>");
		value2.append("Livres indisponibles :").append("<br><br>");
		int k = mainMVC.getM().getListLivre().size();
		for(int i = 0; i<k; i++) {
			if(mainMVC.getM().getListLivre().get(i).getAdherent()==null) {
				value.append(mainMVC.getM().getListLivre().get(i).getTitre()).append("<br>");
			}else {
				value2.append(mainMVC.getM().getListLivre().get(i).getTitre()).append("<br>");
			}	
		}
		value.append("<html>");
		value2.append("<html>");
		lblListLivre.setText(value.toString());
		lblListLivre2.setText(value2.toString());
				
	}
	
	public JButton getbtnMenu() {
		return btnMenu;
	}
}
