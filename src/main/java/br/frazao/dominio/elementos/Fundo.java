package br.frazao.dominio.elementos;

public enum Fundo implements CaracteristicaCarta<Fundo> {

	PRETO("Preto", 1), VERMELHO("Vermelho", 2);

	public static Fundo[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Fundo.class);
	}

	private String descricao;

	private int ordem;

	private Fundo(String descricao, int ordem) {
		this.descricao = descricao;
		this.ordem = ordem;
	}

	@Override
	public String getDescricao() {
		return descricao;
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
