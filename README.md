# tests-serverest

Projeto de automação de testes E2E para o front-end do [ServeRest](https://front.serverest.dev/login), desenvolvido com Selenium WebDriver, JUnit 5 e Allure Reports.

---

## Tecnologias

| Ferramenta | Versão | Finalidade |
|---|---|---|
| Java | 21 | Linguagem |
| Maven | 3.x | Build e gerenciamento de dependências |
| Selenium WebDriver | 4.21.0 | Automação de browser |
| JUnit 5 | 5.10.2 | Framework de testes |
| WebDriverManager | 5.8.0 | Gerenciamento automático do ChromeDriver |
| Allure | 2.27.0 | Relatório de testes |
| SLF4J + Logback | 2.0 / 1.5 | Logging |
| AspectJ | 1.9.22.1 | Interceptação de `@Step` para Allure |

---

## Estrutura do projeto

```
src/test/
├── java/com/qa/
│   ├── base/
│   │   ├── BasePage.java          # Métodos comuns de interação com elementos
│   │   └── BaseTest.java          # Setup/teardown do driver + extensão de screenshot
│   ├── extensions/
│   │   └── FailureScreenshotExtension.java  # Captura screenshot e anexa ao Allure em falha
│   ├── factory/
│   │   └── DriverFactory.java     # ThreadLocal WebDriver (parallel-safe)
│   ├── pages/
│   │   ├── LoginPage.java
│   │   ├── CadastroUsuarioPage.java
│   │   ├── AdminHomePage.java
│   │   └── CadastroProdutoPage.java
│   ├── tests/
│   │   ├── login/LoginTest.java              # CT001, CT002
│   │   ├── cadastro/CadastroUsuarioTest.java # CT003, CT004
│   │   ├── produto/CadastroProdutoTest.java  # CT005
│   │   └── logout/LogoutTest.java            # CT006
│   └── utils/
│       ├── ApiUtils.java          # Criação de usuários via API (setup de dados)
│       ├── ConfigReader.java      # Leitura de config.properties + System Properties
│       └── WaitUtils.java         # Esperas explícitas configuráveis
└── resources/
    ├── config.properties          # ⚠️ Ignorado pelo Git — copiar do template
    ├── config.properties.template # Modelo de configuração para novos devs
    ├── logback-test.xml           # Configuração de logging
    └── junit-platform.properties  # Configuração da plataforma JUnit 5
```

---

## Cenários de teste

| ID | Cenário | Página |
|---|---|---|
| CT001 | Login válido com usuário admin | `/login` |
| CT002 | Login com credenciais inválidas | `/login` |
| CT003 | Cadastro de usuário com dados válidos | `/cadastrarusuarios` |
| CT004 | Cadastro com e-mail já cadastrado | `/cadastrarusuarios` |
| CT005 | Cadastro de produto (admin) | `/admin/cadastrarprodutos` |
| CT006 | Logout | `/admin/home` |

---

## Pré-requisitos

- Java 21+
- Maven 3.8+
- Google Chrome instalado

---

## Configuração inicial

1. Copie o arquivo de configuração:

```bash
cp src/test/resources/config.properties.template src/test/resources/config.properties
```

2. Edite `config.properties` com os valores desejados:

```properties
base.url=https://front.serverest.dev/login
api.base.url=https://serverest.dev
browser=chrome
timeout.explicit=10
test.password=sua_senha_aqui
```

---

## Executando os testes

**Todos os testes:**
```bash
mvn test
```

**Uma classe específica:**
```bash
mvn test -Dtest=LoginTest
```

**Um cenário específico:**
```bash
mvn test -Dtest=LoginTest#ct001_loginValido
```

---

## Relatório Allure

**Gerar e abrir o relatório:**
```bash
mvn allure:serve
```

**Apenas gerar (sem abrir):**
```bash
mvn allure:report
```

O relatório é gerado em `target/site/allure-maven-plugin/`.

---

## CI/CD

Em pipelines, passe a senha como variável de ambiente sem necessidade de arquivo local:

```bash
mvn test -Dtest.password=$SECRET_PASSWORD
```

O `ConfigReader` prioriza System Properties sobre o `config.properties`.

---

## Decisões de projeto

- **ThreadLocal no DriverFactory**: garante isolamento de driver por thread, habilitando execução paralela futura.
- **Dados via API (`ApiUtils`)**: cada classe de teste cria seus próprios usuários com e-mail UUID antes de executar, evitando dependência entre testes e conflitos em paralelo.
- **`config.properties` no `.gitignore`**: credenciais nunca são versionadas. Um `.template` documenta as chaves necessárias.
- **Screenshot automático em falha**: a extensão JUnit 5 captura e anexa ao Allure sem nenhum código nos testes.