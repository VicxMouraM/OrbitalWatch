# 🛰️ OrbitalWatch — Sistema Inteligente de Monitoramento Espacial e Ambiental

> **FIAP — Global Solution 2026 | Turma 3ESA**

---

## 📌 Motivação do Projeto

Eventos climáticos extremos e desastres ambientais — queimadas, secas, inundações — exigem monitoramento em tempo real e em larga escala. Satélites e sensores distribuídos são ferramentas críticas para esse tipo de vigilância, mas os dados gerados precisam ser centralizados, analisados e transformados em alertas acionáveis.

O **OrbitalWatch** é uma plataforma composta por uma **API REST** (backend Java/Spring Boot) e um **frontend de missão de controle** (HTML/CSS/JS puro), que juntos permitem:

- Registrar e gerenciar satélites orbitais e sensores vinculados a eles
- Receber leituras de telemetria em tempo real
- Detectar automaticamente anomalias e gerar alertas por nível de severidade (INFO, AVISO, CRÍTICO, EMERGÊNCIA)
- Consultar dados climáticos reais via **OpenWeatherMap API**
- Visualizar tudo numa interface de *mission control* no navegador

---

## 🏗️ Arquitetura e Estrutura de Pastas

```
OrbitalWatch/
├── orbital-watch-frontend.html        ← Interface web (abrir no navegador)
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/br/com/fiap3esa/orbitalwatch/
    │   │   ├── OrbitalWatchApplication.java
    │   │   ├── controller/
    │   │   │   ├── HealthCheckController.java
    │   │   │   ├── SateliteController.java
    │   │   │   ├── SensorController.java
    │   │   │   ├── LeituraController.java
    │   │   │   ├── AlertaController.java
    │   │   │   └── ClimaController.java
    │   │   ├── domain/
    │   │   │   ├── satelite/   → Satelite, TipoSatelite, StatusSatelite, DTOs, Repository, Exception
    │   │   │   ├── sensor/     → Sensor, TipoSensor, DTOs, Repository, Exception
    │   │   │   ├── leitura/    → Leitura, DTOs, Repository
    │   │   │   ├── alerta/     → Alerta, NivelAlerta, DTOs, Repository, Exception
    │   │   │   └── clima/      → DadosClima (DTO de API externa)
    │   │   ├── service/
    │   │   │   ├── SateliteService.java
    │   │   │   ├── SensorService.java
    │   │   │   ├── LeituraService.java
    │   │   │   ├── AlertaService.java
    │   │   │   └── ClimaService.java
    │   │   └── infra/
    │   │       ├── CorsConfig.java
    │   │       └── TratadorGlobalErros.java
    │   └── resources/
    │       ├── application.properties
    │       └── db/migration/
    │           ├── V1__create-table-satelites.sql
    │           ├── V2__create-table-sensores.sql
    │           ├── V3__create-table-leituras.sql
    │           ├── V4__create-table-alertas.sql
    │           └── V5__insert-dados-iniciais.sql
    └── test/
        ├── java/br/com/fiap3esa/orbitalwatch/
        │   ├── OrbitalWatchApplicationTests.java
        │   └── SateliteServiceTest.java
        └── resources/
            └── application-test.properties
```

---

## ✅ Critérios Atendidos

| Critério | Como foi implementado |
|----------|-----------------------|
| **Modelagem de Domínio & POO** | Classes de entidade (`Satelite`, `Sensor`, `Leitura`, `Alerta`) com encapsulamento via Lombok; métodos de negócio (`desativar()`, `resolver()`, `isValorAnomalico()`, `atualizarInformacoes()`) dentro das próprias entidades |
| **Enums** | `TipoSatelite`, `StatusSatelite`, `TipoSensor`, `NivelAlerta` tipados em banco com `@Enumerated(EnumType.STRING)` |
| **Abstração e Interfaces** | Todos os repositórios estendem `JpaRepository` (interface Spring Data); injeção de dependência via construtor em todos os controllers e services |
| **Lógica de Fluxo e Datas** | `LocalDateTime` em `Leitura.registradaEm`, `Alerta.geradoEm`, `Alerta.resolvidoEm`, `DadosClima.consultadoEm`; busca por período em `LeituraRepository` |
| **Tratamento de Exceções** | `TratadorGlobalErros` com `@RestControllerAdvice` captura `SateliteNotFoundException`, `SensorNotFoundException`, `AlertaNotFoundException`, `MethodArgumentNotValidException` e `Exception` genérica |
| **VO/DTO** | Records imutáveis separados por responsabilidade: `DadosCadastro*`, `DadosAtualizacao*`, `DadosDetalhamento*`, `DadosListagem*` |
| **Banco de Dados** | MySQL via Spring Data JPA e Flyway (5 migrations versionadas); dados iniciais inseridos automaticamente |
| **WebService/API** | API REST Spring Boot com 21 endpoints documentados; consumo externo da OpenWeatherMap API via `RestTemplate` |
| **Organização** | Estrutura de pacotes por domínio (`controller`, `domain`, `service`, `infra`); nomenclatura em português (convenção do projeto) |
| **Testes** | `SateliteServiceTest` com JUnit 5 + Mockito (testes unitários isolados); `OrbitalWatchApplicationTests` com H2 em memória |

