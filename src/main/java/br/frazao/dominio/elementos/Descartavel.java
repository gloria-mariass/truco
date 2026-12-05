package br.frazao.dominio.elementos;

import java.util.List;
import java.util.Optional;

/**
 * Algo de onde cartas podem ser retiradas.
 */
public interface Descartavel {

	/**
	 * Retira todas as cartas.
	 */
	Optional<List<Carta>> descarta();

	Optional<List<Carta>> descarta(Carta... cartas);

	Optional<List<Carta>> descarta(List<Carta> cartas);

	Optional<Carta> descarta(Optional<Carta> carta);

}
