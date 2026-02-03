package controller;
import java.awt.Event;
import model.model;
import java.awt.EventQueue;
import java.sql.SQLException;

import view.View_Accueil;
import view.View_Emprunt;
import view.View_Restituer;
import view.View_Info_User;
import view.View_Catalogue;

public class mainMVC {
	private static model m;
	public static model getM() {
		return m;
	}
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		m = new model();
		View_Accueil frame1 = new View_Accueil();
		
	}

}
