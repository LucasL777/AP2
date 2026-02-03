package model;

public class LIVRE {
	private int id;
	private String isbn;
	private String titre;
	private String prix;
	private ADHERENT adherent; 
	private AUTEUR auteur;
	
	public LIVRE(int id, String isbn, String titre, String prix, ADHERENT adherent, AUTEUR auteur) {
		this.isbn = isbn;
		this.titre = titre;
		this.prix = prix;
		this.adherent = adherent;
		this.auteur = auteur;
	}
	
	public int getId() {
		return id;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getPrix() {
		return prix;
	}

	public void setPrix(String prix) {
		this.prix = prix;
	}

	public ADHERENT getAdherent() {
		return adherent;
	}

	public void setAdherent(ADHERENT adherent) {
		this.adherent = adherent;
	}

	public AUTEUR getAuteur() {
		return auteur;
	}

	public void setAuteur(AUTEUR auteur) {
		this.auteur = auteur;
	}

}
