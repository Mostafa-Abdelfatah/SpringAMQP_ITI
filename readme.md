# SpringAMQP_ITI

This project is a simple tutorial on `Rabbitmq + Spring Boot`. 
I created 1 queue and bind it to direct exchange, you can see the queue and binding rule and exchange in `ConsumerConfig.java` also in `ProducerConfig.java`.

## Services
- **RabbitMQ** - Message broker (port 5672, Management UI 15672)
- **Producer** - Spring Boot REST API (port 8080)
- **Consumer** - Spring Boot REST API (port 8081)
- **Frontend** - Nginx (port 3000)

## Endpoints
| Service     | URL                                     |
|-------------|-----------------------------------------|
| Frontend    | http://localhost:3000                   |
| Producer    | http://localhost:8080/producer/sendmsg  |
| Consumer    | http://localhost:8081/consumer/messages |
| RabbitMQ UI | http://localhost:15672                  |

## How to run

- first build docker
```bash
docker compose up --build
```
- testing from terminal
    - send message
    ```bash
    curl -X POST http://localhost:8080/producer/sendmsg \
     -H "Content-Type: application/json" \
     -d '{"sender":"Alice","content":"Hello!"}' -w "\n"
    ```
    - get message
    ```bash
      curl http://localhost:8081/consumer/messages -w "\n"
    ```
- testing from the front
    go to url : http://localhost:3000/

- every msg will be display in console if you not detach from the container
![from terminal](./images/terminal.png)
![from consol](./images/console.png)
![from frontend sent msg.](./images/fron1.png)
![from frontend display msg.](./images/front2.png)

