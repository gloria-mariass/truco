package br.frazao.dominio.elementos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Implementação base de {@link ConjuntoCartas}.
 * <p>
 * Concentra aqui todas as sobrecargas de {@code encarta} e {@code descarta}, de
 * modo que as subclasses só precisam implementar {@link #self()}.
 *
 * @param <T> a própria subclasse
 */
public abstract class AbstractConjuntoCartas<T extends AbstractConjuntoCartas<T>> implements ConjuntoCartas<T> {

	//@ public model int quantidadeCartas;
	//@ private represents quantidadeCartas = cartas == null ? 0 : cartas.size();
	//@ public invariant quantidadeCartas >= 0;
	//@ public initially quantidadeCartas == 0;
	//@ public constraint quantidadeCartas >= 0;

	/*@ spec_public @*/ private List<Carta> cartas = new ArrayList<>(); //@ in estado, conteudo, quantidadeCartas;
	//@ maps cartas.objectState \into estado, conteudo;

	/**
	 * Devolve {@code this} já com o tipo da subclasse (para encadear chamadas).
	 */
	/*@ protected normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == this;
	  @*/
	protected abstract T self();

	/*@ also
	  @ public normal_behavior
	  @ assignable estado;
	  @ ensures \result != null;
	  @ ensures (\result.isPresent() && !\old(cartas.contains(null)))
	  @         ==> quantidadeCartas == 0;
	  @*/
	@Override
	public Optional<List<Carta>> descarta() {
		return descarta(getCartas());
	}

	/*@ also
	  @ public normal_behavior
	  @ requires cartas != null;
	  @ assignable estado;
	  @ ensures \result != null;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	public Optional<List<Carta>> descarta(/*@ nullable @*/ Carta... cartas) {
		return descarta(Arrays.asList(cartas));
	}

	/*@ also
	  @ public normal_behavior
	  @ requires cartas != null;
	  @ assignable estado;
	  @ ensures \result != null;
	  @ ensures (cartas == \old(this.cartas) && !\old(this.cartas.contains(null)))
	  @         ==> quantidadeCartas == 0;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	public /*@ skipesc @*/ Optional<List<Carta>> descarta(/*@ nullable @*/ List<Carta> cartas) {
		if (cartas == null) {
			throw new NullPointerException();
		}
		List<Carta> result = cartas.stream().filter(carta -> carta != null).collect(Collectors.toList());
		return getCartas().removeAll(result) ? Optional.ofNullable(result) : Optional.empty();
	}

	/*@ also
	  @ public normal_behavior
	  @ requires carta != null;
	  @ assignable estado;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() ==> quantidadeCartas < \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	public /*@ skipesc @*/ Optional<Carta> descarta(/*@ nullable @*/ Optional<Carta> carta) {
		if (carta.isPresent()) {
			if (getCartas().remove(carta.get())) {
				return carta;
			}
		}
		return Optional.empty();
	}

	/*@ also
	  @ public normal_behavior
	  @ requires cartas != null;
	  @ assignable conteudo;
	  @ ensures \result == this;
	  @*/
	@Override
	public T encarta(Carta... cartas) {
		return encarta(Arrays.asList(cartas));
	}

	/*@ also
	  @ public normal_behavior
	  @ requires cartas == null
	  @       || (\forall int i; 0 <= i && i < cartas.size(); cartas.get(i) != null);
	  @ assignable conteudo;
	  @ ensures \result == this;
	  @ ensures cartas == null || cartas.isEmpty() ==> quantidadeCartas == \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas != null
	  @       && (\exists int i; 0 <= i && i < cartas.size(); cartas.get(i) == null);
	  @ assignable conteudo;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	// Fora da prova (skipesc): Stream.forEach com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ T encarta(/*@ nullable @*/ List<Carta> cartas) {
		if (cartas != null && !cartas.isEmpty()) {
			cartas.stream().forEach(carta -> encarta(Optional.of(carta)));
		}
		return self();
	}

	/*@ also
	  @ public normal_behavior
	  @ requires carta != null;
	  @ assignable conteudo;
	  @ ensures \result == this;
	  @ ensures carta.isPresent() ==> quantidadeCartas >= \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	@Override
	// Fora da prova (skipesc): Optional.ifPresent com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ T encarta(/*@ nullable @*/ Optional<Carta> carta) {
		carta.ifPresent(encarta -> {
			if (getCartas().indexOf(encarta) < 0) {
				getCartas().add(encarta);
			}
		});
		return self();
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result == cartas;
	  @*/
	@Override
	public /*@ spec_pure @*/ List<Carta> getCartas() {
		//@ assert this.cartas != null;
		return this.cartas;
	}

}
