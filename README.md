# Jogo Sudoku feito em Java

Este projeto é um jogo experimental criado para trabalhar os conceitos da linguagem java.

A versão atual conta com Command Line Interface para a entrada dos valores no tabuleiro do jogo.

Divirta-se!

## Estrutura do Projeto

```
sudoku/
├── src/
│   └── com/
│       └── ricardocanedo/
│           └── sudoku/
│               ├── App.java           # Classe principal
│               ├── model/             # Modelos de dados (Board, Cell)
│               ├── service/           # Lógica de negócio (SudokuValidator)
│               ├── util/              # Utilitários (InputHandler)
│               └── exception/         # Exceções customizadas
├── test/
│   └── com/
│       └── ricardocanedo/
│           └── sudoku/                # Testes espelham estrutura de src
├── resources/                         # Arquivos de configuração, assets
├── docs/                              # Documentação adicional
├── bin/                               # Compilados (ignorado no git)
├── lib/                               # Bibliotecas externas (opcional)
├── .vscode/                           # Configurações do editor
├── .gitignore
└── README.md
```

## Pré-requisitos

- Java JDK 8 ou superior instalado
- Variável de ambiente JAVA_HOME configurada

## Compilando

```bash
# Compilar todos os arquivos do pacote
javac -d bin $(find src -name "*.java")

# Ou usando wildcard (se shell suportar)
javac -d bin -sourcepath src src/com/ricardocanedo/sudoku/**/*.java
```

## Executando

```bash
java -cp bin com.ricardocanedo.sudoku.App
```

## Estrutura de Pacotes

- `com.ricardocanedo.sudoku` - Pacote raiz
- `com.ricardocanedo.sudoku.model` - Classes de domínio/entidades
- `com.ricardocanedo.sudoku.service` - Lógica de negócio
- `com.ricardocanedo.sudoku.util` - Utilitários e helpers
- `com.ricardocanedo.sudoku.exception` - Exceções customizadas

## Próximos Passos (Projeto Profissional)

### Build Automation
- **Maven**: Gerenciamento de dependências e build
  ```xml
  <!-- pom.xml na raiz do projeto -->
  ```
- **Gradle**: Alternativa ao Maven
  ```groovy
  // build.gradle
  ```

### Testes
- JUnit 5 para testes unitários
- Mockito para mocks
- Cobertura de testes com JaCoCo

### Qualidade de Código
- Checkstyle para padrões de código
- SpotBugs para análise estática
- SonarQube para métricas

### CI/CD
- GitHub Actions / GitLab CI
- Testes automatizados em cada commit
- Deploy automático

### Documentação
- Javadoc para documentar APIs
- README detalhado
- Diagramas UML (opcional)

## Licença

[MIT](LICENSE) - especificar licença do projeto