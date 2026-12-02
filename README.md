# Doe+ — Backend

Backend da implementação inicial de uma proposta maior para a plataforma Doe+, desenvolvido com Java e Spring Boot. O projeto materializa parte da ideia original, disponibilizando uma API REST para gerenciamento de campanhas de doação de sangue e inscrições de doadores.

## Sobre o projeto

O Doe+ busca facilitar a divulgação de campanhas de doação de sangue e aproximar potenciais doadores dos locais de coleta.

Esta implementação representa uma etapa prática da proposta, com funcionalidades de cadastro, consulta, atualização e exclusão de campanhas, além do gerenciamento de inscrições.

Este repositório contém exclusivamente o backend da aplicação.

## Tecnologias utilizadas

- **Java 21:** linguagem de programação utilizada no desenvolvimento.
- **Spring Boot:** framework para construção da aplicação e disponibilização da API REST.
- **Spring Data JPA:** integração com o banco de dados e gerenciamento da persistência.
- **Maven:** gerenciamento de dependências e construção do projeto.
- **H2 Database:** banco de dados utilizado durante o desenvolvimento.
- **Bean Validation:** validação dos dados recebidos pela API.

## Funcionalidades

- Cadastro de campanhas de doação de sangue.
- Consulta e listagem de campanhas.
- Atualização de informações das campanhas.
- Exclusão de campanhas, respeitando as regras de integridade dos dados.
- Cadastro de inscrições de doadores nas campanhas.
- Consulta e gerenciamento das inscrições.
- Validação de dados recebidos pela API.
- Tratamento de erros e respostas HTTP.

## Arquitetura e organização

O projeto utiliza uma organização em camadas, separando as responsabilidades da aplicação.

```text
src/
└── main/
    ├── java/
    │   └── br/com/doemais/
    │       ├── controller/
    │       ├── entity/
    │       ├── repository/
    │       ├── service/
    │       └── ...
    └── resources/
        └── application.properties
```

### Responsabilidades das camadas

- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints da API.
- **Entity:** representa as entidades e estruturas persistidas no banco de dados.
- **Repository:** realiza operações de acesso e consulta aos dados.
- **Service:** concentra as regras de negócio e a lógica da aplicação.
- **Resources:** contém configurações e recursos necessários para a execução.

## Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- Java Development Kit (JDK) 21.
- Maven (ou utilizar o Maven Wrapper, caso disponível no projeto).
- IntelliJ IDEA ou outra IDE compatível com Java.

## Como executar o projeto

### 1. Clonar o repositório

```bash
git clone https://github.com/flavinhogs/doemais-backend
```

### 2. Acessar a pasta do projeto

```bash
cd doemais-backend
```

### 3. Executar a aplicação

Caso o projeto utilize o Maven Wrapper no Windows:

```bash
.\mvnw.cmd spring-boot:run
```

Ou, com Maven instalado:

```bash
mvn spring-boot:run
```

Também é possível abrir o projeto no IntelliJ IDEA e executar a classe principal da aplicação.

Após a inicialização, a API estará disponível em:

```text
http://localhost:8080
```

## Endpoints da API

A aplicação disponibiliza endpoints REST para gerenciamento de campanhas e inscrições.

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| GET | `/api/campanhas` | Lista as campanhas |
| GET | `/api/campanhas/{id}` | Consulta uma campanha |
| POST | `/api/campanhas` | Cadastra uma campanha |
| PUT | `/api/campanhas/{id}` | Atualiza uma campanha |
| DELETE | `/api/campanhas/{id}` | Exclui uma campanha |
| GET | `/api/inscricoes` | Lista as inscrições |
| GET | `/api/inscricoes/{id}` | Consulta uma inscrição |
| POST | `/api/inscricoes` | Cadastra uma inscrição |
| DELETE | `/api/inscricoes/{id}` | Exclui uma inscrição |

## Regras de negócio

O backend implementa algumas regras para preservar a consistência das informações:

- Não permite cadastrar campanhas com dados inválidos.
- Não permite reduzir a quantidade de vagas para um valor inferior ao número de inscrições existentes.
- Não permite excluir campanhas que possuam inscrições vinculadas.
- Retorna respostas HTTP adequadas para situações de sucesso e erro.

## Integração com o frontend

O backend se comunica com o frontend por meio de requisições HTTP, utilizando JSON para troca de informações.

O frontend foi desenvolvido com Angular e consome os endpoints disponibilizados por esta API.

Durante o desenvolvimento local:

- Backend: `http://localhost:8080`
- Frontend: `http://localhost:4200`

A comunicação entre as aplicações é permitida por meio da configuração de CORS no backend.

**Repositório do frontend:**  
https://github.com/flavinhogs/doemais-frontend

## Melhorias futuras

Como possibilidades de evolução do projeto, estão previstas:

- Implementação de autenticação e autorização para a área administrativa.
- Ampliação dos mecanismos de segurança.
- Desenvolvimento de testes automatizados.
- Evolução da estrutura de dados e das funcionalidades.
- Melhorias na configuração para ambientes de produção.

## Contexto acadêmico

O Doe+ foi desenvolvido como parte de uma proposta acadêmica de desenvolvimento de software, com o objetivo de aplicar conhecimentos de programação, desenvolvimento backend, integração de sistemas e construção de APIs REST.

O projeto representa uma implementação inicial de uma ideia maior, que poderá receber novas funcionalidades e evoluções ao longo do tempo.
## Desenvolvedor: Flávio Gonçalves da Silva
