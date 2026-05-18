# FACULDADE DE INFORMATICA E ADMINISTRACAO PAULISTA

## Analise E Desenvolvimento De Sistemas

# PETCARE360

**Disciplina:** Java Advanced  
**Entrega:** 1o Sprint  
**Projeto:** Backend Java Spring Boot para monitoramento de pets com coleiras inteligentes  
**Banco de dados:** Oracle SQL

## Integrantes

| Integrante | RM |
|---|---:|
| Arthur Correia Delila | 563806 |
| Gabriel Henrique Souza Goncalves | 563732 |
| Jose Ricardo Pereira Iannuzzi | 564112 |
| Rafael de Freitas Moraes | 563210 |
| Rafael Pascotte Mercadante | 564928 |

---

# 1. Solicitacao Do Challenge

Desenvolver uma solucao tecnologica utilizando conceitos de **Java** e **Spring Boot**.

A solucao deve ser capaz de persistir, gerenciar e consultar dados em um SGBD relacional, podendo ser H2 ou Oracle. Entretanto, apenas operacoes de CRUD nao sao suficientes para resolver o problema proposto no Challenge.

Dentro do contexto apresentado, a equipe deve:

- Criar uma aplicacao Java com Spring Boot que ajude a resolver um problema real.
- Respeitar os fundamentos da Programacao Orientada a Objetos.
- Criar entidades relacionadas e mapeadas com JPA.
- Garantir coesao e desacoplamento.
- Usar Design Patterns com prudencia.
- Utilizar JPQL e/ou Spring Data JPA Query Methods.
- Respeitar os conceitos fundamentais de APIs REST.
- Versionar os artefatos em repositorio publico no GitHub.

Requisitos tecnicos:

- Validacao de campos com Bean Validation.
- Paginacao de resultados.
- Ordenacao de resultados.
- Busca com parametros.
- Uso de cache para otimizar requisicoes.
- Tratamento de erros e excecoes.
- Utilizacao de DTOs.
- Documentacao com Swagger.
- Testes dos endpoints usando Postman, Insomnia ou Swagger.

---

# 2. Descricao Do Projeto

O **PetCare360** e uma API REST desenvolvida com **Java 21** e **Spring Boot** para monitoramento de pets por meio de coleiras inteligentes.

A coleira envia dados simulados para o backend, como:

- Temperatura corporal.
- Frequencia cardiaca.
- Nivel de atividade.
- Localizacao.
- Bateria.

O sistema valida os dados recebidos, salva o historico das leituras, calcula o estado atual do pet e gera alertas automaticos quando identifica sinais fora do normal.

Assim, o projeto nao se limita a CRUD. Ele possui uma regra de negocio central relacionada ao processamento de dados IoT e monitoramento preventivo da saude animal.

---

# 3. Problema Resolvido

Tutores nem sempre conseguem acompanhar a saude do pet em tempo real. Alteracoes de temperatura, batimentos cardiacos altos, baixa atividade ou bateria baixa da coleira podem indicar risco.

O PetCare360 resolve esse problema ao centralizar as leituras da coleira inteligente e permitir:

- Cadastro de usuarios e pets.
- Vinculo de pet com coleira inteligente.
- Recebimento de telemetria IoT.
- Historico de leituras.
- Consulta de status atual.
- Geracao de alertas.
- Consulta de atividade, localizacao e monitoramento.

---

# 4. Cronograma De Desenvolvimento

| Fase | Atividade | Responsavel | Periodo | Status |
|---|---|---|---|---|
| 1 | Gestao de equipe, requisitos tecnicos e arquitetura IoT | Rafael de Freitas Moraes | 26/04/2026 a 30/04/2026 | Finalizada |
| 2 | APIs Spring Boot, monitoramento de saude e processamento IoT | Rafael Pascotte Mercadante | 01/05/2026 a 12/05/2026 | Finalizada |
| 3 | Banco de dados e integracao dos fluxos de sensores | Arthur Correia Delila e Gabriel Henrique Souza Goncalves | 01/05/2026 a 10/05/2026 | Finalizada |
| 4 | Testes, seguranca e documentacao tecnica | Jose Ricardo Pereira Iannuzzi e Rafael de Freitas Moraes | 11/05/2026 a 15/05/2026 | Finalizada |

