# GameScope — Competitive Gaming Performance Tracker

Sistema de gerenciamento de jogadores e partidas competitivas, desenvolvido em Java como projeto acadêmico da disciplina de Programação Orientada a Objetos (POO).

O GameScope permite cadastrar jogadores, registrar partidas, acompanhar resultados e consultar estatísticas individuais. O sistema também possui integração com a API pública OpenDota para consultar partidas profissionais recentes de Dota 2.

---

## 1. Funcionalidades

### Gerenciamento de jogadores
- Cadastrar jogadores.
- Listar todos os jogadores.
- Consultar jogadores pelo ID.
- Atualizar informações de jogadores.
- Excluir jogadores.

### Gerenciamento de partidas
- Registrar partidas vinculadas a jogadores.
- Listar todas as partidas.
- Consultar partidas de um jogador específico.
- Atualizar informações de partidas.
- Excluir partidas.
- Registrar resultado, kills, deaths, assists e data da partida.

### Estatísticas
- Consultar o desempenho individual de um jogador.
- Visualizar o total de partidas.
- Contabilizar vitórias e derrotas.
- Calcular a taxa de vitória (Win Rate).

### Integração com API externa
- Consultar partidas profissionais recentes de Dota 2.
- Exibir identificação da partida, equipes, pontuação, vencedor e data.
- Consumir a API pública OpenDota sem necessidade de chave de acesso.

---

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem e versão de compatibilidade |
| Maven | Gerenciamento de dependências e compilação |
| Maven Wrapper | Execução do Maven sem instalação manual |
| MySQL 8 | Banco de dados relacional |
| JDBC | Conexão e operações com o banco de dados |
| MySQL Connector/J 9.5.0 | Driver de conexão com MySQL |
| dotenv-java 3.2.0 | Leitura de variáveis de ambiente |
| Jackson Databind 2.22.4 | Processamento de respostas JSON |
| OpenDota API | Consulta de partidas profissionais |

---

## 3. Requisitos para execução

Antes de executar o projeto, é necessário ter:

- **JDK 17 ou superior:** para compilar e executar a aplicação.
- **MySQL Server 8.0 ou superior:** para armazenar os dados.
- **Conexão com a internet:** necessária para baixar as dependências na primeira compilação e consultar a API externa.
- **IDE compatível com projetos Maven:** recomenda-se IntelliJ IDEA.

O projeto já possui Maven Wrapper. Portanto, não é necessário instalar o Maven separadamente.

---

## 4. Configuração do banco de dados

O GameScope utiliza MySQL como sistema de gerenciamento de banco de dados.

### 4.1. Criar o banco de dados

Abra o MySQL Workbench ou outro cliente MySQL e execute:

```sql
CREATE DATABASE gamescope
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

### 4.2. Criar o usuário de acesso

Execute os comandos:

```sql
CREATE USER 'gamescope'@'localhost' IDENTIFIED BY '';

GRANT ALL PRIVILEGES ON gamescope.* TO 'gamescope'@'localhost';
```

O exemplo utiliza uma senha vazia para reproduzir a configuração local documentada neste projeto. Em ambientes reais, recomenda-se definir uma senha forte e configurar o mesmo valor no arquivo `.env`.

### 4.3. Selecionar o banco de dados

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

### 4.6. Verificar as tabelas

Para conferir se as tabelas foram criadas corretamente, execute:

```sql
SHOW TABLES;
```

O resultado deverá apresentar:

- `players`
- `game_matches`

### Relacionamento entre as tabelas

O banco utiliza um relacionamento de um para muitos (1:N):

- Um jogador pode possuir várias partidas registradas.
- Cada partida pertence a um único jogador.
- A chave estrangeira `player_id` garante a integridade do relacionamento.

A exclusão de um jogador que ainda possui partidas registradas é impedida pela restrição `ON DELETE RESTRICT`. Para excluir esse jogador, é necessário excluir primeiro suas partidas.

---

## 5. Configuração das variáveis de ambiente

O projeto utiliza a biblioteca dotenv-java para carregar as configurações de conexão com o banco de dados.

Na raiz do projeto, no mesmo diretório do `pom.xml`, deve existir um arquivo chamado `.env`.

### 5.1. Criar o arquivo `.env`

O repositório disponibiliza o arquivo `.env.example` como modelo.

Faça uma cópia dele e renomeie a cópia para `.env`.

**Windows (CMD):**

```cmd
copy .env.example .env
```

**Linux / macOS:**

```bash
cp .env.example .env
```

### 5.2. Configurar a conexão

Abra o arquivo `.env` e configure as seguintes variáveis:

```env
DB_URL=jdbc:mysql://localhost:3306/gamescope?useSSL=false&serverTimezone=UTC
DB_USER=gamescope
DB_PASSWORD=
```

As variáveis correspondem a:

| Variável | Descrição |
|---|---|
| DB_URL | Endereço de conexão com o banco de dados |
| DB_USER | Usuário utilizado na conexão |
| DB_PASSWORD | Senha do usuário do banco de dados |

Caso tenha definido uma senha para o usuário MySQL, informe o mesmo valor em `DB_PASSWORD`.

**Importante:** o arquivo `.env` contém configurações locais e não deve ser enviado ao GitHub. Ele está protegido pelo `.gitignore`.

O arquivo `.env.example` deve permanecer no repositório para orientar a configuração em outros computadores.

---

## 6. Instalação e execução

### 6.1. Clonar o repositório

Abra o terminal e execute:

```bash
git clone https://github.com/RickAlvess/GameScope.git
```

Entre na pasta do projeto:

```bash
cd GameScope
```

### 6.2. Abrir o projeto

Abra a pasta `GameScope` em uma IDE compatível com Maven, como IntelliJ IDEA.

Aguarde o reconhecimento do projeto e o download das dependências definidas no `pom.xml`.

### 6.3. Configurar o banco de dados e o arquivo `.env`

Antes de executar a aplicação:

1. Instale e inicie o MySQL Server.
2. Execute os comandos SQL apresentados na seção 4.
3. Crie o arquivo `.env` conforme a seção 5.
4. Confira os dados de conexão com o banco.

### 6.4. Compilar com Maven Wrapper

O projeto inclui Maven Wrapper para executar os comandos Maven sem necessidade de instalação manual.

**Windows (CMD):**

```cmd
mvnw.cmd clean compile
```

**Linux / macOS:**

```bash
./mvnw clean compile
```

Na primeira execução, o Wrapper poderá baixar automaticamente a versão do Maven configurada no projeto.

Após a execução, o resultado esperado é:

```text
BUILD SUCCESS
```

### 6.5. Executar o sistema

Após configurar o banco de dados e compilar o projeto, localize a classe principal:

```text
src/main/java/br/edu/poo/m0004/Main.java
```

Execute a classe `Main` pela IDE.

A aplicação será iniciada no terminal, apresentando o menu principal para interação com o usuário.

---

## 7. Menu principal

Ao iniciar o GameScope, será apresentado o seguinte menu:

```text
========== GAMESCOPE ==========

