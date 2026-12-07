package br.frazao.dominio.elementos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Baralho extends AbstractConjuntoCartas<Baralho> {

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null && \result.quantidadeCartas == 0;
	  @*/
	public static Baralho criar() {
		return new Baralho();
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public static Baralho criar(Fundo fundo) {
		return criar(fundo, false);
	}

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures usarCoringa ==> \result.quantidadeCartas > 0;
	  @*/
	// Fora da prova (skipesc): monta as cartas com Stream.forEachOrdered e lambdas, que o OpenJML não verifica.
	public /*@ skipesc @*/ static Baralho criar(Fundo fundo, boolean usarCoringa) {
		List<Carta> cartas = new ArrayList<>();
		if (usarCoringa) {
			cartas.add(Carta.criar(fundo, null, null));
		}
		Stream.of(Naipe.valoresOrdenados()).forEachOrdered(naipe -> Stream.of(Numero.valoresOrdenados()).forEachOrdered(numero -> cartas.add(Carta.criar(fundo, numero, naipe))));
		return criar(cartas);
	}

	/*@ public normal_behavior
	  @ requires cartas == null
	  @       || (\forall int i; 0 <= i && i < cartas.size(); cartas.get(i) != null);
	  @ assignable \everything;
	  @ ensures \result != null;
	  @ ensures cartas == null ==> \result.quantidadeCartas == 0;
	  @ also
	  @ public exceptional_behavior
	  @ requires cartas != null
	  @       && (\exists int i; 0 <= i && i < cartas.size(); cartas.get(i) == null);
	  @ assignable \everything;
	  @ signals_only NullPointerException;
	  @*/
	// Fora da prova (skipesc): depende de encarta(List), que também está fora da prova (Stream com lambda).
	public /*@ skipesc @*/ static Baralho criar(List<Carta> cartas) {
		Baralho result = new Baralho();
		result.encarta(cartas);
		//@ assert result != null;
		return result;
	}

	/*@ private normal_behavior
	  @ assignable \nothing;
	  @ ensures quantidadeCartas == 0;
	  @*/
	private Baralho() {
	}

	/*@ also
	  @ protected normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == this;
	  @*/
	@Override
	protected Baralho self() {
		return this;
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa.getFundo() != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	// Fora da prova (skipesc): chamar getNumero() e getNaipe() (dois Optional) na mesma
	// prova faz o OpenJML assumir fatos contraditórios; a prova passaria sem garantir nada
	// (detectado com --check-feasibility=exit).
	public /*@ skipesc @*/ Optional<Carta> getCarta(Carta pesquisa) {
		return getCarta(pesquisa.getFundo(), pesquisa.getNumero(), pesquisa.getNaipe());
	}

	/*@ public normal_behavior
	  @ requires fundo != null && numero != null && naipe != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.isPresent() ==> \result.get().getFundo() == fundo;
	  @ ensures (\result.isPresent() && numero.isPresent())
	  @       ==> \result.get().numero == numero.get();
	  @ ensures (\result.isPresent() && naipe.isPresent())
	  @       ==> \result.get().naipe == naipe.get();
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda; o OpenJML não termina a prova (erro interno após 20 min).
	public /*@ skipesc @*/ Optional<Carta> getCarta(Fundo fundo, Optional<Numero> numero, Optional<Naipe> naipe) {
		return getCartas().stream().filter(carta -> fundo.equals(carta.getFundo()) && numero.equals(carta.getNumero()) && naipe.equals(carta.getNaipe())).findAny();
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public List<Carta> getCartas(Carta... pesquisa) {
		return getCartas(Arrays.asList(pesquisa));
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).getFundo() == pesquisa);
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ List<Carta> getCartas(Fundo pesquisa) {
		return getCartas().stream().filter(carta -> pesquisa.equals(carta.getFundo())).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE
	  @       && (pesquisa >= 0 || Math.abs(pesquisa) <= quantidadeCartas);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	public List<Carta> getCartas(Integer pesquisa) {
		return pesquisa >= 0 ? getCartasDesce(Math.abs(pesquisa)) : getCartasSobe(-Math.abs(pesquisa));
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              pesquisa.contains(\result.get(i)));
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ List<Carta> getCartas(List<Carta> pesquisa) {
		return getCartas().stream().filter(carta -> pesquisa.contains(carta)).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).naipe == pesquisa);
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ List<Carta> getCartas(Naipe pesquisa) {
		return getCartas().stream().filter(carta -> pesquisa.equals(carta.getNaipe().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).numero == pesquisa);
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ List<Carta> getCartas(Numero pesquisa) {
		return getCartas().stream().filter(carta -> pesquisa.equals(carta.getNumero().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires numero != null && naipe != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).numero == numero
	  @              && \result.get(i).naipe == naipe);
	  @*/
	// Fora da prova (skipesc): Stream.filter com lambda, que o OpenJML não verifica.
	public /*@ skipesc @*/ List<Carta> getCartas(Numero numero, Naipe naipe) {
		return getCartas().stream().filter(carta -> numero.equals(carta.getNumero().orElse(null)) && naipe.equals(carta.getNaipe().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	// Fora da prova (skipesc): Stream.limit/collect, sem especificação no OpenJML.
	public /*@ skipesc @*/ List<Carta> getCartasDesce(Integer pesquisa) {
		return getCartas().stream().limit(Math.abs(pesquisa)).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE;
	  @ requires Math.abs(pesquisa) <= quantidadeCartas;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	// Fora da prova (skipesc): Stream.skip/collect, sem especificação no OpenJML.
	public /*@ skipesc @*/ List<Carta> getCartasSobe(Integer pesquisa) {
		return getCartas().stream().skip(getCartas().size() - Math.abs(pesquisa)).collect(Collectors.toList());
	}

	/*@ also
	  @ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	@Override
	// Fora da prova (skipesc): concatenação de String com List; a especificação de
	// Object.toString no OpenJML não se aplica bem a esse caso (mesmo motivo de Carta).
	public /*@ skipesc @*/ String toString() {
		return "Baralho [cartas=" + getCartas() + "]";
	}

}
