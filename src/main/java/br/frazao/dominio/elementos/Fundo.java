package br.frazao.dominio.elementos;

public enum Fundo implements CaracteristicaCarta<Fundo> {

	PRETO("Preto", 1), VERMELHO("Vermelho", 2);

	//@ public invariant descricao != null && ordem > 0;
	//@ public initially descricao != null && ordem > 0;
	//@ public represents posicao = ordem;
	//@ public represents modelString = descricao.chars;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Fundo[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(values());
	}

	/*@ spec_public @*/ private String descricao; //@ in modelString;

	/*@ spec_public @*/ private int ordem; //@ in posicao;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0;
	  @ assignable \nothing;
	  @ ensures this.descricao == descricao && this.ordem == ordem;
	  @*/
	private Fundo(String descricao, int ordem) {
		this.descricao = descricao;
		this.ordem = ordem;
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == descricao;
	  @*/
	@Override
	public /*@ pure @*/ String getDescricao() {
		return descricao;
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == ordem;
	  @*/
	@Override
	public /*@ pure @*/ int getOrdem() {
		return ordem;
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	@Override
	public String toString() {
		return getDescricao();
	}

}
