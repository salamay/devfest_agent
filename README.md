# Order Agent — AI agent in Spring Boot with LangChain4j + OpenAI

A small demo showing how to put an AI agent on top of an ordinary Spring Boot backend.
Orders are kept in memory (no database, no security).

## Structure

```
com.demo.orderagent
├── controller/        OrderController (REST + agent endpoint), GlobalExceptionHandler
├── service/           OrderService  ← all business logic
├── repository/        OrderRepository (in-memory ConcurrentHashMap)
├── model/             Order
├── dto/               CreateOrderRequest, ChatRequest, ChatResponse, OrderCountResponse
├── config/            AgentConfig (per-user chat memory)
└── agent/
    ├── assistant/     OrderAssistant  ← @AiService interface (the agent)
    └── tools/         OrderTools      ← @Tool methods the LLM can call
```

How it fits together: `OrderController → OrderAssistant (LLM) → OrderTools → OrderService`.
The REST endpoints and the agent share the same `OrderService`, so the agent follows the same rules.

## Run

Requires Java 21 and Maven.

```bash
export OPENAI_API_KEY=sk-...        # Windows PowerShell: $env:OPENAI_API_KEY="sk-..."
mvn spring-boot:run
```

## Classic endpoints

```bash
# Create an order
curl -X POST localhost:8080/api/orders -H "Content-Type: application/json" \
  -d '{"userId":"ayo","productName":"Laptop","quantity":1,"unitPrice":850000}'

# Orders by user
curl localhost:8080/api/orders/user/ayo

# Total number of orders
curl localhost:8080/api/orders/count
```

## Agent endpoint

```bash
curl -X POST localhost:8080/api/orders/agent/chat -H "Content-Type: application/json" \
  -d '{"userId":"ayo","message":"Order 2 bags of rice at 75000 each"}'

curl -X POST localhost:8080/api/orders/agent/chat -H "Content-Type: application/json" \
  -d '{"userId":"ayo","message":"What have I ordered so far, and what is my total spend?"}'

curl -X POST localhost:8080/api/orders/agent/chat -H "Content-Type: application/json" \
  -d '{"userId":"ayo","message":"How many orders are in the system?"}'

# Missing details → the agent asks instead of guessing
curl -X POST localhost:8080/api/orders/agent/chat -H "Content-Type: application/json" \
  -d '{"userId":"tunde","message":"I want to order some shoes"}'
```

Watch the console: `[TOOL] ...` lines show which tool the model chose and with what arguments,
and request/response logging shows the raw OpenAI tool-call messages.

## Config

`src/main/resources/application.yml` — change `model-name` to use another OpenAI model.
Turn off `log-requests` / `log-responses` if the output is too noisy.
