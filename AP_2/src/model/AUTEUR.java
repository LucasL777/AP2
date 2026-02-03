package model;

import java.sql.Date;

public class AUTEUR {
	private int num;
	private String nom;
	private String prenom;
	private Date date_N;
	private String description;
	
	public AUTEUR(int num, String nom, String prenom, Date date_N, String description ) {
		this.num = num;
		this.nom = nom;
		this.prenom = prenom;
		this.date_N = date_N;
		this.description = description;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public Date getDate_N() {
		return date_N;
	}

	public void setDate_N(Date date_N) {
		this.date_N = date_N;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
