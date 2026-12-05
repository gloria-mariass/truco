package br.frazao.dominio.elementos;

public enum Naipe implements CaracteristicaCarta<Naipe> {

	COPAS("Copas", 2, '\u2665', "RED"), ESPADAS("Espadas", 3, '\u2660', "BLACK"), OUROS("Ouros", 4, '\u2666', "RED"), PAUS("Paus", 1, '\u2663', "BLACK");

	public static Naipe[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Naipe.class);
	}

	private String cor;

	private String descricao;

	private int ordem;

	private Character simbolo;

	private Naipe(String descricao, int ordem, Character simbolo, String cor) {
		this.descricao = descricao;
		this.ordem = ordem;
		this.simbolo = simbolo;
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	@Override
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @deprecated use {@code naipe.getAntes()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	public Naipe getNaipeAntes(Naipe naipe) {
		return naipe.getAntes();
	}

	/**
	 * @deprecated use {@code naipe.getDepois()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	public Naipe getNaipeDepois(Naipe naipe) {
		return naipe.getDepois();
	}

	@Override
	public int getOrdem() {
		return ordem;
	}

	public Character getSimbolo() {
		return simbolo;
	}

	@Override
	public String toString() {
		return getDescricao();
	}
}
