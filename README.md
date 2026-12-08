# sboot-cmdev-ibm-mq-demo

Projeto Spring Boot 4.2.0 com Maven e Java 27 para conexão ao IBM MQ em container Docker.

## Pré-requisitos

- Java 27
- Container IBM MQ em execução a partir de `/mnt/devdisk/workspaces/docker-files-repository/ibm-mq/docker-compose.yml`

## Configuração da senha

A aplicação lê a senha do usuário `app` via variável de ambiente `IBM_MQ_PASSWORD`:

```bash
export IBM_MQ_PASSWORD="$(tr -d '\r\n' < /mnt/devdisk/workspaces/docker-files-repository/ibm-mq/secrets/mq_app_password.txt)"
```

## Execução

```bash
./mvnw spring-boot:run
```

## Teste manual

Publicar um pedido na fila `DEV.QUEUE.1`:

```bash
curl -s -X POST http://localhost:8083/v1/api/order \
  -H "Content-Type: application/json" \
  -d '{"id":1,"name":"Notebook","description":"Dev machine","price":8500.0}'
```

Console web do IBM MQ: `https://localhost:9443/ibmmq/console`
