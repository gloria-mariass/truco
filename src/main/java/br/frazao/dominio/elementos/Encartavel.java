package br.frazao.dominio.elementos;

import java.util.List;
import java.util.Optional;

/**
 * Algo que aceita receber cartas (baralho, monte, mão do jogador...).
 *
 * @param <T> o próprio tipo, para permitir encadear chamadas
 */
public interface Encartavel<T> {

	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable \everything;
	  @*/
	T encarta(Carta... cartas);

	/*@ public normal_behavior
	  @ requires cartas == null
	  @       || (\forall int i; 0 <= i && i < cartas.size(); cartas.get(i) != null);
	  @ assignable \everything;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas != null
	  @       && (\exists int i; 0 <= i && i < cartas.size(); cartas.get(i) == null);
	  @ assignable \everything;
	  @ signals_only NullPointerException;
	  @*/
	T encarta(List<Carta> cartas);

	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable \everything;
	  @*/
	T encarta(Optional<Carta> carta);

}
