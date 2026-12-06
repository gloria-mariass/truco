package br.frazao.dominio.elementos;

public enum Naipe implements CaracteristicaCarta<Naipe> {

	COPAS("Copas", 2, '\u2665', "RED"), ESPADAS("Espadas", 3, '\u2660', "BLACK"), OUROS("Ouros", 4, '\u2666', "RED"), PAUS("Paus", 1, '\u2663', "BLACK");

	//@ public invariant descricao != null && ordem > 0 && simbolo != null && cor != null;
	//@ public initially descricao != null && ordem > 0 && simbolo != null && cor != null;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Naipe[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Naipe.class);
	}

	/*@ spec_public @*/ private String cor;

	/*@ spec_public @*/ private String descricao;

	/*@ spec_public @*/ private int ordem;

	/*@ spec_public @*/ private Character simbolo;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0 && simbolo != null && cor != null;
	  @ assignable this.descricao, this.ordem, this.simbolo, this.cor;
	  @ ensures this.descricao == descricao && this.ordem == ordem
	  @      && this.simbolo == simbolo && this.cor == cor;
	  @*/
	private Naipe(String descricao, int ordem, Character simbolo, String cor) {
		this.descricao = descricao;
		this.ordem = ordem;
		this.simbolo = simbolo;
		this.cor = cor;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == cor;
	  @*/
	/*@ pure @*/
	public String getCor() {
		return cor;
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

	/**
	 * @deprecated use {@code naipe.getAntes()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	/*@ public normal_behavior
	  @ requires naipe != null;
	  @ assignable \nothing;
	  @ ensures \result == naipe.getAntes();
	  @*/
	public Naipe getNaipeAntes(Naipe naipe) {
		return naipe.getAntes();
	}

	/**
	 * @deprecated use {@code naipe.getDepois()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	/*@ public normal_behavior
	  @ requires naipe != null;
	  @ assignable \nothing;
	  @ ensures \result == naipe.getDepois();
	  @*/
	public Naipe getNaipeDepois(Naipe naipe) {
		return naipe.getDepois();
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

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == simbolo;
	  @*/
	/*@ pure @*/
	public Character getSimbolo() {
		return simbolo;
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
