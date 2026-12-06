package br.frazao.dominio.elementos;

import java.util.Optional;

public class Carta implements Comparable<Carta> {

	//@ public invariant (numero == null) <==> (naipe == null);
	//@ public initially (numero == null) <==> (naipe == null);
	//@ public constraint (numero == null) <==> (naipe == null);

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public static Carta criar(Fundo fundo, Numero numero, Naipe naipe) {
		return new Carta(fundo, numero, naipe);
	}

	/*@ spec_public @*/ private Fundo fundo;

	/*@ spec_public @*/ private Naipe naipe;

	/*@ spec_public @*/ private Numero numero;

	/*@ private normal_behavior
	  @ requires (numero == null) == (naipe == null);
	  @ assignable fundo, numero, naipe;
	  @ ensures this.fundo == fundo && this.numero == numero && this.naipe == naipe;
	  @ also
	  @ private exceptional_behavior
	  @ requires (numero == null) != (naipe == null);
	  @ assignable \nothing;
	  @ signals_only IllegalStateException;
	  @*/
	private Carta(Fundo fundo, Numero numero, Naipe naipe) {
		super();
		this.fundo = fundo;
		if (numero == null ^ naipe == null) {
			throw new IllegalStateException();
		}
		this.numero = numero;
		this.naipe = naipe;
	}

	@Override
	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable \nothing;
	  @ ensures (\result < 0) ==> getOrdem() < carta.getOrdem();
	  @ ensures (\result == 0) <==> getOrdem() == carta.getOrdem();
	  @ ensures (\result > 0) ==> getOrdem() > carta.getOrdem();
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	public int compareTo(Carta carta) {
		return Integer.compare(this.getOrdem(), carta.getOrdem());
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures obj == this ==> \result;
	  @ ensures obj == null ==> !\result;
	  @*/
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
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
	/*@ pure @*/
	public Fundo getFundo() {
		return this.fundo;
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() <==> naipe != null;
	  @*/
	/*@ pure @*/
	public Optional<Naipe> getNaipe() {
		return Optional.ofNullable(this.naipe);
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() <==> numero != null;
	  @*/
	/*@ pure @*/
	public Optional<Numero> getNumero() {
		return Optional.ofNullable(this.numero);
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result >= 0;
	  @ ensures isCoringa() ==> \result == 0;
	  @*/
	/*@ pure @*/
	public Integer getOrdem() {
		return this.isCoringa() ? 0 : (((this.getNaipe().get().getOrdem() - 1) * Numero.values().length) + this.getNumero().get().getOrdem());
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @*/
	public int hashCode() {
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
	/*@ pure @*/
	public boolean isCoringa() {
		return this.numero == null && this.naipe == null;
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public String toString() {
		return this.isCoringa() ? String.format("Coringa fundo %s ordem %d", this.fundo, this.getOrdem()) : String.format("%s de %s fundo %s ordem %d", this.numero, this.naipe, this.fundo, this.getOrdem());
	}

}
