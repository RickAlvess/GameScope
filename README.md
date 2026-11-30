# GameScope — Competitive Gaming Performance Tracker

Sistema de gerenciamento de jogadores e partidas competitivas, desenvolvido em Java como projeto acadêmico da disciplina de Programação Orientada a Objetos (POO).

O GameScope permite cadastrar jogadores, registrar partidas, acompanhar resultados e consultar estatísticas individuais. Também possui integração com a API pública OpenDota para consultar partidas profissionais recentes de Dota 2.

## 1. Funcionalidades

### Gerenciamento de jogadores
- Cadastrar jogadores.
- Listar todos os jogadores.
- Consultar jogador pelo ID.
- Atualizar informações de jogadores.
- Excluir jogadores.

### Gerenciamento de partidas
- Registrar partidas vinculadas a jogadores.
- Listar todas as partidas.
- Consultar partidas de um jogador específico.
- Atualizar informações de partidas.
- Excluir partidas.

### Estatísticas
- Consultar o desempenho individual de um jogador.
- Visualizar total de partidas.
- Contabilizar vitórias e derrotas.
- Calcular a taxa de vitória (Win Rate).

### Integração com API externa
- Consultar partidas profissionais recentes de Dota 2.
- Exibir identificação da partida, equipes, pontuação, vencedor e data.
- Utilizar a API pública OpenDota, sem necessidade de chave de acesso.

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem e versão de compatibilidade |
| Maven | Gerenciamento de dependências e compilação |
| MySQL 8 | Banco de dados relacional |
| JDBC | Conexão e operações com o banco |
| MySQL Connector/J 9.5.0 | Driver de conexão MySQL |
| dotenv-java 3.2.0 | Leitura das variáveis de ambiente |
| Jackson Databind 2.22.4 | Processamento de JSON |
| OpenDota API | Consulta de partidas profissionais |

## 3. Requisitos para execução

Antes de executar o projeto, é necessário ter:

- JDK 17 ou superior.
- MySQL Server 8.0 ou superior.
- Uma IDE compatível com projetos Maven, como IntelliJ IDEA.
- Conexão com a internet para baixar as dependências e consultar a API.

O projeto inclui o Maven Wrapper, portanto não é necessário instalar o Maven separadamente.

## 4. Configuração do banco de dados

O projeto utiliza MySQL como sistema de gerenciamento de banco de dados.

### 4.1. Criar o banco de dados

Abra o MySQL Workbench ou outro cliente MySQL e execute:

```sql
CREATE DATABASE gamescope
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

### 4.2. Criar o usuário de acesso

```sql
CREATE USER 'gamescope'@'localhost' IDENTIFIED BY '';

