package view;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;

public class View_error {

	private JFrame frame;


	/**
	 * Initialize the contents of the frame.
	 */
	public View_error() {
		frame = new JFrame();
		frame.getContentPane().setBackground(new Color(75, 75, 75));
		frame.setVisible(true);
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblErreur = new JLabel("Erreur");
		lblErreur.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblErreur.setBounds(173, 104, 71, 46);
		lblErreur.setForeground(Color.RED);
		frame.getContentPane().add(lblErreur);
	}
}