---

## 🔗 Endpoints da API

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/health_check` | Status da API |
| POST | `/satelites` | Cadastrar satélite |
| GET | `/satelites` | Listar satélites ativos (paginado) |
| GET | `/satelites/{id}` | Detalhar satélite |
| PUT | `/satelites` | Atualizar satélite |
| DELETE | `/satelites/{id}` | Desativar satélite |
| POST | `/sensores` | Cadastrar sensor |
| GET | `/sensores` | Listar sensores ativos (paginado) |
| GET | `/sensores/{id}` | Detalhar sensor |
| GET | `/sensores/satelite/{sateliteId}` | Sensores de um satélite |
| PUT | `/sensores` | Atualizar sensor |
| DELETE | `/sensores/{id}` | Desativar sensor |
| POST | `/leituras` | Registrar leitura de telemetria |
| GET | `/leituras/sensor/{sensorId}` | Leituras por sensor (paginado) |
| GET | `/leituras/anomalias` | Todas as leituras anômalas |
| GET | `/leituras/sensor/{id}/periodo?inicio=&fim=` | Leituras por período |
| GET | `/alertas` | Alertas em aberto (paginado) |
| GET | `/alertas/{id}` | Detalhar alerta |
| GET | `/alertas/nivel/{nivel}` | Alertas por nível (INFO / AVISO / CRITICO / EMERGENCIA) |
| PATCH | `/alertas/{id}/resolver` | Marcar alerta como resolvido |
| GET | `/clima/{cidade}` | Dados climáticos reais via OpenWeatherMap |

---

## 🎨 Frontend (Mission Control)

O arquivo `orbital-watch-frontend.html` (na raiz do projeto) é uma interface completa que roda diretamente no navegador e se comunica com a API via `fetch`. Sem dependências externas de npm ou frameworks.

| Aba | Funcionalidade |
|-----|----------------|
| Dashboard | Estatísticas em tempo real, alertas recentes, visualização orbital animada, verificação de saúde da API |
| Satélites | Formulário de cadastro + listagem com desativação |
| Sensores | Formulário de instalação + listagem com limites operacionais |
| Leituras | Registro de telemetria, busca por sensor, medidores visuais de anomalia |
| Alertas | Listagem com filtro por nível e resolução de alertas com um clique |
| Clima | Consulta em tempo real via OpenWeatherMap com cards por cidade |

---

## 🚀 Como executar

### Pré-requisitos

- Java 21
- Maven 3.8+
- MySQL 8.0

### 1. Criar o banco de dados

```sql
CREATE DATABASE orbitalwatch;
```

### 2. Configurar credenciais

Edite `src/main/resources/application.properties`:

```properties
spring.datasource.password=SUA_SENHA_MYSQL
openweathermap.api.key=SUA_CHAVE_OPENWEATHERMAP
```

Chave gratuita em: https://openweathermap.org/api

### 3. Subir a API

```bash
mvn spring-boot:run
```

O Flyway executa as migrations e insere os dados iniciais automaticamente.
API disponível em: `http://localhost:8085`

### 4. Abrir o frontend

Abra o arquivo `orbital-watch-frontend.html` no navegador. O dashboard conecta automaticamente com a API e carrega todos os dados.

---

## 📋 Evidências de execução (cURL)

