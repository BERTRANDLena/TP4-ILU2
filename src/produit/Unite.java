package produit;

public enum Unite {

	GRAMME("g"), KILOGRAMME("kg"), LITRE("l"), CENTILITRE("cl"), MILILITRE("ml"), PIECE("piece");

	private final String symbole;

	private Unite(String symbole) {
		this.symbole = symbole;
	}

	public String getSymbole() {
		return symbole;
	}

}
