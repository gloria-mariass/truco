package br.frazao.dominio.elementos;

/**
 * Elemento que conhece quem vem antes e quem vem depois dele numa sequência
 * circular (depois do último volta para o primeiro e vice-versa).
 *
 * @param <T> o próprio tipo do elemento
 */
public interface Sequencial<T> {

	T getAntes();

	T getDepois();

}
