# PetCare360

Backend Java Spring Boot para monitoramento de pets com coleiras inteligentes.

## Sobre O Projeto

O **PetCare360** e uma API REST desenvolvida para receber, processar e consultar dados simulados de coleiras inteligentes. A aplicacao monitora sinais vitais e comportamentais dos pets, como temperatura, frequencia cardiaca, nivel de atividade, localizacao e bateria.

O projeto vai alem de um CRUD simples: ele processa telemetria IoT, salva historico de sensores, calcula o status atual do pet e gera alertas automaticos quando identifica situacoes fora do normal.

## Integrantes

| Integrante | RM |
|---|---:|
| Arthur Correia Delila | 563806 |
| Gabriel Henrique Souza Goncalves | 563732 |
| Jose Ricardo Pereira Iannuzzi | 564112 |
| Rafael de Freitas Moraes | 563210 |
| Rafael Pascotte Mercadante | 564928 |

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- Bean Validation
- Oracle SQL
- Swagger / OpenAPI
- Maven

## Principais Funcionalidades

- Cadastro e login de usuarios.
- Autenticacao com JWT.
- CRUD de pets.
- Criacao de pet ja vinculando coleira e primeira leitura.
- Recebimento de dados IoT da coleira inteligente.
- Persistencia historica das leituras em `sensor_data`.
- Calculo automatico de status: `NORMAL`, `ALERTA` e `CRITICO`.
- Geracao automatica de alertas.
- Consulta de monitoramento, atividade, localizacao e alertas.
- Listagem paginada e listagem sem paginacao.
- Cache para otimizar consultas.
- Tratamento global de erros.
- Documentacao com Swagger.

## Arquitetura

O projeto segue arquitetura em camadas:

```text
controller -> service -> repository -> database
```

Pacotes principais:

```text
src/main/java/br/com/fiap/petcare360_java
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── security
└── service
```

## Entidades Principais

- `AppUser`
- `Pet`
- `Device`
- `SensorData`
- `Alert`

Relacionamentos:

- Usuario 1:N Pet
- Pet 1:1 Device
- Device 1:N SensorData
- Pet 1:N Alert

## Regras De Negocio IoT

Endpoint principal:

```http
POST /api/iot/data
```

Payload exemplo:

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

Ao receber uma leitura, o backend:

1. Valida o payload.
2. Verifica se o device existe.
3. Verifica se o device esta ativo.
4. Verifica se o device esta vinculado a um pet.
5. Calcula o status da leitura.
6. Salva a leitura como historico.
7. Atualiza bateria e ultimo contato do device.
8. Gera alertas quando necessario.

## Endpoints Principais

### Auth

| Metodo | Endpoint | Descricao |
|---|---|---|
| POST | `/auth/register` | Registra usuario |
| POST | `/auth/login` | Realiza login |

### Pets

| Metodo | Endpoint | Descricao |
|---|---|---|
| GET | `/pets?page=0&size=10` | Lista pets com paginacao |
| GET | `/pets/all` | Lista pets sem paginacao |
| POST | `/pets` | Cadastra pet, coleira e primeira leitura |
| GET | `/pets/{id}` | Consulta pet por ID |
| PUT | `/pets/{id}` | Atualiza pet e registra nova leitura |
| DELETE | `/pets/{id}` | Remove pet e dados vinculados |
| GET | `/pets/{id}/health-status` | Consulta status consolidado |
| GET | `/pets/quick-alerts` | Lista pets em alerta ou critico |
| GET | `/pets/{id}/activity-summary` | Resume atividade das ultimas 24h |

### IoT

| Metodo | Endpoint | Descricao |
|---|---|---|
| POST | `/api/iot/data` | Recebe telemetria da coleira |

### Monitoramento

| Metodo | Endpoint | Descricao |
|---|---|---|
| GET | `/pets/{id}/summary` | Resumo do pet |
| GET | `/pets/{id}/monitoring` | Historico de leituras |
| GET | `/pets/{id}/activity` | Historico de atividade |
| GET | `/pets/{id}/location` | Ultima localizacao |
| GET | `/pets/{id}/alerts` | Alertas do pet |

## Configuracao Do Banco Oracle

O projeto usa variaveis de ambiente para evitar senha no codigo.

Configure antes de executar:

```bash
export ORACLE_DB_URL=jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
export ORACLE_DB_USERNAME=rm564928
export ORACLE_DB_PASSWORD=SUA_SENHA_AQUI
```

Opcionalmente, use o arquivo `.env.example` como modelo para criar um `.env` local. Nao suba o `.env` para o GitHub.

## Como Executar

Na raiz do projeto:

```bash
./mvnw spring-boot:run
```

A API ficara disponivel em:

```text
http://localhost:8080
```

Swagger:

```text
http://localhost:8080/swagger-ui/index.html
```

## Como Testar Rapidamente

1. Registrar usuario em `POST /auth/register`.
2. Fazer login em `POST /auth/login`.
3. Copiar o token retornado.
4. No Swagger ou Postman, usar:

```http
Authorization: Bearer SEU_TOKEN
```

5. Criar pet em `POST /pets`.
6. Enviar telemetria em `POST /api/iot/data`.
7. Consultar alertas em `GET /pets/{id}/alerts`.
8. Consultar status em `GET /pets/{id}/health-status`.

## Exemplo De Cadastro De Pet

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

## Testes

Para executar os testes automatizados:

```bash
./mvnw test
```



