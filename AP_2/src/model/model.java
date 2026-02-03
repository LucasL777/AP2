package model;

import java.sql.Connection;

import java.sql.Date;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import controller.mainMVC;
import view.View_valide;

public class model {
	private ArrayList<LIVRE> ListLivre;
	private ArrayList<ADHERENT> ListAdherent;
	private ArrayList<AUTEUR> ListAuteur;
	private String BDD ="ap2";
	private String url = "jdbc:mysql://localhost:3360/"+BDD;
	private String user = "root";
	private String passwd = "";
	private Connection conn ;
	
	
	public ArrayList<LIVRE> getListLivre() {
		return ListLivre;
	}
	public void setListLivre(ArrayList<LIVRE> listLivre) {
		ListLivre = listLivre;
	}
	public ArrayList<ADHERENT> getListAdherent() {
		return ListAdherent;
	}
	public void setListAdherent(ArrayList<ADHERENT> listAdherent) {
		ListAdherent = listAdherent;
	}
	public ArrayList<AUTEUR> getListAuteur() {
		return ListAuteur;
	}
	public void setListAuteur(ArrayList<AUTEUR> listAuteur) {
		ListAuteur = listAuteur;
	}
	
	public model() throws SQLException, ClassNotFoundException {
		super();
		ListLivre = new ArrayList<LIVRE>();
		ListAdherent = new ArrayList<ADHERENT>();
		ListAuteur = new ArrayList<AUTEUR>();
		Class.forName("com.mysql.cj.jdbc.Driver");
		conn = DriverManager.getConnection(url, user, passwd);
		
	}
	
	public void getall() throws SQLException, ClassNotFoundException {
		// TODO Auto-generated method stub
		ListAdherent.clear();
		ListAuteur.clear();
		ListLivre.clear();
				
		ResultSet resultat, resultat2, resultat3;
		String requete_auteur = "Select * from ap2_auteur ;";
		String requete_livre = "SELECT ap2_livre.*, ap2_auteur.* from ap2_livre left join ap2_auteur on ap2_auteur.num = ap2_livre.auteur ;";
		String requete_adherent = "Select num, nom, prenom, email from ap2_adherent ;";
		Statement stmt = conn.createStatement();
		Statement stmt2 = conn.createStatement();
		Statement stmt3 = conn.createStatement();
		resultat = stmt.executeQuery(requete_auteur);
		resultat2 = stmt2.executeQuery(requete_livre);		
		resultat3 = stmt3.executeQuery(requete_adherent);
		while(resultat.next()) {
			ListAuteur.add(new AUTEUR(resultat.getInt(1),resultat.getString(2),resultat.getString(3),resultat.getDate(4),resultat.getString(5)));
		}
		
		
		while(resultat3.next()) {
			ListAdherent.add(new ADHERENT(resultat3.getString(1),resultat3.getString(2),resultat3.getString(3),resultat3.getString(4), new ArrayList<LIVRE>()));
		}

		while(resultat2.next()) {
			LIVRE livre = new LIVRE(resultat2.getInt(1), resultat2.getString(2),resultat2.getString(3),resultat2.getString(4),null, new AUTEUR(resultat2.getInt(7),resultat2.getString(8), resultat2.getString(9), resultat2.getDate(10), resultat2.getString(11)));
			if(resultat2.getString(5)!=null) {
				ADHERENT ad = findAdherent(resultat2.getString(5));
				livre.setAdherent(ad);
				ad.getEmprunts().add(livre);
			}
			ListLivre.add(livre);
		}
		

	}
	// parcours les adherents pour trouver le bon adherent
	public ADHERENT findAdherent(String num) {
		for(ADHERENT a : ListAdherent) {
			if(a.getNum().equals(num)) {
				return a;
			}
		}
		return null;
	}
	
	public String emprunter_livre(String num_adh, String isbn) {
		String popup = "";
		try {
			for(LIVRE l : ListLivre) {
				if(l.getIsbn().equals(isbn) && l.getAdherent() == null) {
					String requete = "Update ap2_livre set adherent = " + num_adh +" where isbn = " + isbn +";";
					Statement stmt = conn.createStatement();
					int maj = stmt.executeUpdate(requete);
					popup = "Livre emprunté avec succès";
				}else if(l.getIsbn().equals(isbn) && l.getAdherent() != null) {
					popup = "Livre non disponible à l'emprunt";
				}
			}						
		}catch (SQLException e){
			e.printStackTrace();
		}
		return popup;	
	}
	
	public String restituer_livre(String isbn) {
		String popup = "";
		try {
			for(LIVRE l : ListLivre) {
				if(l.getIsbn().equals(isbn)) {
					String requete = "Update ap2_livre set adherent = null where isbn = " + isbn +";";
					Statement stmt = conn.createStatement();
					int maj = stmt.executeUpdate(requete);
					popup = "Livre restitué avec succès";
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return popup;
	}

}
