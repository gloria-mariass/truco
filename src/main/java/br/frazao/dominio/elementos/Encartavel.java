package br.frazao.dominio.elementos;

import java.util.List;
import java.util.Optional;

/**
 * Algo que aceita receber cartas (baralho, monte, mão do jogador...).
 *
 * @param <T> o próprio tipo, para permitir encadear chamadas
 */
public interface Encartavel<T> {

	/** Tudo o que muda quando cartas são encartadas. */
	//@ public model instance \datagroup conteudo;

	/*@ public normal_behavior
	  @ requires cartas != null;
	  @ assignable conteudo;
	  @ ensures \result != null;
	  @*/
	T encarta(Carta... cartas);

	/*@ public normal_behavior
	  @ requires cartas == null
	  @       || (\forall int i; 0 <= i && i < cartas.size(); cartas.get(i) != null);
	  @ assignable conteudo;
	  @ ensures \result != null;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas != null
	  @       && (\exists int i; 0 <= i && i < cartas.size(); cartas.get(i) == null);
	  @ assignable conteudo;
	  @ signals_only NullPointerException;
	  @*/
	T encarta(/*@ nullable @*/ List<Carta> cartas);

	/*@ public normal_behavior
	  @ requires carta != null;
	  @ assignable conteudo;
	  @ ensures \result != null;
	  @ also
	  @ public exceptional_behavior
	  @ requires carta == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @*/
	T encarta(/*@ nullable @*/ Optional<Carta> carta);

}
