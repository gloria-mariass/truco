package br.frazao.dominio.elementos;

public enum Naipe implements CaracteristicaCarta<Naipe> {

	COPAS("Copas", 2, '\u2665', "RED"), ESPADAS("Espadas", 3, '\u2660', "BLACK"), OUROS("Ouros", 4, '\u2666', "RED"), PAUS("Paus", 1, '\u2663', "BLACK");

	//@ public invariant descricao != null && 0 < ordem && ordem <= 4 && cor != null;
	//@ public initially descricao != null && 0 < ordem && ordem <= 4 && cor != null;
	//@ public represents posicao = ordem;
	//@ public represents modelString = descricao.chars;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Naipe[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(values());
	}

	/*@ spec_public @*/ private String cor;

	/*@ spec_public @*/ private String descricao; //@ in modelString;

	/*@ spec_public @*/ private int ordem; //@ in posicao;

	/*@ spec_public @*/ private char simbolo;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0 && cor != null;
	  @ assignable \nothing;
	  @ ensures this.descricao == descricao && this.ordem == ordem
	  @      && this.simbolo == simbolo && this.cor == cor;
	  @*/
	private Naipe(String descricao, int ordem, char simbolo, String cor) {
		this.descricao = descricao;
		this.ordem = ordem;
		this.simbolo = simbolo;
		this.cor = cor;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == cor;
	  @*/
	public /*@ pure @*/ String getCor() {
		return cor;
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

	/**
	 * @deprecated use {@code naipe.getAntes()} (vem de {@link Sequencial}).
	 */
	/*@ public normal_behavior
	  @ requires naipe != null;
	  @ assignable \nothing;
	  @ ensures \result == naipe.getAntes();
	  @*/
	@Deprecated
	public Naipe getNaipeAntes(Naipe naipe) {
		return naipe.getAntes();
	}

	/**
	 * @deprecated use {@code naipe.getDepois()} (vem de {@link Sequencial}).
	 */
	/*@ public normal_behavior
	  @ requires naipe != null;
	  @ assignable \nothing;
	  @ ensures \result == naipe.getDepois();
	  @*/
	@Deprecated
	public Naipe getNaipeDepois(Naipe naipe) {
		return naipe.getDepois();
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

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == simbolo;
	  @*/
	public /*@ pure @*/ char getSimbolo() {
		return simbolo;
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