---

# 5. Arquitetura Da Solucao

A aplicacao segue arquitetura em camadas:

- `controller`: expoe endpoints REST.
- `service`: concentra regras de negocio.
- `repository`: acessa o banco com Spring Data JPA.
- `model`: representa entidades JPA.
- `dto`: define objetos de entrada e saida.
- `security`: configura autenticacao JWT.
- `exception`: padroniza erros da API.
- `config`: configuracoes gerais, como Swagger.

Principais componentes:

- `AuthController`
- `PetController`
- `IotController`
- `MonitoringController`
- `AuthService`
- `PetService`
- `IotProcessingService`
- `MonitoringService`
- `AppUserRepository`
- `PetRepository`
- `DeviceRepository`
- `SensorDataRepository`
- `AlertRepository`

**Diagrama de arquitetura:** `documentos/diagramas/01-arquitetura-petcare360.mmd`

---

# 6. Classes De Dominio

## AppUser

Representa o usuario/tutor da plataforma.

Campos principais:

- `id`
- `name`
- `email`
- `passwordHash`
- `createdAt`

Relacionamento:

- Um usuario possui varios pets.

## Pet

Representa o animal monitorado.

Campos principais:

- `id`
- `name`
- `age`
- `weight`
- `breed`
- `deviceId`
- `createdAt`

Relacionamentos:

- Pertence a um usuario.
- Possui uma coleira inteligente.
- Possui alertas.

## Device

Representa a coleira inteligente.

Campos principais:

- `id`
- `deviceId`
- `status`
- `battery`
- `lastSeen`

Relacionamentos:

- Pertence a um pet.
- Possui varias leituras historicas.

## SensorData

Representa uma leitura historica da coleira.

Campos principais:

- `id`
- `timestamp`
- `temperature`
- `heartRate`
- `activityLevel`
- `latitude`
- `longitude`
- `battery`
- `status`

## Alert

Representa um alerta gerado para o pet.

Campos principais:

- `id`
- `type`
- `message`
- `level`
- `createdAt`

**Diagrama de classes:** `documentos/diagramas/02-diagrama-classes-entidades.mmd`

---

# 7. DER E Banco De Dados

O projeto utiliza Oracle SQL com as tabelas principais:

- `users`
- `pets`
- `devices`
- `sensor_data`
- `alerts`

Relacionamentos:

- `users` 1:N `pets`
- `pets` 1:1 `devices`
- `devices` 1:N `sensor_data`
- `pets` 1:N `alerts`

Constraints importantes:

- `users.email` e unico.
- `pets.device_id` e unico.
- `devices.device_id` e unico.
- `devices.pet_id` e unico.
- `sensor_data.device_id_fk` referencia `devices.id`.
- `alerts.pet_id` referencia `pets.id`.

**DER:** `documentos/diagramas/03-der-petcare360.mmd`

---

# 8. Regras De Negocio IoT

Endpoint principal:

```http
POST /api/iot/data
```

Payload:

```json
{
  "deviceId": "COLLAR_001",
  "timestamp": "2026-04-27T10:30:00Z",
  "temperature": 38.5,
  "heartRate": 110,
  "activityLevel": 72,
  "latitude": -23.6815,
  "longitude": -46.8755,
  "battery": 85
}
```

Ao receber os dados, o sistema:

1. Valida o payload.
2. Verifica se o device existe.
3. Verifica se o device esta ativo.
4. Verifica se o device esta vinculado a um pet.
5. Calcula o status da leitura.
6. Salva a leitura como historico.
7. Atualiza bateria e ultimo contato do device.
8. Gera alertas quando necessario.
9. Atualiza o estado refletido nas consultas seguintes.

