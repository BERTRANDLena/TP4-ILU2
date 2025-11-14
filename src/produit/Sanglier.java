package produit;

public class Sanglier extends Produit {
	private int poids;
	private String chasseur;

	private Sanglier(int poids, String chasseur) {
		super("sanglier", Unite.KILOGRAMME);
		this.poids = poids;
		this.chasseur = chasseur;
	}

	@Override
	public String decrireProduit(Produit produit) {
		return produit.getNom() + " de " + poids + Unite.KILOGRAMME + " chassé par " + chasseur;
	}

}
