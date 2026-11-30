# Orientação a Objetos em Java: classes, objetos e métodos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)

Lista com 50 exercícios resolvidos de introdução à Orientação a Objetos em Java: criação de classes e objetos, métodos com retorno, métodos com parâmetros, métodos `void` e objetos passados como parâmetro (tipo de referência).

## Organização do projeto

```
exercicios-poo-java/
├── src/
│   ├── dominio/   # classes principais: entidades e classes auxiliares (25 classes)
│   └── test/      # classes de teste, cada uma com seu método main (50 classes)
└── README.md
```

- O `static` aparece apenas no método `main` dos testes; as classes de `dominio` não usam `static`.
- Os atributos são `public` para que os testes, que ficam em outro pacote, consigam preenchê-los diretamente.
- Cada entidade é uma única classe, que vai ganhando métodos ao longo da lista. O `Carro` do exercício 3, por exemplo, recebe novos métodos nos exercícios 16, 23, 24, 35, 38 e 39. Cada método traz um comentário com o número do exercício.
- Os testes seguem o padrão `EntidadeTest01`, `EntidadeTest02`... e o comentário no topo de cada um indica o exercício.

## Exercícios

### Parte 1: Classes, atributos e objetos

| Nº | Exercício | Classe | Teste |
|----|-----------|--------|-------|
| 01 | Classe Estudante | `Estudante` | `EstudanteTest01` |
| 02 | Classe Professor | `Professor` | `ProfessorTest01` |
| 03 | Classe Carro | `Carro` | `CarroTest01` |
| 04 | Classe Produto | `Produto` | `ProdutoTest01` |
| 05 | Classe Livro | `Livro` | `LivroTest01` |
| 06 | Classe Celular | `Celular` | `CelularTest01` |
| 07 | Classe ContaBancaria | `ContaBancaria` | `ContaBancariaTest01` |
| 08 | Classe Animal | `Animal` | `AnimalTest01` |
| 09 | Classe Filme | `Filme` | `FilmeTest01` |
| 10 | Classe Aluno | `Aluno` | `AlunoTest01` |

### Parte 2: Métodos com return

| Nº | Exercício | Método | Teste |
|----|-----------|--------|-------|
| 11 | Média do aluno | `Aluno.calcularMedia()` | `AlunoTest02` |
| 12 | Verificar aprovação | `Aluno.isAprovado()` | `AlunoTest03` |
| 13 | Situação do aluno | `Aluno.getSituacao()` | `AlunoTest04` |
| 14 | Produto com valor total | `Produto.calcularValorTotal()` | `ProdutoTest02` |
| 15 | Produto caro ou barato | `Produto.verificarCategoria()` | `ProdutoTest03` |
| 16 | Carro antigo ou novo | `Carro.verificarIdadeDoCarro()` | `CarroTest02` |
| 17 | Conta bancária com saldo positivo | `ContaBancaria.temSaldo()` | `ContaBancariaTest02` |
| 18 | Livro grande ou pequeno | `Livro.verificarTamanho()` | `LivroTest02` |
| 19 | Filme longo ou curto | `Filme.isFilmeLongo()` | `FilmeTest02` |
| 20 | Celular premium | `Celular.isPremium()` | `CelularTest02` |

### Parte 3: Métodos com passagem de parâmetro

| Nº | Exercício | Método | Teste |
|----|-----------|--------|-------|
| 21 | Aplicar desconto em produto | `Produto.aplicarDesconto(double)` | `ProdutoTest04` |
| 22 | Aumentar preço do produto | `Produto.aumentarPreco(double)` | `ProdutoTest05` |
| 23 | Verificar multa do carro | `Carro.isMultado(int)` | `CarroTest03` |
| 24 | Mensagem da multa | `Carro.gerarMensagemMulta(int)` | `CarroTest04` |
| 25 | Verificar maioridade | `Pessoa.isMaiorDeIdade(int)` | `PessoaTest01` |
| 26 | Verificar limite de saque | `ContaBancaria.podeSacar(double)` | `ContaBancariaTest03` |
| 27 | Calcular frete do produto | `Produto.calcularFrete(double)` | `ProdutoTest06` |
| 28 | Verificar bônus do funcionário | `Funcionario.calcularBonus(double)` | `FuncionarioTest01` |
| 29 | Verificar temperatura | `Termometro.passouDoLimite(double)` | `TermometroTest01` |
| 30 | Verificar estoque mínimo | `Produto.estoqueBaixo(int)` | `ProdutoTest07` |

### Parte 4: Métodos void

