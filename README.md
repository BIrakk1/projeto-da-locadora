# Sistema de Locação de Veículos

**Universidade de Pernambuco — Campus Garanhuns**  
**Curso:** Licenciatura em Computação  
**Disciplina:** Programação II — 2026.2  
**Professor:** Victor Ferreira  
**Grupo:** Grupo 3

## 1. Identificação e prazos

| Marco | Prazo | Entrega esperada |
|---|---|---|
| Divulgação do GitHub | **23/11/2026** | Repositório público, integrantes identificados, README inicial, estrutura e commit de desenvolvimento |
| Entrega definitiva | **02/12/2026, até 23h59** | Código, documentação e tag `entrega-2026-12-02` |
| Apresentação | **07/12/2026** | Demonstração, explicação técnica e arguição individual |

**Link do repositório:** https://github.com/BIrakk1/projeto-da-locadora  
**Commit da entrega (hash):** `[preencher após a entrega]`  
**Tag da entrega:** `entrega-2026-12-02`

## 2. Objetivo

Desenvolver uma aplicação Java para cadastrar clientes e veículos, registrar locações e devoluções, consultar informações e calcular valores conforme regras específicas para carros e motocicletas. O sistema deve demonstrar classes, encapsulamento, herança, abstração, polimorfismo, interfaces e tratamento de exceções.

## 3. Equipe, responsabilidades e contribuições