1 - Gerenciar jogadores
2 - Gerenciar partidas
3 - Consultar partidas profissionais (OpenDota)
4 - Consultar estatísticas de jogador
0 - Sair

Escolha:
```

### Opção 1 — Gerenciar jogadores

Permite cadastrar, listar, atualizar e excluir jogadores.

### Opção 2 — Gerenciar partidas

Permite cadastrar, listar, consultar por jogador, atualizar e excluir partidas.

### Opção 3 — Consultar partidas profissionais

Realiza uma consulta à API OpenDota e apresenta partidas profissionais recentes de Dota 2.

### Opção 4 — Consultar estatísticas

Permite informar o ID de um jogador e visualizar suas estatísticas, incluindo total de partidas, vitórias, derrotas e taxa de vitória.

### Opção 0 — Sair

Encerra a aplicação.

---

## 8. Integração com a OpenDota API

O GameScope utiliza a API pública OpenDota para consultar partidas profissionais recentes de Dota 2.

**Endpoint utilizado:**

https://api.opendota.com/api/proMatches

A integração realiza uma requisição HTTP GET e processa a resposta JSON utilizando a biblioteca Jackson.

São exibidas até cinco partidas, contendo:

- Identificação da partida.
- Equipes Radiant e Dire.
- Pontuação de cada equipe.
- Equipe vencedora.
- Data e horário da partida.

A consulta é independente dos registros locais do sistema e não exige cadastro de conta ou chave de API.

A funcionalidade depende da disponibilidade da API e de uma conexão com a internet.

Documentação oficial:

https://docs.opendota.com/

---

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
│                           └── Main.java
│
├── .env.example
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

O arquivo `.env` não aparece na estrutura publicada porque é criado localmente por cada usuário e está protegido pelo `.gitignore`.

---

## 10. Organização e arquitetura

O projeto está organizado em pacotes para separar responsabilidades e facilitar a manutenção.

| Pacote | Responsabilidade |
|---|---|
| `api` | Integração com serviços externos |
| `dao` | Acesso e manipulação dos dados no banco |
| `database` | Configuração e conexão com o MySQL |
| `menu` | Menus e interação com o usuário |
| `model` | Representação das entidades do sistema |
| `service` | Regras de negócio e validações |

A classe `Main` é responsável pela inicialização da aplicação e apresentação do menu principal.

### Padrão DAO

O projeto utiliza o padrão Data Access Object (DAO) para separar as operações de persistência das regras de negócio.

As classes `PlayerDAO` e `GameMatchDAO` realizam as operações de acesso ao banco utilizando JDBC e `PreparedStatement`.

### Camada de serviços

As classes de serviço concentram as regras de negócio e as validações antes de realizar operações de persistência.

---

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

Um jogador pode possuir várias partidas, enquanto cada partida está vinculada a um único jogador por meio do atributo `playerId`.

---

## 12. Validações e integridade dos dados

O sistema possui validações para garantir a consistência das informações, incluindo:

- Verificação de campos obrigatórios.
- Limites de caracteres dos campos.
- Identificadores positivos.
- Verificação da existência do jogador associado à partida.
- Restrição dos resultados permitidos a vitória ou derrota.
- Impedimento de valores negativos em kills, deaths e assists.
- Impedimento de registrar partidas com datas futuras.
- Tratamento de entradas inválidas nos menus.
- Integridade referencial entre jogadores e partidas.

---

## 13. Repositório

O código-fonte e o histórico de desenvolvimento estão disponíveis publicamente no GitHub:

https://github.com/RickAlvess/GameScope

---

**GameScope — Competitive Gaming Performance Tracker**

Projeto acadêmico desenvolvido em Java para aplicação prática de conceitos de Programação Orientada a Objetos, persistência de dados, integração com APIs externas, organização em camadas e desenvolvimento de sistemas.
