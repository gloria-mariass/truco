package br.frazao.dominio.elementos;

public enum Numero implements CaracteristicaCarta<Numero> {

	AS("Ás", 1), CINCO("Cinco", 5), DAMA("Dama", 12), DEZ("Dez", 10), DOIS("Dois", 2), NOVE("Nove", 9), OITO("Oito", 8), QUATRO("Quatro", 4), REIS("Reis", 13), SEIS("Seis", 6), SETE("Sete", 7), TRES("Três", 3), VALETE("Valete", 11);

	//@ public invariant descricao != null && ordem > 0;
	//@ public initially descricao != null && ordem > 0;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == values().length;
	  @*/
	public static Numero[] valoresOrdenados() {
		return CaracteristicaCarta.valoresOrdenados(Numero.class);
	}

	/*@ spec_public @*/ private String descricao;

	/*@ spec_public @*/ private int ordem;

	/*@ private normal_behavior
	  @ requires descricao != null && ordem > 0;
	  @ assignable this.descricao, this.ordem;
	  @ ensures this.descricao == descricao && this.ordem == ordem;
	  @*/
	private Numero(String descricao, int ordem) {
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

	/**
	 * @deprecated use {@code numero.getAntes()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	/*@ public normal_behavior
	  @ requires numero != null;
	  @ assignable \nothing;
	  @ ensures \result == numero.getAntes();
	  @*/
	public Numero getNumeroAntes(Numero numero) {
		return numero.getAntes();
	}

	/**
	 * @deprecated use {@code numero.getDepois()} (vem de {@link Sequencial}).
	 */
	@Deprecated
	/*@ public normal_behavior
	  @ requires numero != null;
	  @ assignable \nothing;
	  @ ensures \result == numero.getDepois();
	  @*/
	public Numero getNumeroDepois(Numero numero) {
		return numero.getDepois();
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