Regras de status:

| Condicao | Status |
|---|---|
| Temperatura maior que 39 | ALERTA |
| Temperatura maior ou igual a 41 | CRITICO |
| Batimentos maiores que 130 | ALERTA |
| Batimentos maiores ou iguais a 160 | CRITICO |
| Atividade menor que 15 | ALERTA |
| Bateria menor que 20 | ALERTA |
| Sem risco identificado | NORMAL |

**Fluxo IoT:** `documentos/diagramas/04-fluxo-iot.mmd`

---

# 9. API REST

## Autenticacao

| Metodo | Endpoint | Descricao |
|---|---|---|
| POST | `/auth/register` | Cadastra usuario |
| POST | `/auth/login` | Autentica usuario |

## Pets

| Metodo | Endpoint | Descricao |
|---|---|---|
| GET | `/pets?page=0&size=10` | Lista pets com paginacao |
| GET | `/pets/all` | Lista pets sem paginacao |
| POST | `/pets` | Cria pet, device e primeira leitura |
| GET | `/pets/{id}` | Consulta pet por ID |
| PUT | `/pets/{id}` | Atualiza pet e registra nova leitura |
| DELETE | `/pets/{id}` | Remove pet e dados vinculados |
| GET | `/pets/{id}/health-status` | Status consolidado de saude |
| GET | `/pets/quick-alerts` | Pets em alerta ou critico |
| GET | `/pets/{id}/activity-summary` | Resumo das ultimas 24h |

## IoT

| Metodo | Endpoint | Descricao |
|---|---|---|
| POST | `/api/iot/data` | Recebe dados da coleira |

## Monitoramento

| Metodo | Endpoint | Descricao |
|---|---|---|
| GET | `/pets/{id}/summary` | Resumo do pet |
| GET | `/pets/{id}/monitoring` | Historico de leituras |
| GET | `/pets/{id}/activity` | Historico de atividade |
| GET | `/pets/{id}/location` | Ultima localizacao |
| GET | `/pets/{id}/alerts` | Alertas do pet |

---

# 10. Requisitos Tecnicos Atendidos

| Requisito | Como foi atendido |
|---|---|
| Java com Spring Boot | Projeto criado com Spring Boot e Maven |
| Persistencia em SGBD relacional | Oracle SQL com Spring Data JPA |
| POO | Entidades, services e responsabilidades separadas |
| JPA | Entidades com `@Entity`, relacionamentos e repositories |
| Coesao e desacoplamento | Separacao por controller, service, repository, dto e model |
| Design Patterns | DTO Pattern, Repository Pattern, Service Layer e Mapper |
| Query Methods | Repositories usam metodos do Spring Data JPA |
| RESTful | Endpoints organizados por recursos e verbos HTTP |
| Bean Validation | DTOs com anotacoes de validacao |
| Paginacao | `GET /pets`, monitoramento e alertas |
| Ordenacao | Consultas com `PageRequest` e `Sort` |
| Busca com parametros | Consultas por ID, pet, device e usuario autenticado |
| Cache | Uso de `@Cacheable` e `@CacheEvict` |
| Tratamento de erros | `ApiException` e `GlobalExceptionHandler` |
| DTOs | Requests e responses separados das entidades |
| Swagger | Documentacao OpenAPI disponivel |
| Alem de CRUD | Processamento IoT, status, historico e alertas |

---

# 11. Seguranca

A aplicacao utiliza **Spring Security** com **JWT**.

Rotas publicas:

- `/auth/register`
- `/auth/login`
- `/swagger-ui/**`
- `/v3/api-docs/**`

Demais rotas exigem:

```http
Authorization: Bearer <token>
```

As senhas sao armazenadas com hash, usando BCrypt.

---