| Integrante | GitHub | Responsabilidades planejadas | Entregas efetivamente realizadas | Evidências (commits/PRs) |
|---|---|---|---|---|
| Ubirajara Barbosa | @BIrakk1 | RF01 – Cadastro de veículos + validações de cadastro, GitHub/README e implementação e validação dos RF. | Implementação do cadastro de veículos e validação de placas; desenvolvimento da interface de cálculo; aprimoramento das validações e normalização das buscas; correção da integração do cadastro de clientes; implementação da persistência de veículos, clientes e locações com SQLite/JDBC; atualização da documentação e realização de testes gerais do sistema. | [7268839](https://github.com/BIrakk1/projeto-da-locadora/commit/726883950d4d2d23910d058d9d5bc35520cfc664), [d112f35](https://github.com/BIrakk1/projeto-da-locadora/commit/d112f35836b68799d172f00e9818344889cd159c), [dccf401](https://github.com/BIrakk1/projeto-da-locadora/commit/dccf40162e1b50560e4127193fbd0ad7c99c7bf5), [332f8f7](https://github.com/BIrakk1/projeto-da-locadora/commit/332f8f74b386d2abbdaa703497c4993b7936f5f0), [0c9a301](https://github.com/BIrakk1/projeto-da-locadora/commit/0c9a30155fee4acd8055f4dc051c05427b6ff16c), [e1096ef](https://github.com/BIrakk1/projeto-da-locadora/commit/e1096efbda7ef02d5aa80b16f0c0fe7403893cc3), [a6ef3a9](https://github.com/BIrakk1/projeto-da-locadora/commit/a6ef3a9108a6db467c3c52e8fce2f9f995b16d58), [6fd4cab](https://github.com/BIrakk1/projeto-da-locadora/commit/6fd4cab63ddaee04f38794d686819f30b8136c9e), [6d061be](https://github.com/BIrakk1/projeto-da-locadora/commit/6d061be4f084f9910d096a4456c3b16b7a9cb1af), [483e2dc](https://github.com/BIrakk1/projeto-da-locadora/commit/483e2dce24c1289eb08744d8f3f943e4b473dabe), [8c2e241](https://github.com/BIrakk1/projeto-da-locadora/commit/8c2e241d5a8337b993950a630917679adbccef74), [6bd15d9](https://github.com/BIrakk1/projeto-da-locadora/commit/6bd15d953aeadbb67a91dc3c82381fa90038981a), [59aaf5f](https://github.com/BIrakk1/projeto-da-locadora/commit/59aaf5fe3f4fab8b466b3c89668accbb4d5001ed), [2453cdf](https://github.com/BIrakk1/projeto-da-locadora/commit/2453cdfb0f4cb2cbdb4bf948fe8126984733434b) |
| Marcos Roberto | @marcosbrandao-cmyk | Testes e validações do sistema; RF07 – Consulta de locações. | Implementação da classe Locacao e suas validações; implementação da consulta de locações (RF07); desenvolvimento dos testes gerais dos requisitos funcionais e dos testes de persistência com SQLite; atualização dos casos de teste e registro dos resultados das verificações. | [RF07](https://github.com/BIrakk1/projeto-da-locadora/commit/b17b3da) · [Classe Locacao](https://github.com/BIrakk1/projeto-da-locadora/commit/763f1a0) · [Testes gerais](https://github.com/BIrakk1/projeto-da-locadora/commit/6763b80) · [Testes SQLite](https://github.com/BIrakk1/projeto-da-locadora/commit/f2e719a) · [Casos de teste](https://github.com/BIrakk1/projeto-da-locadora/commit/4d09733) |
| William Gabriel | @williamfausto-prog | RF02 – Cadastro de clientes; RF05 – Cálculo polimórfico dos valores das locações. | Implementação do gerenciamento e integração do cadastro de clientes à classe Locadora, incluindo as operações relacionadas ao RF02; implementação dos cálculos polimórficos dos valores das locações para carros e motocicletas, conforme as regras de negócio do RF05. | [Gerenciamento de clientes](https://github.com/BIrakk1/projeto-da-locadora/commit/e282acb) · [Integração do cadastro](https://github.com/BIrakk1/projeto-da-locadora/commit/1ac848f) · [Cálculos polimórficos](https://github.com/BIrakk1/projeto-da-locadora/commit/4e51046) |
| José Diego | @Diego11844 | RF06 – Devolução de veículos. | Implementação do controle de devolução de veículos, incluindo a lógica para encerrar locações e atualizar a disponibilidade dos veículos. | [Implementação do RF06](https://github.com/BIrakk1/projeto-da-locadora/commit/9db5b13) |
| Jonas Marques | Jasqueno | RF03 - Consulta de veículos e RF04 - Registro de locações | Implementação da consulta de veículos por placa e por disponibilidade (RF03); registro de locações com validação de cliente, veículo e dias, cálculo do valor e atualização da disponibilidade (RF04); criação da exceção VeiculoIndisponivelException; correção para bloquear cliente e veículo não cadastrados. | [c5ef87b](https://github.com/BIrakk1/projeto-da-locadora/commit/c5ef87bfbec5880c6221f4554a29e0afb33be68a), [e8b48ea](https://github.com/BIrakk1/projeto-da-locadora/commit/e8b48eaf605e563102754207db501c875bed8229), [4170de5](https://github.com/BIrakk1/projeto-da-locadora/commit/4170de5bcccadfd37ab7caea1dfd271e6c66165e), [4ee781f](https://github.com/BIrakk1/projeto-da-locadora/commit/4ee781f8861bb72f3b43ddc79a47af8145b744bb) |

## 4. Funcionalidades obrigatórias

Atualizar o status somente após implementar e verificar cada requisito.

- [X] **RF01** — Cadastro de carros e motocicletas sem placa duplicada.
- [X] **RF02** — Cadastro de clientes com identificador único e CPF sem duplicidade.
- [x] **RF03** — Listagem e consulta de veículos por placa e disponibilidade.
- [x] **RF04** — Registro de locação com cliente, veículo disponível e dias válidos.
- [X] **RF05** — Cálculo polimórfico: carro (diária × dias + R$ 40,00); motocicleta (diária × dias, com 10% de desconto a partir de sete dias).
- [x] **RF06** — Devolução e liberação do veículo.
- [x] **RF07** — Consulta de locações com valor e situação.

### 4.1 Conceitos de POO a demonstrar

- [X] Classes, objetos, métodos e construtores.
- [X] Encapsulamento, validação de estado e uso pertinente de `this`.
- [X] Herança entre tipos de veículos.
- [X] Classe abstrata e método abstrato.
- [x] Sobrescrita e polimorfismo em operação efetiva.
- [x] Interface Java declarada com `interface` e implementada com `implements`.
- [X] Tratamento de exceções com `try`, `catch`, `throw` e exceção personalizada.

## 5. Funcionalidades bônus (opcionais)

- [x] **Banco de dados (+0,5)**: integração funcional com banco relacional, armazenamento e recuperação dos registros, persistência entre execuções e instruções de configuração.

**Observação:** a interface Java exigida no código é diferente da interface gráfica bônus. Os bônus são independentes e a nota total é limitada a 10,0.

## 6. Tecnologias e organização

| Item | Escolha do grupo |
|---|---|
| Versão do JDK | Java 25 (OpenJDK) |
| IDE | IntelliJ IDEA |
| Organização de pacotes | aplicacoes, entidades, excecoes, interfaces, principal e banco |
| Banco de dados (se houver) | SQLite (JDBC) |
| Interface gráfica (se houver) | Não implementado |

Estrutura:

```text
.
├── README.md
├── CONTRIBUTING.md
├── .gitignore
├── .github/
│   └── pull_request_template.md
├── database/
│   └── .gitkeep
├── docs/
│   ├── CASOS_DE_TESTE.md
│   └── MODELAGEM.md
├── lib/
│   └── sqlite-jdbc-3.54.1.0.jar
├── src/
│   ├── aplicacoes/
│   │   └── Locadora.java
│   ├── banco/
│   │   ├── Conexao.java
│   │   └── dao/
│   │       ├── ClienteDAO.java
│   │       ├── LocacaoDAO.java
│   │       └── VeiculoDAO.java
│   ├── entidades/
│   │   ├── Carro.java
│   │   ├── Cliente.java
│   │   ├── Locacao.java
│   │   ├── Motocicleta.java
│   │   └── Veiculo.java
│   ├── excecoes/
│   │   ├── VeiculoIndisponivelException.java
│   │   └── VeiculoJaCadastradoException.java
│   ├── interfaces/
│   │   └── Calculavel.java
│   └── principal/
│       └── Main.java
└── testes/
    ├── TesteCompleto.java
    └── TesteTodosRFs.java
```

## 7. Como compilar e executar

**Pré-requisitos:**
- JDK 25 (OpenJDK) instalado.
- IntelliJ IDEA ou outra IDE compatível com Java.
- Driver JDBC do SQLite disponível na pasta `lib/` do projeto.

**Passo 1 — Clonar o repositório:**

```bash
git clone https://github.com/BIrakk1/projeto-da-locadora.git
cd projeto-da-locadora
```

**Passo 2 — Configurar o projeto:**

Abra o projeto no IntelliJ IDEA e configure o JDK 25.

Adicione o arquivo `lib/sqlite-jdbc-3.54.1.0.jar` às dependências do módulo:
- Acesse `File > Project Structure > Modules > Dependencies`.
- Clique em `+` e selecione `JARs or Directories`.
- Escolha o arquivo localizado em `lib/`.
- Confirme a inclusão da biblioteca.

**Passo 3 — Executar o sistema:**

Localize a classe `Main.java`, no pacote `principal`, e execute o método `main()`.

Na inicialização, o sistema verifica e cria as tabelas necessárias no banco SQLite, caso ainda não existam, e carrega os registros previamente armazenados.

**Passo 4 — Utilizar o sistema:**

Utilize as opções apresentadas no menu do terminal para cadastrar veículos e clientes, consultar registros, realizar locações e efetuar devoluções.

**Persistência dos dados:**

Os dados são armazenados localmente no arquivo `locadora.db`, criado no diretório de execução da aplicação. Os registros permanecem salvos mesmo após o encerramento do programa.

## 8. Casos de teste e limitações

Os cenários, procedimentos e resultados dos testes estão documentados em [`docs/CASOS_DE_TESTE.md`](docs/CASOS_DE_TESTE.md).

Os arquivos utilizados para executar os testes são:

- [`testes/TesteTodosRFs.java`](testes/TesteTodosRFs.java) — testes gerais dos requisitos funcionais RF01 a RF07.
- [`testes/TesteCompleto.java`](testes/TesteCompleto.java) — testes dos cenários funcionais e validações complementares.
- [`testes/principal/TesteBancoDados.java`](testes/principal/TesteBancoDados.java) — testes de conexão, cadastro, consulta, atualização e persistência no banco SQLite.

**Limitações conhecidas:**

Nenhuma limitação identificada após os testes realizados.

## 9. Histórico de colaboração

Padrão obrigatório sugerido para as mensagens: **Conventional Commits**, detalhado em [`CONTRIBUTING.md`](CONTRIBUTING.md).

```text
feat(veiculos): implementa cadastro com validacao de placa
fix(locacao): impede locacao de veiculo indisponivel
docs(readme): registra responsabilidades e instrucoes de execucao
refactor(calculo): separa regras de carros e motos
test(locacao): adiciona verificacao de dias invalidos
```

**Atenção:** a quantidade de commits não equivale, por si só, à contribuição. Serão examinadas a relevância das mudanças e a atribuição correta dos autores. Evitar reescrever o histórico de contribuições, especialmente após a entrega.

## 10. Versão final da avaliação

Ao concluir o trabalho, criar a tag sobre o commit da versão avaliada:

```bash
git tag entrega-2026-12-02
git push origin entrega-2026-12-02
git rev-parse HEAD
```

Registrar no início deste README o hash produzido pelo último comando. A tag deverá apontar para o código efetivamente entregue até **02/12/2026, 23h59**.

---

**Referências de convenções:** [Conventional Commits 1.0.0](https://www.conventionalcommits.org/pt-br/v1.0.0/) · [Documentação do GitHub](https://docs.github.com/)
