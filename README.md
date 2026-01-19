# ⚽ Sistema de Gerenciamento de Times e Jogadores

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![SQLite](https://img.shields.io/badge/SQLite-3-blue.svg)](https://www.sqlite.org/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-red.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/Licença-MIT-green.svg)](LICENSE)
[![Pattern](https://img.shields.io/badge/Pattern-MVC%20%7C%20DAO-purple.svg)]()

Sistema robusto desenvolvido em Java para gerenciamento completo de times e jogadores, implementando arquitetura em camadas (MVC - Model-View-Controller) com persistência em banco de dados SQLite e aplicação de padrões de projeto reconhecidos.

## 📋 Visão Geral

Este projeto demonstra a aplicação prática de boas práticas de engenharia de software, incluindo arquitetura em camadas, padrões de projeto GoF (Gang of Four) e separação de responsabilidades para criar um sistema escalável e de fácil manutenção.

## ✨ Funcionalidades Principais

### 🏆 Gerenciamento de Times

- ✅ **CRUD Completo de Times**
    - Criar novos times
    - Listar todos os times
    - Atualizar informações
    - Excluir times (com validações)

- 📊 **Informações Detalhadas**
    - Nome do time
    - Lista de jogadores
    - Estatísticas do elenco
    - Histórico de alterações

### 👥 Gerenciamento de Jogadores

- ✅ **CRUD Completo de Jogadores**
    - Cadastro de novos jogadores
    - Consulta e listagem
    - Atualização de dados
    - Remoção do sistema

- 🔗 **Associação com Times**
    - Vincular jogador a um time
    - Transferir entre times
    - Histórico de times

### 💾 Persistência de Dados

- 🗄️ **Banco de Dados SQLite**
    - Armazenamento local eficiente
    - Transações ACID
    - Backup automático
    - Sem necessidade de servidor

- 🔄 **Sincronização Automática**
    - Dados persistidos em tempo real
    - Recuperação de dados ao reiniciar
    - Integridade referencial

## 🏗️ Arquitetura do Projeto

### Estrutura em Camadas (MVC)

```
src/main/java/
├── model/
│   ├── Player.java                    # Entidade Jogador
│   └── Team.java                      # Entidade Time
│
├── controller/
│   └── TeamController.java            # Lógica de negócios
│
├── view/
│   ├── Main.java                      # Ponto de entrada
│   └── TeamView.java                  # Interface gráfica
│
└── persistence/
    ├── dao/
    │   ├── PlayerDAO.java             # Interface DAO Jogador
    │   ├── TeamDAO.java               # Interface DAO Time
    │   ├── SQLitePlayerDAO.java       # Implementação SQLite
    │   └── SQLiteTeamDAO.java         # Implementação SQLite
    │
    ├── factory/
    │   ├── DAOFactory.java            # Factory abstrata
    │   └── SQLiteDAOFactory.java      # Factory concreta
    │
    └── connection/
        └── DatabaseConnection.java     # Gerenciador de conexão
```

### Diagrama de Arquitetura

```
┌─────────────────────────────────────────────┐
│              VIEW (Interface)               │
│  ┌──────────┐            ┌──────────────┐  │
│  │ Main.java│            │TeamView.java │  │
│  └──────────┘            └──────────────┘  │
└─────────────────┬───────────────────────────┘
                  │
                  ▼
┌─────────────────────────────────────────────┐
│         CONTROLLER (Lógica)                 │
│  ┌────────────────────────────────────┐    │
│  │    TeamController.java             │    │
│  └────────────────────────────────────┘    │
└─────────────────┬───────────────────────────┘
                  │
                  ▼
┌─────────────────────────────────────────────┐
│           MODEL (Entidades)                 │
│  ┌──────────┐            ┌──────────┐      │
│  │Player.java│            │Team.java │      │
│  └──────────┘            └──────────┘      │
└─────────────────┬───────────────────────────┘
                  │
                  ▼
┌─────────────────────────────────────────────┐
│         PERSISTENCE (Dados)                 │
│                                             │
│  ┌────────────────────────────────────┐    │
│  │         DAOFactory                 │    │
│  │  ┌──────────────────────────────┐ │    │
│  │  │  SQLiteDAOFactory            │ │    │
│  │  └──────────────────────────────┘ │    │
│  └────────────────────────────────────┘    │
│                                             │
│  ┌──────────────┐    ┌──────────────┐     │
│  │ PlayerDAO    │    │  TeamDAO     │     │
│  │   (Interface)│    │  (Interface) │     │
│  └──────────────┘    └──────────────┘     │
│         ▲                    ▲              │
│         │                    │              │
│  ┌──────────────┐    ┌──────────────┐     │
│  │SQLitePlayerDAO│    │SQLiteTeamDAO │     │
│  └──────────────┘    └──────────────┘     │
│                                             │
│  ┌────────────────────────────────────┐    │
│  │    DatabaseConnection              │    │
│  │         (SQLite)                   │    │
│  └────────────────────────────────────┘    │
└─────────────────────────────────────────────┘
```

## 📦 Componentes Detalhados

### Model Layer

#### 👤 `Player.java`
Entidade que representa um jogador.

```java
public class Player {
    private Long id;
    private String name;
    private int number;
    private String position;
    private Team team;
    
    // Construtores, getters e setters
    
    @Override
    public String toString() {
        return String.format("#%d - %s (%s)", number, name, position);
    }
}
```

**Atributos:**
- `id`: Identificador único (chave primária)
- `name`: Nome completo do jogador
- `number`: Número da camisa
- `position`: Posição em campo
- `team`: Time ao qual pertence

#### 🏆 `Team.java`
Entidade que representa um time.

```java
public class Team {
    private Long id;
    private String name;
    private String city;
    private int foundationYear;
    private List<Player> players;
    
    public Team() {
        this.players = new ArrayList<>();
    }
    
    public void addPlayer(Player player) {
        players.add(player);
        player.setTeam(this);
    }
    
    public void removePlayer(Player player) {
        players.remove(player);
        player.setTeam(null);
    }
}
```

**Atributos:**
- `id`: Identificador único
- `name`: Nome do time
- `city`: Cidade sede
- `foundationYear`: Ano de fundação
- `players`: Lista de jogadores

### Controller Layer

#### 🎮 `TeamController.java`
Controlador que gerencia a lógica de negócios.

```java
public class TeamController {
    private DAOFactory factory;
    private TeamDAO teamDAO;
    private PlayerDAO playerDAO;
    
    public TeamController() {
        this.factory = new SQLiteDAOFactory();
        this.teamDAO = factory.createTeamDAO();
        this.playerDAO = factory.createPlayerDAO();
    }
    
    // Operações de Time
    public void createTeam(Team team) {
        teamDAO.save(team);
    }
    
    public List<Team> getAllTeams() {
        return teamDAO.findAll();
    }
    
    public void updateTeam(Team team) {
        teamDAO.update(team);
    }
    
    public void deleteTeam(Long id) {
        teamDAO.delete(id);
    }
    
    // Operações de Jogador
    public void addPlayerToTeam(Player player, Team team) {
        team.addPlayer(player);
        playerDAO.save(player);
    }
}
```

**Responsabilidades:**
- Coordenar operações entre View e Model
- Implementar regras de negócio
- Validar dados antes de persistir
- Gerenciar transações

### Persistence Layer

#### 🏭 `DAOFactory.java` (Abstract Factory)
Factory abstrata para criação de DAOs.

```java
public abstract class DAOFactory {
    public abstract PlayerDAO createPlayerDAO();
    public abstract TeamDAO createTeamDAO();
    
    public static DAOFactory getFactory(String type) {
        if ("sqlite".equalsIgnoreCase(type)) {
            return new SQLiteDAOFactory();
        }
        throw new IllegalArgumentException("Factory type not supported");
    }
}
```

#### 🔧 `SQLiteDAOFactory.java`
Implementação concreta para SQLite.

```java
public class SQLiteDAOFactory extends DAOFactory {
    @Override
    public PlayerDAO createPlayerDAO() {
        return new SQLitePlayerDAO();
    }
    
    @Override
    public TeamDAO createTeamDAO() {
        return new SQLiteTeamDAO();
    }
}
```

#### 📄 `PlayerDAO.java` & `TeamDAO.java`
Interfaces que definem operações CRUD.

```java
public interface PlayerDAO {
    void save(Player player);
    Player findById(Long id);
    List<Player> findAll();
    void update(Player player);
    void delete(Long id);
    List<Player> findByTeam(Long teamId);
}

public interface TeamDAO {
    void save(Team team);
    Team findById(Long id);
    List<Team> findAll();
    void update(Team team);
    void delete(Long id);
}
```

#### 🗄️ `SQLitePlayerDAO.java` & `SQLiteTeamDAO.java`
Implementações concretas para SQLite.

```java
public class SQLitePlayerDAO implements PlayerDAO {
    private Connection connection;
    
    public SQLitePlayerDAO() {
        this.connection = DatabaseConnection.getConnection();
    }
    
    @Override
    public void save(Player player) {
        String sql = "INSERT INTO players (name, number, position, team_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, player.getName());
            stmt.setInt(2, player.getNumber());
            stmt.setString(3, player.getPosition());
            stmt.setLong(4, player.getTeam().getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error saving player", e);
        }
    }
    
    @Override
    public List<Player> findAll() {
        List<Player> players = new ArrayList<>();
        String sql = "SELECT * FROM players";
        // Implementação da consulta...
        return players;
    }
}
```

#### 🔌 `DatabaseConnection.java`
Gerenciador de conexão com banco de dados.

```java
public class DatabaseConnection {
    private static Connection connection;
    private static final String URL = "jdbc:sqlite:teams.db";
    
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL);
                createTables();
            }
            return connection;
        } catch (SQLException e) {
            throw new RuntimeException("Database connection error", e);
        }
    }
    
    private static void createTables() {
        String createTeams = """
            CREATE TABLE IF NOT EXISTS teams (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                city TEXT,
                foundation_year INTEGER
            )
        """;
        
        String createPlayers = """
            CREATE TABLE IF NOT EXISTS players (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                number INTEGER,
                position TEXT,
                team_id INTEGER,
                FOREIGN KEY (team_id) REFERENCES teams(id)
            )
        """;
        
        // Executar criação das tabelas...
    }
}
```

### View Layer

#### 🖥️ `Main.java`
Ponto de entrada da aplicação.

```java
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TeamView view = new TeamView();
            view.setVisible(true);
        });
    }
}
```

#### 🎨 `TeamView.java`
Interface gráfica do sistema (Swing/JavaFX).

```java
public class TeamView extends JFrame {
    private TeamController controller;
    private JTable teamsTable;
    private JTable playersTable;
    
    public TeamView() {
        this.controller = new TeamController();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        // Configuração da interface gráfica
        setTitle("Sistema de Gerenciamento de Times");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // ... componentes UI
    }
    
    private void loadData() {
        List<Team> teams = controller.getAllTeams();
        // Atualizar tabelas...
    }
}
```

## 🚀 Como Executar

### Pré-requisitos

- **Java JDK 11** ou superior
- **Maven 3.6+** para gerenciamento de dependências
- **SQLite** (incluído via JDBC)

### Instalação

#### 1. Clone o Repositório

```bash
git clone https://github.com/seuusuario/team-management-system.git
cd team-management-system
```

#### 2. Configure o Maven

Certifique-se de que seu `pom.xml` contém:

```xml
<dependencies>
    <!-- SQLite JDBC Driver -->
    <dependency>
        <groupId>org.xerial</groupId>
        <artifactId>sqlite-jdbc</artifactId>
        <version>3.42.0.0</version>
    </dependency>
</dependencies>
```

#### 3. Compile o Projeto

```bash
mvn clean compile
```

#### 4. Execute a Aplicação

```bash
mvn exec:java -Dexec.mainClass="view.Main"
```

### Execução via IDE

1. Importe o projeto como projeto Maven
2. Aguarde resolução de dependências
3. Execute a classe `view.Main`

## 💻 Exemplos de Uso

### Exemplo 1: Criar Time e Adicionar Jogadores

```java
// Criar controller
TeamController controller = new TeamController();

// Criar time
Team palmeiras = new Team();
palmeiras.setName("Palmeiras");
palmeiras.setCity("São Paulo");
palmeiras.setFoundationYear(1914);
controller.createTeam(palmeiras);

// Criar jogadores
Player player1 = new Player();
player1.setName("Weverton");
player1.setNumber(21);
player1.setPosition("Goleiro");

Player player2 = new Player();
player2.setName("Gustavo Gómez");
player2.setNumber(15);
player2.setPosition("Zagueiro");

// Adicionar jogadores ao time
controller.addPlayerToTeam(player1, palmeiras);
controller.addPlayerToTeam(player2, palmeiras);

System.out.println("Time criado com " + palmeiras.getPlayers().size() + " jogadores!");
```

### Exemplo 2: Listar Todos os Times

```java
List<Team> teams = controller.getAllTeams();

System.out.println("=== TIMES CADASTRADOS ===");
for (Team team : teams) {
    System.out.println("\n" + team.getName() + " (" + team.getCity() + ")");
    System.out.println("Fundado em: " + team.getFoundationYear());
    System.out.println("Jogadores:");
    
    for (Player player : team.getPlayers()) {
        System.out.println("  " + player);
    }
}
```

### Exemplo 3: Transferir Jogador

```java
// Buscar times
Team timeOrigem = controller.getTeamById(1L);
Team timeDestino = controller.getTeamById(2L);

// Buscar jogador
Player jogador = controller.getPlayerById(5L);

// Transferir
timeOrigem.removePlayer(jogador);
timeDestino.addPlayer(jogador);

controller.updatePlayer(jogador);

System.out.println(jogador.getName() + " transferido para " + timeDestino.getName());
```

## 📊 Esquema do Banco de Dados

```sql
-- Tabela de Times
CREATE TABLE teams (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    city TEXT,
    foundation_year INTEGER
);

-- Tabela de Jogadores
CREATE TABLE players (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    number INTEGER,
    position TEXT,
    team_id INTEGER,
    FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE
);

-- Índices para performance
CREATE INDEX idx_player_team ON players(team_id);
CREATE INDEX idx_team_name ON teams(name);
```

## 🎯 Padrões de Projeto Aplicados

### 1. **MVC (Model-View-Controller)**

**Separação de Responsabilidades:**
- **Model:** Entidades de negócio (`Player`, `Team`)
- **View:** Interface gráfica (`TeamView`)
- **Controller:** Lógica de negócios (`TeamController`)

**Benefícios:**
- Baixo acoplamento
- Fácil manutenção
- Testabilidade

### 2. **DAO (Data Access Object)**

**Abstração de Persistência:**
```java
PlayerDAO → Interface
SQLitePlayerDAO → Implementação
```

**Benefícios:**
- Independência de banco de dados
- Facilita troca de tecnologia
- Código mais limpo

### 3. **Abstract Factory**

**Criação de Famílias de Objetos:**
```java
DAOFactory
    ├── SQLiteDAOFactory
    └── (Possível) MySQLDAOFactory
```

**Benefícios:**
- Flexibilidade
- Extensibilidade
- Consistência

### 4. **Singleton (no DatabaseConnection)**

**Única Instância de Conexão:**
```java
public static Connection getConnection() {
    if (connection == null || connection.isClosed()) {
        connection = DriverManager.getConnection(URL);
    }
    return connection;
}
```

**Benefícios:**
- Economia de recursos
- Controle de acesso
- Thread-safe (com ajustes)

## 🔧 Tecnologias Utilizadas

- **Linguagem:** Java 11+
- **Build Tool:** Maven
- **Banco de Dados:** SQLite 3
- **JDBC Driver:** sqlite-jdbc 3.42.0.0
- **Interface Gráfica:** Swing (ou JavaFX)
- **Arquitetura:** MVC + DAO

## 📈 Melhorias Futuras

### Funcionalidades
- [ ] Sistema de autenticação
- [ ] Estatísticas de jogadores
- [ ] Histórico de transferências
- [ ] Importação/Exportação de dados
- [ ] Relatórios em PDF
- [ ] Dashboard com gráficos

### Técnicas
- [ ] Migração para PostgreSQL/MySQL
- [ ] API REST com Spring Boot
- [ ] Testes unitários (JUnit)
- [ ] Logging com SLF4J
- [ ] Validação com Bean Validation
- [ ] Cache com Caffeine

### Interface
- [ ] Interface web (React/Angular)
- [ ] Aplicativo mobile
- [ ] Modo escuro
- [ ] Internacionalização (i18n)

## 🧪 Testes

```java
@Test
public void testCreateTeam() {
    TeamController controller = new TeamController();
    Team team = new Team("Test Team", "Test City", 2024);
    
    controller.createTeam(team);
    
    assertNotNull(team.getId());
    assertTrue(controller.getAllTeams().contains(team));
}

@Test
public void testAddPlayerToTeam() {
    Team team = new Team("Team", "City", 2024);
    Player player = new Player("Player", 10, "Forward");
    
    team.addPlayer(player);
    
    assertEquals(team, player.getTeam());
    assertTrue(team.getPlayers().contains(player));
}
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Adiciona funcionalidade X'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

## 📝 Licença

Este projeto está licenciado sob a **Licença MIT** - veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

**Bruno Gabriel**
- GitHub: [@Bruno-GabrielDev](https://github.com/Bruno-GabrielDev)

## 📚 Referências

- **Design Patterns:** Gang of Four (GoF)
- **Clean Architecture:** Robert C. Martin
- **Effective Java:** Joshua Bloch
- **SQLite Documentation:** [sqlite.org](https://www.sqlite.org/)

## 🙏 Agradecimentos

- Desenvolvido como projeto de estudo de padrões de projeto
- Inspirado em sistemas de gestão esportiva reais
- Agradecimentos aos professores e comunidade Java

---

<div align="center">

**Feito com ☕ e Java** | Sistema de Gerenciamento de Times © 2024

*Aplicando padrões de projeto na prática!* ⚽

</div>