GRANT ALL PRIVILEGES ON gamescope.* TO 'gamescope'@'localhost';
```

### 4.3. Selecionar o banco

```sql
USE gamescope;
```

### 4.4. Criar a tabela de jogadores

```sql
CREATE TABLE players (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nickname VARCHAR(40) NOT NULL UNIQUE,
    game VARCHAR(50) NOT NULL,
    platform VARCHAR(30) NOT NULL
);
```

### 4.5. Criar a tabela de partidas

```sql
CREATE TABLE game_matches (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    player_id BIGINT NOT NULL,
    result ENUM('VITORIA', 'DERROTA') NOT NULL,
    kills INT NOT NULL,
    deaths INT NOT NULL,
    assists INT NOT NULL,
    match_date DATE NOT NULL,

    CONSTRAINT fk_game_matches_player
        FOREIGN KEY (player_id)
        REFERENCES players(id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    CONSTRAINT chk_kills CHECK (kills >= 0),
    CONSTRAINT chk_deaths CHECK (deaths >= 0),
    CONSTRAINT chk_assists CHECK (assists >= 0)
);
```

As tabelas possuem relacionamento de um para muitos (1:N): um jogador pode possuir várias partidas registradas.

A chave estrangeira garante a integridade do relacionamento entre jogadores e partidas.

## 5. Configuração das variáveis de ambiente

Na raiz do projeto, crie um arquivo chamado `.env`, no mesmo diretório do `pom.xml`.

Configure as seguintes variáveis:

```env
DB_URL=jdbc:mysql://localhost:3306/gamescope?useSSL=false&serverTimezone=UTC
DB_USER=gamescope
DB_PASSWORD=
```

O projeto utiliza a biblioteca dotenv-java para carregar essas configurações.

**Importante:** o arquivo `.env` contém as configurações locais de acesso ao banco e não deve ser enviado ao repositório Git.

O arquivo `.env.example` acompanha o projeto como modelo de configuração.


## 6. Instalação e execução

### 6.1. Clonar o repositório

```bash
git clone https://github.com/RickAlvess/GameScope.git
```


Entre na pasta do projeto:

```bash
cd GameScope
```

### 6.2. Abrir o projeto

Abra a pasta do projeto em uma IDE compatível com Maven, como IntelliJ IDEA.

Aguarde o Maven baixar e reconhecer as dependências definidas no `pom.xml`.

### 6.3. Compilar com Maven Wrapper

O projeto possui Maven Wrapper para facilitar a compilação sem instalação manual do Maven.

**Windows (CMD):**

```cmd
mvnw.cmd clean compile
```

**Linux / macOS:**

```bash
./mvnw clean compile
```

Na primeira execução, o Wrapper poderá baixar automaticamente a versão do Maven configurada no projeto.

### 6.4. Executar o sistema

Após configurar o banco de dados e o arquivo `.env`, execute a classe principal:

`br.edu.poo.m0004.Main`

A aplicação apresentará um menu interativo no terminal.

## 7. Menu principal

Ao iniciar o GameScope, serão apresentadas as seguintes opções:

```text
========== GAMESCOPE ==========

1 - Gerenciar jogadores
2 - Gerenciar partidas
3 - Consultar partidas profissionais (OpenDota)
4 - Consultar estatísticas de jogador
0 - Sair

Escolha:
```

As opções permitem acessar as funcionalidades do sistema por meio de menus interativos.

## 8. Integração com a OpenDota API

O GameScope utiliza a API pública OpenDota para consultar partidas profissionais recentes de Dota 2.

Endpoint utilizado:

https://api.opendota.com/api/proMatches

A integração realiza uma requisição HTTP GET e processa a resposta JSON utilizando Jackson.

São exibidas até cinco partidas, contendo:

- Identificação da partida.
- Equipes Radiant e Dire.
- Pontuação de cada equipe.
- Equipe vencedora.
- Data e horário da partida.

A consulta é independente dos registros locais do sistema e não exige cadastro de conta ou chave de API.

Documentação: https://docs.opendota.com/

## 9. Estrutura do projeto

```text
GameScope/
│
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
│
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── edu/
│                   └── poo/
│                       └── m0004/
│                           │
│                           ├── api/
│                           │   └── OpenDotaService.java
│                           │
│                           ├── dao/
│                           │   ├── PlayerDAO.java
│                           │   └── GameMatchDAO.java
│                           │
│                           ├── database/
│                           │   └── DatabaseConnection.java
│                           │
│                           ├── menu/
│                           │   ├── PlayerMenu.java
│                           │   ├── GameMatchMenu.java
│                           │   └── StatisticsMenu.java
│                           │
│                           ├── model/
│                           │   ├── Player.java
│                           │   └── GameMatch.java
│                           │
│                           ├── service/
│                           │   ├── PlayerService.java
│                           │   ├── GameMatchService.java
│                           │   └── PlayerStatisticsService.java
│                           │
│                           ├── util/
│                           │
│                           └── Main.java
│
├── .env
├── .env.example
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 10. Organização e arquitetura

O projeto está organizado em pacotes para separar as responsabilidades:

- **api:** integração com serviços externos.
- **dao:** operações de acesso e manipulação dos dados no banco.
- **database:** configuração e conexão com o MySQL.
- **menu:** menus e interação com o usuário.
- **model:** representação das entidades do sistema.
- **service:** regras de negócio e validações.
- **util:** espaço destinado a classes utilitárias.
- **Main:** classe principal responsável pela inicialização da aplicação.

## 11. Modelagem das entidades

### Player (Jogador)

| Atributo | Tipo |
|---|---|
| id | Long |
| nickname | String |
| game | String |
| platform | String |

### GameMatch (Partida)

| Atributo | Tipo |
|---|---|
| id | Long |
| playerId | Long |
| result | String |
| kills | Integer |
| deaths | Integer |
| assists | Integer |
| matchDate | LocalDate |

### Relacionamento

Um jogador pode possuir várias partidas, enquanto cada partida está vinculada a um único jogador.

## 12. Validações

O sistema possui validações para garantir a consistência dos dados, incluindo:

- Campos obrigatórios.
- Limites de caracteres dos campos.
- Identificadores positivos.
- Existência do jogador associado à partida.
- Resultados permitidos: vitória ou derrota.
- Estatísticas de partidas com valores não negativos.
- Impedimento de registrar partidas com datas futuras.
- Tratamento de entradas inválidas no menu.

---

**GameScope — Competitive Gaming Performance Tracker**

Projeto acadêmico desenvolvido em Java para aplicação prática de conceitos de Programação Orientada a Objetos, persistência de dados, integração com APIs e desenvolvimento de sistemas.