| Nº | Exercício | Método | Teste |
|----|-----------|--------|-------|
| 31 | Imprimir dados do estudante | `ImpressoraEstudante.imprime(Estudante)` | `ImpressoraEstudanteTest01` |
| 32 | Imprimir dados do carro | `ImpressoraCarro.imprime(Carro)` | `ImpressoraCarroTest01` |
| 33 | Imprimir dados do produto | `ImpressoraProduto.imprime(Produto)` | `ImpressoraProdutoTest01` |
| 34 | Mensagem de aprovação | `Aluno.imprimirSituacao()` | `AlunoTest05` |
| 35 | Mensagem de multa | `Carro.imprimirMulta(int)` | `CarroTest05` |
| 36 | Depositar na conta | `ContaBancaria.depositar(double)` | `ContaBancariaTest04` |
| 37 | Sacar da conta | `ContaBancaria.sacar(double)` | `ContaBancariaTest05` |
| 38 | Aumentar velocidade do carro | `Carro.acelerar(double)` | `CarroTest06` |
| 39 | Frear o carro | `Carro.frear(double)` | `CarroTest07` |
| 40 | Atualizar nota do aluno | `Aluno.atualizarNotas(double, double)` | `AlunoTest06` |

### Parte 5: Tipo de referência como parâmetro

| Nº | Exercício | Método | Teste |
|----|-----------|--------|-------|
| 41 | Cadastrar estudante | `CadastroEstudante.cadastrar(...)` | `CadastroEstudanteTest01` |
| 42 | Cadastrar carro | `CadastroCarro.cadastrar(...)` | `CadastroCarroTest01` |
| 43 | Cadastrar produto | `CadastroProduto.cadastrar(...)` | `CadastroProdutoTest01` |
| 44 | Comparar dois alunos | `ComparadorAluno.retornarAlunoComMaiorMedia(Aluno, Aluno)` | `ComparadorAlunoTest01` |
| 45 | Comparar dois produtos | `ComparadorProduto.retornarProdutoMaisCaro(Produto, Produto)` | `ComparadorProdutoTest01` |
| 46 | Transferir dinheiro entre contas | `Banco.transferir(ContaBancaria, ContaBancaria, double)` | `BancoTest01` |
| 47 | Trocar velocidades entre carros | `Oficina.trocarVelocidades(Carro, Carro)` | `OficinaTest01` |
| 48 | Alterar preço de produto por referência | `Promocao.aplicarDesconto(Produto, double)` | `PromocaoTest01` |
| 49 | Atualizar situação do aluno | `Secretaria.atualizarAluno(Aluno, double, double)` | `SecretariaTest01` |
| 50 | Sistema completo simples | `CadastroCarro` + `ImpressoraCarro.imprimir(Carro, int)` | `SistemaCarroTest01` |

## Aprendizados

- A classe é o molde e o objeto é criado com `new`; cada objeto guarda os seus próprios valores.
- `this` se refere ao objeto que chamou o método.
- Um método com `return` devolve um valor para quem o chamou; um método `void` executa uma ação (imprimir ou alterar atributos) e não devolve nada.
- `return saldo > 0;` já devolve `true` ou `false`, sem precisar de `if`.
- Métodos podem reaproveitar outros: `isAprovado()` usa `calcularMedia()`, `sacar()` usa `podeSacar()` e `Banco.transferir()` usa `sacar()` e `depositar()`.
- Quando um objeto é passado como parâmetro, o método recebe a referência dele. Por isso as alterações feitas por `Oficina`, `Promocao`, `Banco` e `Secretaria` aparecem no objeto original.
- `Produto.aplicarDesconto()` (exercício 21) só calcula e retorna o novo preço; `Promocao.aplicarDesconto()` (exercício 48) altera o preço do produto.

## Como executar

**Pré-requisito:** JDK 8 ou superior (testado com o JDK 21).

### Pela IDE (IntelliJ, NetBeans, Eclipse ou VS Code)

1. Crie um projeto Java e copie as pastas `dominio` e `test` para a pasta de código-fonte (`src`, ou `src/main/java` em projetos Maven).
2. Abra a classe de teste desejada no pacote `test` e execute o método `main`.

### Pelo terminal

```bash
cd exercicios-poo-java
javac -encoding UTF-8 -d out src/dominio/*.java src/test/*.java
java -cp out test.SistemaCarroTest01
```

Troque `SistemaCarroTest01` pelo nome do teste que quiser executar.

## Exemplo de saída

```
$ java -cp out test.SistemaCarroTest01
--------------------
Nome: Fusca
Modelo: 1300
Ano: 1975
Velocidade atual: 70.0 km/h
Limite da via: 80 km/h
Situação: Não passou do limite da via
--------------------
Nome: Onix
Modelo: LTZ
Ano: 2023
Velocidade atual: 95.0 km/h
Limite da via: 80 km/h
Situação: Passou do limite da via
```

## Autor

Desenvolvido por **Gustavo Steferson de Souza Rocha**, estudante de Análise e Desenvolvimento de Sistemas.
