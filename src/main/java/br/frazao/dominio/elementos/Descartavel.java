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
	/*@ public normal_behavior
	  @ assignable \everything;
	  @ ensures \result != null;
	  @*/
	Optional<List<Carta>> descarta();

	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable \everything;
	  @ ensures \result != null;
	  @*/
	Optional<List<Carta>> descarta(Carta... cartas);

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
	Optional<List<Carta>> descarta(List<Carta> cartas);

	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable \everything;
	  @ ensures \result != null;
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	Optional<Carta> descarta(Optional<Carta> carta);

}
