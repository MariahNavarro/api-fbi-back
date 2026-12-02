# FBI Wanted Mobile

Aplicativo em React Native com Expo para gerenciar casos investigativos e consultar a lista pública de procurados do FBI. O CRUD usa a API Spring Boot/MongoDB deste projeto.

## Requisitos

- Node.js LTS e npm
- Expo Go no celular ou um emulador Android/iOS
- Backend Spring Boot e MongoDB em execução

## Instalação e configuração

Na raiz do projeto:

```bash
npm install
```

Configure o endereço do backend em [`services/api.js`](./services/api.js), na constante `API_BASE_URL`:

```js
export const API_BASE_URL = 'http://SEU_IP_LOCAL:8080/api';
```

Substitua `SEU_IP_LOCAL` pelo endereço IP da máquina onde o backend está rodando. `localhost` não aponta para o computador host quando o app roda no celular ou emulador:

- **Dispositivo físico:** use o IP da máquina na mesma rede Wi-Fi do celular, por exemplo `http://192.168.1.25:8080/api`.
- **Emulador Android padrão:** use `http://10.0.2.2:8080/api`.
- **Emulador iOS:** use `http://localhost:8080/api`.

Verifique também se o firewall permite a conexão e se o backend está escutando na interface de rede, não apenas em `localhost`.

## Executar

```bash
npx expo start
```

Leia o QR code com o Expo Go, ou pressione `a` para abrir no emulador Android e `i` para o simulador iOS. O backend deve estar acessível pelo dispositivo escolhido.

## Funcionalidades

- **Meus casos:** lista `GET /api/procurados`, atualização por pull-to-refresh, criação, edição via `PUT /api/procurados/{id}` e exclusão com confirmação via `DELETE`.
- **Novo/editar caso:** título obrigatório, descrição, recompensa, URL da imagem, status de investigação e observações.
- **Lista do FBI:** consulta `GET /api/fbi/externo` no backend e permite salvar um procurado na lista pessoal. O app envia os campos do resumo do FBI no formato esperado pelo backend.

As rotas e nomes dos campos utilizados estão alinhados ao contrato Spring Boot: `fbiUid`, `titulo`, `descricao`, `recompensa`, `imagemUrl`, `statusInvestigacao` e `observacoesUsuario`.
