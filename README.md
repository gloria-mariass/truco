# Truco

Simulação em Java de partidas de truco, desenvolvida como projeto da disciplina de Lógica.

O projeto implementa os elementos de uma partida, como baralho, cartas, jogadores, mesas, mãos e apostas. A configuração atual inicia uma mesa com quatro jogadores divididos em dois times e executa a partida no terminal.

## Funcionalidades

- Representação de cartas por número e naipe
- Criação e manipulação de baralhos
- Mesa com jogadores organizados em ordem circular
- Formação de times entre parceiros
- Distribuição, corte e embaralhamento das cartas
- Identificação da vira e das manilhas
- Registro de jogadas e apostas
- Simulação de partidas até o limite de 12 tentos

## Requisitos

- Java 8 ou superior
- Apache Maven

## Executando o projeto

Na raiz do projeto, compile as classes:

```bash
mvn compile
```

Execute a aplicação pela classe principal:

```bash
mvn dependency:build-classpath -Dmdep.outputFile=target/classpath.txt
java -cp "target/classes:$(cat target/classpath.txt)" br.frazao.Aplicacao
```

A aplicação exibirá no terminal o andamento das mãos e o time vencedor ao final da partida.

## Configuração da partida

A configuração padrão está em [Aplicacao.java](src/main/java/br/frazao/Aplicacao.java):

- quatro jogadores: João, Maria, José e Ana
- João e José formam um time
- Maria e Ana formam o outro time
- a mesa usa o modo com carta vira
- a partida segue até 12 tentos

Para iniciar o jogo, a classe [Truco.java](src/main/java/br/frazao/dominio/truco/Truco.java) recebe as opções da partida:

```java
Jogo jogo = new Truco(true, false);
```

Os parâmetros controlam, respectivamente:

- `viraCarta`: define se uma carta será virada para determinar as manilhas
- `baralhoVazio`: define se cartas específicas serão removidas do baralho

Também é possível informar um terceiro parâmetro para ativar o uso de coringa quando não houver vira:

```java
Jogo jogo = new Truco(false, false, true);
```

## Estrutura do projeto

```text
src/main/java/br/frazao/
├── Aplicacao.java                 # Classe principal
└── dominio/
    ├── elementos/                 # Cartas, baralhos, números e naipes
    ├── jogo/                      # Abstrações gerais de jogo, mesa e jogada
    └── truco/                     # Regras e entidades específicas do truco
```

Principais classes:

- `Truco`: coordena a partida e o placar
- `Mao`: distribui as cartas e controla as jogadas de uma mão
- `MesaTruco`: organiza os jogadores em uma mesa circular
- `JogadorTruco`: representa um jogador e seu time
- `JogadaTruco`: representa uma carta jogada e possíveis apostas
- `Baralho`: cria e manipula os conjuntos de cartas
- `Carta`: representa uma carta com fundo, número e naipe

## Diagrama de classes

O diagrama visual do projeto está disponível em [diagrama de classe.png](diagrama%20de%20classes/diagrama%20de%20classe.png).

## Dependências

- Jansi 1.11, declarada no [pom.xml](pom.xml)

## Especificações JML

As classes e os métodos do pacote `br.frazao.dominio.elementos` incluem contratos
JML para pré-condições, pós-condições, efeitos (`assignable`), invariantes e
exceções. Também há especificações com quantificadores, campos de modelo e
especificações de laço. As anotações ficam em comentários JML e não alteram a
execução normal do programa.

### Verificando com o OpenJML

