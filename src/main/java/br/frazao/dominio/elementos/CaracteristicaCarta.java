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
	/*@ public normal_behavior
	  @ requires tipo != null && tipo.getEnumConstants() != null;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.length == tipo.getEnumConstants().length;
	  @ ensures (\forall int i; 0 <= i && i + 1 < \result.length;
	  @              \result[i].getOrdem() <= \result[i + 1].getOrdem());
	  @*/
	static <E extends Enum<E> & CaracteristicaCarta<E>> E[] valoresOrdenados(Class<E> tipo) {
		E[] result = tipo.getEnumConstants().clone();
		Arrays.sort(result, Comparator.comparingInt(Ordenavel::getOrdem));
		return result;
	}

	@SuppressWarnings("unchecked")
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	default E getAntes() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() - 1 <= 0 ? valores.length : getOrdem() - 1;
		return porOrdem(valores, posicao);
	}

	@SuppressWarnings("unchecked")
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	default E getDepois() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() + 1 > valores.length ? 1 : getOrdem() + 1;
		return porOrdem(valores, posicao);
	}

	/*@ public normal_behavior
	  @ requires valores != null;
	  @ requires (\forall int i; 0 <= i && i < valores.length; valores[i] != null);
	  @ requires (\exists int i; 0 <= i && i < valores.length;
	  @              valores[i].getOrdem() == ordem);
	  @ assignable \nothing;
	  @ ensures \result != null && \result.getOrdem() == ordem;
	  @ also
	  @ public exceptional_behavior
	  @ requires valores == null;
	  @ assignable \nothing;
	  @ signals_only NullPointerException;
	  @ also
	  @ public exceptional_behavior
	  @ requires valores != null
	  @       && (\forall int i; 0 <= i && i < valores.length; valores[i] != null)
	  @       && !(\exists int i; 0 <= i && i < valores.length;
	  @                 valores[i].getOrdem() == ordem);
	  @ assignable \nothing;
	  @ signals_only IllegalStateException;
	  @*/
	static <E extends CaracteristicaCarta<?>> E porOrdem(E[] valores, int ordem) {
		int i = 0;
		/*@ loop_invariant 0 <= i && i <= valores.length;
		  @ loop_invariant (\forall int j; 0 <= j && j < i;
		  @                     valores[j].getOrdem() != ordem);
		  @ decreases valores.length - i;
		  @*/
		for (; i < valores.length; i++) {
			if (valores[i].getOrdem() == ordem) {
				return valores[i];
			}
		}
		throw new IllegalStateException("Nenhum valor com ordem " + ordem);
	}

}
