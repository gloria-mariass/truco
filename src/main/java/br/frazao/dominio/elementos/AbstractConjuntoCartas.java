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

	private List<Carta> cartas;

	/**
	 * Devolve {@code this} já com o tipo da subclasse (para encadear chamadas).
	 */
	protected abstract T self();

	@Override
	public Optional<List<Carta>> descarta() {
		return descarta(getCartas());
	}

	@Override
	public Optional<List<Carta>> descarta(Carta... cartas) {
		return descarta(Arrays.asList(cartas));
	}

	@Override
	public Optional<List<Carta>> descarta(List<Carta> cartas) {
		List<Carta> result = Objects.requireNonNull(cartas).stream().filter(carta -> carta != null).collect(Collectors.toList());
		return getCartas().removeAll(result) ? Optional.ofNullable(result) : Optional.empty();
	}

	@Override
	public Optional<Carta> descarta(Optional<Carta> carta) {
		if (carta.isPresent()) {
			if (getCartas().remove(carta.get())) {
				return carta;
			}
		}
		return Optional.empty();
	}

	@Override
	public T encarta(Carta... cartas) {
		return encarta(Arrays.asList(cartas));
	}

	@Override
	public T encarta(List<Carta> cartas) {
		if (cartas != null && !cartas.isEmpty()) {
			cartas.stream().forEach(carta -> encarta(Optional.of(carta)));
		}
		return self();
	}

	@Override
	public T encarta(Optional<Carta> carta) {
		carta.ifPresent(encarta -> {
			if (getCartas().indexOf(encarta) < 0) {
				getCartas().add(encarta);
			}
		});
		return self();
	}

	@Override
	public List<Carta> getCartas() {
		if (this.cartas == null) {
			this.cartas = new ArrayList<>();
		}
		return this.cartas;
	}

}
