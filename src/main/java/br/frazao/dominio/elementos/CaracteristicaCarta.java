package br.frazao.dominio.elementos;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Abstração comum das características de uma carta (Fundo, Naipe, Numero).
 * <p>
 * Todas têm descrição e ordem, e sabem navegar para a anterior/próxima. Os
 * métodos {@link #getAntes()} e {@link #getDepois()} já vêm implementados aqui,
 * então cada enum só precisa fornecer descrição e ordem.
 * <p>
 * Pressupõe que as ordens sejam 1..N, sem buracos (N = quantidade de valores).
 *
 * @param <E> o próprio enum que implementa a interface
 */
public interface CaracteristicaCarta<E extends Enum<E> & CaracteristicaCarta<E>> extends Descritivel, Ordenavel, Sequencial<E> {

	/**
	 * Devolve os valores do enum ordenados pelo atributo ordem.
	 */
	static <E extends Enum<E> & CaracteristicaCarta<E>> E[] valoresOrdenados(Class<E> tipo) {
		E[] result = tipo.getEnumConstants().clone();
		Arrays.sort(result, Comparator.comparingInt(Ordenavel::getOrdem));
		return result;
	}

	@SuppressWarnings("unchecked")
	default E getAntes() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() - 1 <= 0 ? valores.length : getOrdem() - 1;
		return porOrdem(valores, posicao);
	}

	@SuppressWarnings("unchecked")
	default E getDepois() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() + 1 > valores.length ? 1 : getOrdem() + 1;
		return porOrdem(valores, posicao);
	}

	static <E extends CaracteristicaCarta<?>> E porOrdem(E[] valores, int ordem) {
		return Arrays.stream(valores).filter(v -> v.getOrdem() == ordem).findAny().orElseThrow(() -> new IllegalStateException("Nenhum valor com ordem " + ordem));
	}

}
