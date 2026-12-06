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
JML para pré-condições, pós-condições, efeitos, invariantes e exceções. Também
há especificações com quantificadores e de laço. As anotações ficam em
comentários JML e não alteram a execução normal do programa.

Com o OpenJML instalado, as fontes desse pacote podem ser verificadas com:

```bash
openjml --esc -sourcepath src/main/java src/main/java/br/frazao/dominio/elementos/*.java
```
