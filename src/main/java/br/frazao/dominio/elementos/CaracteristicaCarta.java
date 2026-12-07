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
	 * <p>
	 * Não verificado (excluído da prova com --exclude): usa reflexão ({@code getEnumConstants}).
	 */
	/*@ public normal_behavior
	  @ requires tipo != null && tipo.isEnum();
	  @ assignable \nothing;
	  @ ensures \result != null && \fresh(\result);
	  @ ensures (\forall int i; 0 <= i && i < \result.length; \result[i] != null);
	  @ ensures (\forall int i; 0 <= i && i + 1 < \result.length;
	  @              \result[i].posicao <= \result[i + 1].posicao);
	  @*/
	static <E extends Enum<E> & CaracteristicaCarta<E>> E[] valoresOrdenados(Class<E> tipo) {
		return valoresOrdenados(tipo.getEnumConstants());
	}

	/**
	 * Devolve uma cópia de {@code valores} ordenada pelo atributo ordem.
	 * <p>
	 * Não verificado (excluído da prova com --exclude): usa {@code Arrays.sort} com {@code Comparator}.
	 */
	/*@ public normal_behavior
	  @ requires (\forall int i; 0 <= i && i < valores.length; valores[i] != null);
	  @ assignable \nothing;
	  @ ensures \result != null && \fresh(\result);
	  @ ensures \result.length == valores.length;
	  @ ensures (\forall int i; 0 <= i && i < \result.length; \result[i] != null);
	  @ ensures (\forall int i; 0 <= i && i + 1 < \result.length;
	  @              \result[i].posicao <= \result[i + 1].posicao);
	  @*/
	static <E extends Enum<E> & CaracteristicaCarta<E>> E[] valoresOrdenados(E[] valores) {
		E[] result = valores.clone();
		Arrays.sort(result, Comparator.comparingInt(Ordenavel::getOrdem));
		return result;
	}

	/**
	 * Não verificado (excluído da prova com --exclude): usa reflexão ({@code getDeclaringClass}) e
	 * pressupõe ordens 1..N sem buracos.
	 */
	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	@SuppressWarnings("unchecked")
	default /*@ spec_pure @*/ E getAntes() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() <= 1 ? valores.length : getOrdem() - 1;
		return porOrdem(valores, posicao);
	}

	/**
	 * Não verificado (excluído da prova com --exclude): usa reflexão ({@code getDeclaringClass}) e
	 * pressupõe ordens 1..N sem buracos.
	 */
	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	@SuppressWarnings("unchecked")
	default /*@ spec_pure @*/ E getDepois() {
		E[] valores = valoresOrdenados(((Enum<E>) this).getDeclaringClass());
		int posicao = getOrdem() >= valores.length ? 1 : getOrdem() + 1;
		return porOrdem(valores, posicao);
	}

	/*@ public normal_behavior
	  @ requires (\forall int i; 0 <= i && i < valores.length; valores[i] != null);
	  @ requires (\exists int i; 0 <= i && i < valores.length;
	  @              valores[i].posicao == ordem);
	  @ assignable \nothing;
	  @ ensures \result != null && \result.posicao == ordem;
	  @ also
	  @ public exceptional_behavior
	  @ requires (\forall int i; 0 <= i && i < valores.length; valores[i] != null);
	  @ requires !(\exists int i; 0 <= i && i < valores.length;
	  @               valores[i].posicao == ordem);
	  @ assignable \nothing;
	  @ signals_only IllegalStateException;
	  @*/
	static <E extends CaracteristicaCarta<?>> E porOrdem(E[] valores, int ordem) {
		int i = 0;
		/*@ loop_invariant 0 <= i && i <= valores.length;
		  @ loop_invariant (\forall int j; 0 <= j && j < i;
		  @                     valores[j].posicao != ordem);
		  @ decreases valores.length - i;
		  @*/
		for (; i < valores.length; i++) {
			if (valores[i].getOrdem() == ordem) {
				return valores[i];
			}
		}
		throw new IllegalStateException("Nenhum valor com a ordem pedida");
	}

}
