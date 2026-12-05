package br.frazao.dominio.elementos;

import java.util.List;
import java.util.Optional;

/**
 * Algo que aceita receber cartas (baralho, monte, mão do jogador...).
 *
 * @param <T> o próprio tipo, para permitir encadear chamadas
 */
public interface Encartavel<T> {

	T encarta(Carta... cartas);

	T encarta(List<Carta> cartas);

	T encarta(Optional<Carta> carta);

}
