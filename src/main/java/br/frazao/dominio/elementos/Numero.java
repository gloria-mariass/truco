package br.frazao.dominio.elementos;

public enum Numero implements CaracteristicaCarta<Numero> {

	AS("Ás", 1), CINCO("Cinco", 5), DAMA("Dama", 12), DEZ("Dez", 10), DOIS("Dois", 2), NOVE("Nove", 9), OITO("Oito", 8), QUATRO("Quatro", 4), REIS("Reis", 13), SEIS("Seis", 6), SETE("Sete", 7), TRES("Três", 3), VALETE("Valete", 11);

	//@ public invariant descricao != null && 0 < ordem && ordem <= 13;
	//@ public initially descricao != null && 0 < ordem && ordem <= 13;
	//@ public represents posicao = ordem;
	//@ public represents modelString = descricao.chars;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Numero[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(values());
	}

	/*@ spec_public @*/ private String descricao; //@ in modelString;

	/*@ spec_public @*/ private int ordem; //@ in posicao;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0;
	  @ assignable \nothing;
	  @ ensures this.descricao == descricao && this.ordem == ordem;
	  @*/
	private Numero(String descricao, int ordem) {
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

	/**
	 * @deprecated use {@code numero.getAntes()} (vem de {@link Sequencial}).
	 */
	/*@ public normal_behavior
	  @ requires numero != null;
	  @ assignable \nothing;
	  @ ensures \result == numero.getAntes();
	  @*/
	@Deprecated
	public Numero getNumeroAntes(Numero numero) {
		return numero.getAntes();
	}

	/**
	 * @deprecated use {@code numero.getDepois()} (vem de {@link Sequencial}).
	 */
	/*@ public normal_behavior
	  @ requires numero != null;
	  @ assignable \nothing;
	  @ ensures \result == numero.getDepois();
	  @*/
	@Deprecated
	public Numero getNumeroDepois(Numero numero) {
		return numero.getDepois();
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
