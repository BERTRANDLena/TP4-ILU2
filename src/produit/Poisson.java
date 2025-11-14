package produit;

public class Poisson extends Produit {
	private String date;

	private Poisson(String date) {
		super("poisson", Unite.PIECE);
		this.date = date;
	}

	@Override
	public String decrireProduit(Produit produit) {
		return produit.getNom() + " pêchés " + date;
	}

}
