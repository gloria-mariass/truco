package br.frazao.dominio.elementos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Baralho extends AbstractConjuntoCartas<Baralho> {

	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null && \result.quantidadeCartas == 0;
	  @*/
	public static Baralho criar() {
		return criar(new ArrayList<>());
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
	public static Baralho criar(Fundo fundo, boolean usarCoringa) {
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
	public static Baralho criar(List<Carta> cartas) {
		Baralho result = new Baralho();
		result.encarta(cartas);
		//@ assert result != null;
		return result;
	}

	/*@ helper @*/
	private Baralho() {
	}

	@Override
	/*@ protected normal_behavior
	  @ assignable \nothing;
	  @ ensures \result == this;
	  @*/
	protected Baralho self() {
		return this;
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public Optional<Carta> getCarta(Carta pesquisa) {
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
	  @       ==> \result.get().getNumero().equals(numero);
	  @ ensures (\result.isPresent() && naipe.isPresent())
	  @       ==> \result.get().getNaipe().equals(naipe);
	  @*/
	public Optional<Carta> getCarta(Fundo fundo, Optional<Numero> numero, Optional<Naipe> naipe) {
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
	public List<Carta> getCartas(Fundo pesquisa) {
		return getCartas().stream().filter(carta -> Objects.requireNonNull(pesquisa).equals(carta.getFundo())).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE
	  @       && (pesquisa >= 0 || Math.abs(pesquisa) <= quantidadeCartas);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	public List<Carta> getCartas(Integer pesquisa) {
		return Objects.requireNonNull(pesquisa) >= 0 ? getCartasDesce(Math.abs(pesquisa)) : getCartasSobe(-Math.abs(pesquisa));
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              pesquisa.contains(\result.get(i)));
	  @*/
	public List<Carta> getCartas(List<Carta> pesquisa) {
		return getCartas().stream().filter(carta -> Objects.requireNonNull(pesquisa).contains(carta)).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).getNaipe().orElse(null) == pesquisa);
	  @*/
	public List<Carta> getCartas(Naipe pesquisa) {
		return getCartas().stream().filter(carta -> Objects.requireNonNull(pesquisa).equals(carta.getNaipe().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).getNumero().orElse(null) == pesquisa);
	  @*/
	public List<Carta> getCartas(Numero pesquisa) {
		return getCartas().stream().filter(carta -> Objects.requireNonNull(pesquisa).equals(carta.getNumero().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires numero != null && naipe != null;
	  @ requires (\forall int i; 0 <= i && i < quantidadeCartas;
	  @              getCartas().get(i) != null);
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures (\forall int i; 0 <= i && i < \result.size();
	  @              \result.get(i).getNumero().orElse(null) == numero
	  @              && \result.get(i).getNaipe().orElse(null) == naipe);
	  @*/
	public List<Carta> getCartas(Numero numero, Naipe naipe) {
		return getCartas().stream().filter(carta -> Objects.requireNonNull(numero).equals(carta.getNumero().orElse(null)) && Objects.requireNonNull(naipe).equals(carta.getNaipe().orElse(null))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	public List<Carta> getCartasDesce(Integer pesquisa) {
		return getCartas().stream().limit(Math.abs(Objects.requireNonNull(pesquisa))).collect(Collectors.toList());
	}

	/*@ public normal_behavior
	  @ requires pesquisa != null && pesquisa != Integer.MIN_VALUE;
	  @ requires Math.abs(pesquisa) <= quantidadeCartas;
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @ ensures \result.size() <= quantidadeCartas;
	  @*/
	public List<Carta> getCartasSobe(Integer pesquisa) {
		return getCartas().stream().skip(getCartas().size() - Math.abs(Objects.requireNonNull(pesquisa))).collect(Collectors.toList());
	}

	@Override
	/*@ public normal_behavior
	  @ assignable \nothing;
	  @ ensures \result != null;
	  @*/
	public String toString() {
		return "Baralho [cartas=" + getCartas() + "]";
	}

}
