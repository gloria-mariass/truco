package br.frazao.dominio.elementos;

public enum Fundo implements CaracteristicaCarta<Fundo> {

	PRETO("Preto", 1), VERMELHO("Vermelho", 2);

	//@ public invariant descricao != null && ordem > 0;
	//@ public initially descricao != null && ordem > 0;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Fundo[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Fundo.class);
	}

	/*@ spec_public @*/ private String descricao;

	/*@ spec_public @*/ private int ordem;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0;
	  @ assignable this.descricao, this.ordem;
	  @ ensures this.descricao == descricao && this.ordem == ordem;
	  @*/
	private Fundo(String descricao, int ordem) {
		this.descricao = descricao;
		this.ordem = ordem;
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == descricao;
	  @*/
	/*@ pure @*/
	public String getDescricao() {
		return descricao;
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == ordem;
	  @*/
	/*@ pure @*/
	public int getOrdem() {
		return ordem;
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public String toString() {
		return getDescricao();
	}

}