# 12. Testes Pelo Swagger

Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```

Fluxo sugerido:

1. Criar usuario em `POST /auth/register`.
2. Fazer login em `POST /auth/login`.
3. Copiar o token JWT.
4. Clicar em `Authorize` no Swagger.
5. Criar pet em `POST /pets`.
6. Enviar leitura IoT em `POST /api/iot/data`.
7. Consultar `GET /pets/{id}`.
8. Consultar `GET /pets/{id}/alerts`.
9. Consultar `GET /pets/{id}/health-status`.
10. Verificar os registros no Oracle.

Exemplo de criacao de pet:

```json
{
  "name": "Thor",
  "age": 4,
  "weight": 12.5,
  "breed": "Golden Retriever",
  "deviceId": "COLLAR_001",
  "initialSensorData": {
    "timestamp": "2026-04-27T10:30:00Z",
    "temperature": 38.5,
    "heartRate": 110,
    "activityLevel": 72,
    "latitude": -23.6815,
    "longitude": -46.8755,
    "battery": 85
  }
}
```

Exemplo de leitura IoT com alerta:

```json
{
  "deviceId": "COLLAR_001",
  "timestamp": "2026-04-27T12:00:00Z",
  "temperature": 40.2,
  "heartRate": 145,
  "activityLevel": 10,
  "latitude": -23.6815,
  "longitude": -46.8755,
  "battery": 18
}
```

Resultado esperado:

- Nova linha em `sensor_data`.
- Atualizacao de `battery` e `last_seen` em `devices`.
- Criacao de alertas em `alerts`.
- Status do pet refletido nas consultas seguintes.

---

# 13. Execucao E Configuracao

O projeto usa variaveis de ambiente para nao expor senha no codigo:

```properties
spring.datasource.url=${ORACLE_DB_URL}
spring.datasource.username=${ORACLE_DB_USERNAME}
spring.datasource.password=${ORACLE_DB_PASSWORD}
```

Exemplo:

```bash
export ORACLE_DB_URL=jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
export ORACLE_DB_USERNAME=rm564928
export ORACLE_DB_PASSWORD=SUA_SENHA_AQUI
```

Rodar:

```bash
./mvnw spring-boot:run
```

Testar conexao:

```bash
./mvnw test
```

Arquivo auxiliar:

- `documentos/teste-conexao-oracle.md`

---

# 14. Gestao De Configuracao

O projeto deve estar em um repositorio publico no GitHub.

Devem subir:

- Codigo-fonte.
- `README.md`.
- Pasta `documentos`.
- Documentacao completa.
- Diagramas.
- Prints de testes.
- Collection do Postman ou Insomnia, se usada.
- `.env.example`.

Nao devem subir:

- `.env` com senha real.
- Tokens JWT reais.
- Senhas.
- Pasta `target/`.

---

# 15. Resumo Da Pontuacao

| Criterio | Atendimento |
|---|---|
| Cronograma | Incluido na documentacao |
| Arquitetura | Diagrama separado em `documentos/diagramas` |
| Classes de dominio | Descritas na documentacao |
| Diagrama de classes | Arquivo Mermaid separado |
| DER | Arquivo Mermaid separado |
| Entidades JPA | Implementadas no codigo |
| RESTful | Endpoints com verbos HTTP adequados |
| GitHub | Projeto pronto para repositorio publico |
| Testes | Fluxo de testes documentado para Swagger/Postman |

---

# 16. Conclusao

O PetCare360 atende aos requisitos da Sprint por implementar uma API Java Spring Boot com persistencia em Oracle, entidades JPA relacionadas, arquitetura em camadas, DTOs, validacoes, seguranca JWT, Swagger, cache, tratamento de excecoes e endpoints REST.

O diferencial do projeto esta no processamento de dados IoT da coleira inteligente, com historico de sensores, calculo de status, sincronizacao do estado atual do pet e geracao automatica de alertas.