```bash
# Status da API
curl http://localhost:8085/health_check

# Cadastrar satélite
curl -X POST http://localhost:8085/satelites \
  -H "Content-Type: application/json" \
  -d '{"nome":"Amazonia-2","noradId":"55000","altitudeOrbitalKm":752.0,"inclinacaoGraus":98.4,"tipo":"OBSERVACAO_TERRESTRE","dataLancamento":"2024-03-15T10:00:00"}'

# Listar satélites ativos
curl http://localhost:8085/satelites

# Registrar leitura anômala (gera alerta automático)
curl -X POST http://localhost:8085/leituras \
  -H "Content-Type: application/json" \
  -d '{"sensorId":1,"valor":95.5,"unidade":"°C"}'

# Listar anomalias detectadas
curl http://localhost:8085/leituras/anomalias

# Listar alertas críticos
curl http://localhost:8085/alertas/nivel/CRITICO

# Resolver um alerta
curl -X PATCH http://localhost:8085/alertas/1/resolver

# Consultar dados climáticos reais
curl http://localhost:8085/clima/SaoPaulo
```

---

## 🗺️ Diagrama de Fluxo — Registro de Leitura

```
POST /leituras
      │
      ▼
LeituraController
      │
      ▼
LeituraService.registrarLeitura()
      │
      ├─► SensorService.buscarSensorEntidade(sensorId)
      │         └─► SensorRepository.findById()
      │               └─► [404] SensorNotFoundException
      │
      ├─► sensor.isValorAnomalico(valor)
      │         ├─► FALSE → salva Leitura (anomalia=false)
      │         └─► TRUE  → salva Leitura (anomalia=true)
      │                        └─► classificarNivel()
      │                               └─► AlertaRepository.save(alerta)
      │
      └─► retorna DadosDetalhamentoLeitura (HTTP 201)
```

---

## 🗺️ Diagrama de Fluxo — Tratamento de Erros

```
Qualquer Controller
      │
      ▼ lança exceção
TratadorGlobalErros (@RestControllerAdvice)
      │
      ├─► SateliteNotFoundException   → HTTP 404 + { "message": "..." }
      ├─► SensorNotFoundException     → HTTP 404 + { "message": "..." }
      ├─► AlertaNotFoundException     → HTTP 404 + { "message": "..." }
      ├─► EntityNotFoundException     → HTTP 404 (sem body)
      ├─► MethodArgumentNotValidException → HTTP 400 + [{ "field", "message" }]
      └─► Exception (genérica)        → HTTP 422 + { "message": "..." }
```

---

## 🗺️ Diagrama de Fluxo — Frontend ↔ Backend

```
Browser (orbital-watch-frontend.html)
      │
      │  fetch() com JSON
      ▼
Spring Boot API (localhost:8085)
      │
      ├─► /satelites      → SateliteController → SateliteService → MySQL
      ├─► /sensores       → SensorController   → SensorService   → MySQL
      ├─► /leituras       → LeituraController  → LeituraService  → MySQL
      │                                              └─► AlertaService → MySQL
      ├─► /alertas        → AlertaController   → AlertaService   → MySQL
      └─► /clima/{cidade} → ClimaController    → ClimaService    → OpenWeatherMap API
```

---

## 🗺️ Diagrama de Fluxo — Banco de Dados

```
MySQL: orbitalwatch
      │
      ├─► satelites (id, nome, norad_id, altitude_orbital_km, inclinacao_graus, tipo, status, data_lancamento, ativo)
      │
      ├─► sensores (id, nome, tipo, limite_minimo, limite_maximo, unidade, satelite_id FK, ativo)
      │
      ├─► leituras (id, sensor_id FK, valor, unidade, registrada_em, anomalia, observacao)
      │
      └─► alertas (id, sensor_id FK, leitura_id FK, mensagem, nivel, gerado_em, resolvido, resolvido_em)
```

---

## 🧰 Tecnologias

| Tecnologia | Versão | Uso |
|-----------|--------|-----|
| Java | 21 | Linguagem principal |
| Spring Boot | 3.2.5 | Framework web e injeção de dependência |
| Spring Data JPA | — | ORM e repositórios |
| Flyway | — | Versionamento e migração do banco |
| MySQL | 8.0 | Banco de dados relacional (produção) |
| H2 | — | Banco em memória (testes) |
| Lombok | 1.18.38 | Redução de boilerplate |
| Bean Validation | — | Validação de DTOs com anotações |
| RestTemplate | — | Consumo da API OpenWeatherMap |
| JUnit 5 + Mockito | — | Testes unitários |
| HTML5 / CSS3 / JS | — | Frontend (sem frameworks externos) |

---

## 👥 Integrantes

| Nome | RM |
|------|----|
| Victoria Moura | RM 555474 |
| Renato Cordão | RM 556403 |
| Isadora Meneghetti | RM 556326 |
| Henrique Azevedo | RM 556707 |
| Gustavo Ikeda | RM 554718 |

---

*FIAP — Global Solution 2026 | Turma 3ESA*
