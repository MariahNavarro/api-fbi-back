# FBI Wanted API

API REST em Java 17 e Spring Boot para cadastrar e acompanhar procurados e casos investigativos. Os registros são persistidos no MongoDB. Há também um endpoint auxiliar que consulta a lista pública de procurados do FBI.

## Pré-requisitos

- Java 17 ou superior
- Maven 3.6 ou superior
- MongoDB em execução local ou uma instância MongoDB acessível

## Configuração do MongoDB

Por padrão, a aplicação usa:

```text
mongodb://localhost:27017/fbi_wanted_db
```

O MongoDB cria o banco e a coleção `procurados` quando o primeiro documento é salvo. Para usar outra instância, defina `MONGODB_URI` antes de iniciar a aplicação.

PowerShell:

```powershell
$env:MONGODB_URI = "mongodb://usuario:senha@host:27017/fbi_wanted_db?authSource=admin"
```

Linux/macOS:

```bash
export MONGODB_URI="mongodb://usuario:senha@host:27017/fbi_wanted_db?authSource=admin"
```

## Executar

Na raiz do projeto:

```bash
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`. Para executar os testes:

```bash
mvn test
```

Também é possível empacotar e executar o JAR:

```bash
mvn clean package
java -jar target/fbi-wanted-api-0.0.1-SNAPSHOT.jar
```

## Endpoints

### Criar procurado

`POST /api/procurados` — retorna `201 Created`.

```bash
curl -X POST http://localhost:8080/api/procurados \
  -H "Content-Type: application/json" \
  -d '{
    "fbiUid": "abc123",
    "titulo": "Nome do procurado",
    "descricao": "Descrição do caso",
    "recompensa": "Até US$ 10.000",
    "imagemUrl": "https://example.com/imagem.jpg",
    "statusInvestigacao": "Em aberto",
    "observacoesUsuario": "Anotação adicionada pelo usuário"
  }'
```

O campo `titulo` é obrigatório. O MongoDB gera `id` automaticamente.

### Listar todos os registros

`GET /api/procurados` — retorna `200 OK`.

```bash
curl http://localhost:8080/api/procurados
```

### Buscar por ID

`GET /api/procurados/{id}` — retorna `200 OK` ou `404 Not Found`.

```bash
curl http://localhost:8080/api/procurados/ID_DO_DOCUMENTO
```

### Atualizar registro

`PUT /api/procurados/{id}` — substitui os dados do registro e retorna `200 OK` ou `404 Not Found`. Envie o documento com o título:

```bash
curl -X PUT http://localhost:8080/api/procurados/ID_DO_DOCUMENTO \
  -H "Content-Type: application/json" \
  -d '{
    "fbiUid": "abc123",
    "titulo": "Nome atualizado",
    "descricao": "Descrição atualizada",
    "recompensa": "Até US$ 20.000",
    "imagemUrl": "https://example.com/imagem-atualizada.jpg",
    "statusInvestigacao": "Prioritário",
    "observacoesUsuario": "Nova anotação"
  }'
```

### Remover registro

`DELETE /api/procurados/{id}` — retorna `204 No Content` ou `404 Not Found`.

```bash
curl -i -X DELETE http://localhost:8080/api/procurados/ID_DO_DOCUMENTO
```

### Consultar a lista pública do FBI

`GET /api/fbi/externo` — retorna `200 OK` com uma lista simplificada dos resultados da API do FBI. O campo `imageUrl` corresponde ao `original` da primeira imagem (`images[0].original`) quando disponível.

```bash
curl http://localhost:8080/api/fbi/externo
```

Exemplo de item retornado:

```json
{
  "uid": "abc123",
  "title": "Wanted person",
  "description": "Case description",
  "reward_text": "Up to $10,000",
  "imageUrl": "https://www.fbi.gov/wanted/image.jpg"
}
```

## CORS

O CORS está habilitado globalmente para qualquer origem, com os métodos `GET`, `POST`, `PUT`, `DELETE` e `OPTIONS`. Essa configuração é voltada ao desenvolvimento; em produção, restrinja as origens conforme o domínio utilizado pelo aplicativo.
