package br.frazao.dominio.elementos;

public enum Numero implements CaracteristicaCarta<Numero> {

	AS("Ás", 1), CINCO("Cinco", 5), DAMA("Dama", 12), DEZ("Dez", 10), DOIS("Dois", 2), NOVE("Nove", 9), OITO("Oito", 8), QUATRO("Quatro", 4), REIS("Reis", 13), SEIS("Seis", 6), SETE("Sete", 7), TRES("Três", 3), VALETE("Valete", 11);

	public static Numero[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Numero.class);
	}

	private String descricao;

	private int ordem;

	private Numero(String descricao, int ordem) {
		this.descricao = descricao;
		this.ordem = ordem;
	}

	@Override
	public String getDescricao() {
		return descricao;
	}

	/**
	 * @deprecated use {@code numero.getAntes()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	public Numero getNumeroAntes(Numero numero) {
		return numero.getAntes();
	}

	/**
	 * @deprecated use {@code numero.getDepois()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	public Numero getNumeroDepois(Numero numero) {
		return numero.getDepois();
	}

	@Override
	public int getOrdem() {
		return ordem;
	}

	@Override
	public String toString() {
		return getDescricao();
	}

}
