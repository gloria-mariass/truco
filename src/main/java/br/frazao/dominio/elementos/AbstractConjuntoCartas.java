package br.frazao.dominio.elementos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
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

	/*@ spec_public @*/ private List<Carta> cartas = new ArrayList<>();

	/**
	 * Devolve {@code this} já com o tipo da subclasse (para encadear chamadas).
	 */
	/*@ protected normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == this;
	  @*/
	protected abstract T self();

	@Override
	/*@ public normal_behavior
	  @ assignable \everything;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() ==> quantidadeCartas == 0;
	  @*/
	public Optional<List<Carta>> descarta() {
		return descarta(getCartas());
	}

	@Override
	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable \everything;
	  @ ensures \result != null;
	  @*/
	public Optional<List<Carta>> descarta(Carta... cartas) {
		return descarta(Arrays.asList(cartas));
	}

	@Override
	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable \everything;
	  @ ensures \result != null;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	public Optional<List<Carta>> descarta(List<Carta> cartas) {
		List<Carta> result = Objects.requireNonNull(cartas).stream().filter(carta -> carta != null).collect(Collectors.toList());
		return getCartas().removeAll(result) ? Optional.ofNullable(result) : Optional.empty();
	}

	@Override
	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable \everything;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() ==> quantidadeCartas < \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	public Optional<Carta> descarta(Optional<Carta> carta) {
		if (carta.isPresent()) {
			if (getCartas().remove(carta.get())) {
				return carta;
			}
		}
		return Optional.empty();
	}

	@Override
	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable \everything;
	  @ ensures \result == self();
	  @*/
	public T encarta(Carta... cartas) {
		return encarta(Arrays.asList(cartas));
	}

	@Override
	/*@ public normal_behavior
	  @ requires cartas == null
	  @       || (\forall int i; 0 <= i && i < cartas.size(); cartas.get(i) != null);
	  @ assignable \everything;
	  @ ensures \result == self();
	  @ ensures cartas == null || cartas.isEmpty() ==> quantidadeCartas == \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas != null
	  @       && (\exists int i; 0 <= i && i < cartas.size(); cartas.get(i) == null);
	  @ assignable \everything;
	  @ signals_only NullPointerException;
	  @*/
	public T encarta(List<Carta> cartas) {
		if (cartas != null && !cartas.isEmpty()) {
			cartas.stream().forEach(carta -> encarta(Optional.of(carta)));
		}
		return self();
	}

	@Override
	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable \everything;
	  @ ensures \result == self();
	  @ ensures carta.isPresent() ==> quantidadeCartas >= \old(quantidadeCartas);
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	public T encarta(Optional<Carta> carta) {
		carta.ifPresent(encarta -> {
			if (getCartas().indexOf(encarta) < 0) {
				getCartas().add(encarta);
			}
		});
		return self();
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result == cartas;
	  @*/
	/*@ pure @*/
	public List<Carta> getCartas() {
		//@ assert this.cartas != null;
		return this.cartas;
	}

}
