package view;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;

public class View_valide {

	private JFrame frame;

	/**
	 * Initialize the contents of the frame.
	 */

	public View_valide(String popup) {
		frame = new JFrame();
		frame.setVisible(true);
		frame.setBounds(200, 200, 450, 300);
		frame.getContentPane().setLayout(null);
		frame.getContentPane().setBackground(new Color(50,50,50));
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		JLabel lblNewLabel = new JLabel(popup);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(58, 112, 309, 44);
		if(popup=="Livre non disponible à l'emprunt") {
			lblNewLabel.setForeground(Color.RED);
		}else {
			lblNewLabel.setForeground(Color.GREEN);
		}
		frame.getContentPane().add(lblNewLabel);
		
	}

}