Com o [OpenJML](https://www.openjml.org/) instalado (testado com a versão 21.0.29)
e no `PATH`, execute na raiz do projeto:

```bash
openjml --esc --check-feasibility=precondition,exit --exclude="br.frazao.dominio.elementos.CaracteristicaCarta.valoresOrdenados,br.frazao.dominio.elementos.CaracteristicaCarta.getAntes,br.frazao.dominio.elementos.CaracteristicaCarta.getDepois" -sourcepath src/main/java src/main/java/br/frazao/dominio/elementos/Encartavel.java src/main/java/br/frazao/dominio/elementos/Descartavel.java src/main/java/br/frazao/dominio/elementos/ConjuntoCartas.java src/main/java/br/frazao/dominio/elementos/AbstractConjuntoCartas.java src/main/java/br/frazao/dominio/elementos/Baralho.java src/main/java/br/frazao/dominio/elementos/CaracteristicaCarta.java src/main/java/br/frazao/dominio/elementos/Carta.java src/main/java/br/frazao/dominio/elementos/Descritivel.java src/main/java/br/frazao/dominio/elementos/Fundo.java src/main/java/br/frazao/dominio/elementos/Naipe.java src/main/java/br/frazao/dominio/elementos/Numero.java src/main/java/br/frazao/dominio/elementos/Ordenavel.java src/main/java/br/frazao/dominio/elementos/Sequencial.java
```

Se tudo estiver provado, o comando termina sem imprimir nada (leva pouco mais de
um minuto). Para ver o resultado de cada método, acrescente `--progress`.

O que cada opção faz:

- `--esc`: verificação estática. Para cada método, o provador (z3) tenta
  demonstrar, para qualquer entrada que satisfaça o `requires`, que o código
  cumpre o `ensures`, só altera o que o `assignable` permite, só lança as
  exceções de `signals_only` e preserva os invariantes.
- `--check-feasibility=precondition,exit`: confere que a prova não passa "por
  vazio". `precondition` verifica se as pré-condições e invariantes não são
  contraditórios; `exit` verifica se o fim de cada método é alcançável. Se o
  provador assumir fatos contraditórios no meio do método (por exemplo, por uma
  especificação de biblioteca mal modelada), qualquer coisa depois deles seria
  "provada" sem garantir nada.
- `--exclude=...`: deixa de fora da prova os métodos de `CaracteristicaCarta`
  que usam reflexão (`getEnumConstants`) e `Arrays.sort` com `Comparator`, para
  os quais o OpenJML não tem especificação. Como são métodos de interface, não
  podem ser marcados com `skipesc`.
- `-sourcepath src/main/java`: onde procurar as demais classes usadas.
- A ordem dos arquivos importa: `Encartavel`, `Descartavel` e `ConjuntoCartas`
  precisam vir antes de `AbstractConjuntoCartas`. Caso contrário, um bug do
  OpenJML com interfaces genéricas gera um falso erro de "name clash".

### Resultado

- 55 métodos provados, sem avisos e com caminhos alcançáveis (12 deles são
  métodos de interface, em que se verifica a boa formação da especificação).
- 22 métodos fora da prova automática: 18 marcados com `skipesc` no código e 4
  excluídos pelo `--exclude`.

Cada `skipesc` tem um comentário `// Fora da prova (skipesc): ...` com o motivo.
Em resumo, são métodos que dependem de recursos da biblioteca Java que o OpenJML
não consegue verificar: `Stream` e lambdas, `List.remove`/`removeAll`,
`String.format`, `Object.toString` e `hashCode`, além de `Baralho.getCarta(Carta)`,
em que o uso de dois `Optional` na mesma prova faz o OpenJML assumir fatos
contraditórios (o que foi detectado com `--check-feasibility=exit`).

Para inspecionar a viabilidade com mais detalhe (cada `return`, `throw`, desvio
de `if` e chamada), use
`--check-feasibility=precondition,exit,return,throw,if,call`. Os pontos
inalcançáveis que essa opção ainda aponta ficam dentro das especificações da
biblioteca Java (por exemplo, o caso de exceção de `Arrays.asList`), não no
código do projeto.

### Passos futuros

Fora do escopo da disciplina, que é a verificação estática com JML:

- Teste de execução para os 22 métodos fora da prova automática, conferindo na
  prática cada cláusula da sua especificação (`ensures`, `signals_only`,
  `assignable`). Daria evidência, não prova.
- Reescrever com laços os métodos que usam `Stream` e lambdas, para que o
  OpenJML consiga prová-los.
- Usar o modo de verificação em tempo de execução do OpenJML (`--rac`). Ele foi
  testado, mas a versão 21.0.29 não consegue compilar este projeto: apresenta
  erros internos e não encontra os campos de modelo declarados nas interfaces
  (`posicao`, `estado`, `conteudo`).
- Especificar com JML as regras do jogo, além das cartas e do baralho.
