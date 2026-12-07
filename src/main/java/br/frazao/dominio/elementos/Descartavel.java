package br.frazao.dominio.elementos;

import java.util.List;
import java.util.Optional;

/**
 * Algo de onde cartas podem ser retiradas.
 */
public interface Descartavel {

    //@ public model instance \datagroup estado;

    /*@ public normal_behavior
      @ assignable estado;
      @ ensures \result != null;
      @*/
    Optional<List<Carta>> descarta();

    /*@ public normal_behavior
      @ requires cartas != null;
      @ assignable estado;
      @ ensures \result != null;
      @ also
      @ public exceptional_behavior
      @ requires cartas == null;
      @ assignable \nothing;
      @ signals_only NullPointerException;
      @*/
    Optional<List<Carta>> descarta(/*@ nullable @*/ Carta... cartas);

    /*@ public normal_behavior
      @ requires cartas != null;
      @ assignable estado;
      @ ensures \result != null;
      @ also
      @ public exceptional_behavior
      @ requires cartas == null;
      @ assignable \nothing;
      @ signals_only NullPointerException;
      @*/
    Optional<List<Carta>> descarta(/*@ nullable @*/ List<Carta> cartas);

    /*@ public normal_behavior
      @ requires carta != null;
      @ assignable estado;
      @ ensures \result != null;
      @ also
      @ public exceptional_behavior
      @ requires carta == null;
      @ assignable \nothing;
      @ signals_only NullPointerException;
      @*/
	Optional<Carta> descarta(/*@ nullable @*/ Optional<Carta> carta);
}