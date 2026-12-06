package br.frazao.dominio.elementos;

/**
 * Tudo que possui uma descrição legível (Fundo, Naipe, Numero...).
 */
public interface Descritivel {

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	String getDescricao();

}
