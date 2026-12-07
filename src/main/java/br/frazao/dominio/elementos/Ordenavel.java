package br.frazao.dominio.elementos;

/**
 * Tudo que ocupa uma posição numa sequência (1, 2, 3...).
 */
public interface Ordenavel {

	//@ public model instance int posicao;

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == posicao;
	  @*/
	/*@ pure @*/ int getOrdem();

}
