# GameFinder - Backend API (HATEOAS)

Este é o repositório da API REST do projeto **GameFinder**, desenvolvida para o fornecimento de dados estruturados de jogos, gêneros e plataformas. A aplicação utiliza o ecossistema Spring Boot com persistência de dados em banco de dados em memória H2, aplicando os conceitos de hipermídia através do padrão **HATEOAS** para permitir uma navegação dinâmica e desacoplada por parte do cliente (Front-end).

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.x**
- **Spring Web** (Construção de endpoints REST)
- **Spring Data JPA** (Abstração de persistência de dados e ORM)
- **Spring HATEOAS** (Adição de links de hipermídia e guias de navegação)
- **H2 Database** (Banco de dados em memória ideal para testes e desenvolvimento ágil)
- **Maven** (Gerenciador de dependências e automação de build)

---

## 🛠️ Funcionalidades e Regras de Negócio

- **Listagem Paginada de Jogos:** Endpoint principal que retorna os jogos cadastrados com suporte a paginação e links de controle (`first`, `self`, `next`, `last`).
- **Navegação por Hipermídia (HATEOAS):** Cada recurso retornado inclui links dinâmicos para detalhes do jogo, listagem de jogos do mesmo gênero, jogos da mesma plataforma e ações contextuais (como gerenciamento de lista de desejos).
- **Carga de Dados Automática:** Inicialização do banco de dados em memória populado via script `data.sql` para testes imediatos da interface.

---

## 🌐 Endpoints Principais da API

A API responde por padrão no endereço `http://localhost:8080`. Os principais recursos disponíveis são:

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| **GET** | `/games` | Retorna a lista paginada de todos os jogos com links HATEOAS |
| **GET** | `/games/{id}` | Retorna os detalhes de um jogo específico |
| **GET** | `/games/genres/{genreId}` | Filtra e retorna jogos baseados em um gênero específico |
| **GET** | `/games/platforms/{platformId}` | Filtra e retorna jogos baseados em uma plataforma específica |

---

## 📂 Estrutura do Banco de Dados (Modelos)

O ecossistema de dados está estruturado em torno do relacionamento entre três entidades principais:

1. **Game (Jogo):** Contém informações como título, descrição, data de lançamento, avaliação, URLs de capas/backgrounds e estado na lista de desejos.
2. **Genre (Gênero):** Classificação do jogo (ex: *Strategy*, *Action*, *Adventure*).
3. **Platform (Plataforma):** Console ou ambiente onde o jogo é executado (ex: *PC*, *PlayStation 4*, *Nintendo Switch*).

---

## ⚙️ Como Executar o Projeto Localmente

### Pré-requisitos
- Ter o **JDK 17** (ou superior) instalado.
- Ter o **Maven** configurado (ou utilizar o wrapper `./mvnw` incluso).

### Passos para Execução
1. Clone este repositório para sua máquina local.
2. Abra o projeto na sua IDE de preferência (recomendado **IntelliJ IDEA**).
3. Aguarde o Maven baixar todas as dependências especificadas no `pom.xml`.
4. Localize a classe principal `HateoasApplication.java`.
5. Execute a aplicação (botão **Run/Play** na IDE).
6. O servidor Tomcat iniciará na porta **8080**. Você poderá validar o JSON gerado acessando `http://localhost:8080/games` no seu navegador.

---

## 👥 Integrantes do projeto

- **Nome:** Guilherme de Andrade Martini — **RM:** 566087
- **Nome:** Raphael Gomes Mancera — **RM:** 562279
