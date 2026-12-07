package br.frazao.dominio.elementos;

import java.util.Optional;

public class Carta implements Comparable<Carta> {

	//@ public invariant (numero == null) <==> (naipe == null);
	//@ public constraint fundo == \old(fundo) && numero == \old(numero) && naipe == \old(naipe);

	/*@ public normal_behavior
	  @ requires (numero == null) == (naipe == null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.fundo == fundo && \result.numero == numero && \result.naipe == naipe;
	  @ also
	  @ public exceptional_behavior
	  @ requires (numero == null) != (naipe == null);
	  @ assignable \nothing;
	  @ signals_only IllegalStateException;
	  @*/
	public static Carta criar(/*@ nullable @*/ Fundo fundo, /*@ nullable @*/ Numero numero, /*@ nullable @*/ Naipe naipe) {
		return new Carta(fundo, numero, naipe);
	}

	/*@ spec_public nullable @*/ private Fundo fundo;

	/*@ spec_public nullable @*/ private Naipe naipe;

	/*@ spec_public nullable @*/ private Numero numero;

	/*@ private normal_behavior
	  @ requires (numero == null) == (naipe == null);
	  @ assignable \nothing;
	  @ ensures this.fundo == fundo && this.numero == numero && this.naipe == naipe;
	  @ also
	  @ private exceptional_behavior
	  @ requires (numero == null) != (naipe == null);
	  @ assignable \nothing;
	  @ signals_only IllegalStateException;
	  @*/
	private Carta(/*@ nullable @*/ Fundo fundo, /*@ nullable @*/ Numero numero, /*@ nullable @*/ Naipe naipe) {
		super();
		this.fundo = fundo;
		if (numero == null ^ naipe == null) {
			throw new IllegalStateException();
		}
		this.numero = numero;
		this.naipe = naipe;
	}

	/*@ also
	  @ public normal_behavior
	  @ requires carta != null;
	  @ assignable \nothing;
	  @ ensures (\result < 0) <==> getOrdem() < carta.getOrdem();
	  @ ensures (\result == 0) <==> getOrdem() == carta.getOrdem();
	  @ ensures (\result > 0) <==> getOrdem() > carta.getOrdem();
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	public int compareTo(/*@ nullable @*/ Carta carta) {
		int minha = this.getOrdem();
		int outra = carta.getOrdem();
		return minha < outra ? -1 : (minha == outra ? 0 : 1);
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures obj == this ==> \result;
	  @ ensures obj == null ==> !\result;
	  @*/
	@Override
	public boolean equals(/*@ nullable @*/ Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!(obj instanceof Carta))
			return false;
		Carta other = (Carta) obj;
		if (this.fundo != other.fundo)
			return false;
		if (this.naipe != other.naipe)
			return false;
		if (this.numero != other.numero)
			return false;
		return true;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == fundo;
	  @*/
	public /*@ spec_pure nullable @*/ Fundo getFundo() {
		return this.fundo;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() <==> naipe != null;
	  @*/
	public /*@ pure @*/ Optional<Naipe> getNaipe() {
		return Optional.ofNullable(this.naipe);
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() <==> numero != null;
	  @*/
	public /*@ pure @*/ Optional<Numero> getNumero() {
		return Optional.ofNullable(this.numero);
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result >= 0;
	  @ ensures isCoringa() <==> \result == 0;
	  @*/
	public /*@ pure @*/ int getOrdem() {
		return this.isCoringa() ? 0 : (((this.naipe.getOrdem() - 1) * Numero.values().length) + this.numero.getOrdem());
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @*/
	// Fora da prova (skipesc): o hash estoura o int de propósito e a
	// especificação de Object.hashCode usa um valor abstrato.
	@Override
	public /*@ skipesc @*/ int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((fundo == null) ? 0 : fundo.hashCode());
		result = prime * result + ((naipe == null) ? 0 : naipe.hashCode());
		result = prime * result + ((numero == null) ? 0 : numero.hashCode());
		return result;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result <==> (numero == null && naipe == null);
	  @*/
	public /*@ pure @*/ boolean isCoringa() {
		return this.numero == null && this.naipe == null;
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	// Fora da prova (skipesc): a especificação de String.format no OpenJML
	// gera hipóteses contraditórias, o que faria qualquer prova passar.
	@Override
	public /*@ skipesc @*/ String toString() {
		return this.isCoringa() ? String.format("Coringa fundo %s ordem %d", this.fundo, this.getOrdem()) : String.format("%s de %s fundo %s ordem %d", this.numero, this.naipe, this.fundo, this.getOrdem());
	}

}
