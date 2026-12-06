package br.frazao.dominio.elementos;

import java.util.List;

/**
 * Um conjunto de cartas que pode receber e perder cartas.
 *
 * @param <T> o próprio tipo, para permitir encadear chamadas
 */
public interface ConjuntoCartas<T> extends Encartavel<T>, Descartavel {

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	List<Carta> getCartas();

}
