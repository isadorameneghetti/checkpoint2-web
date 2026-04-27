# Checkpoint 2 – API ReST de Pedidos

**Disciplina:** Arquitetura SOA e Web Services  
**Professor:** Carlos Eduardo Machado de Oliveira  
**Entrega:** 02/05/2026

---

## 👥 Integrantes do Grupo

| Nome | RM |
|------|----|
| Isadora Meneghetti | RM556326 |
| Gustavo Ikeda | RM554718 |
| Henrique Azevedo | RM556707 |

---

## 📋 Sobre o Projeto

API RESTful desenvolvida com **Spring Boot** para gerenciamento de pedidos de clientes, aplicando os conceitos de arquitetura SOA e CRUD básico.

### Tecnologias utilizadas

- Java 21
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Spring Validation
- Lombok 1.18.36
- H2 Database (banco em arquivo local)
- Flyway Migrations
- Maven

---

## 🗂️ Estrutura do Projeto

```
src/main/java/br/com/fiap3ESA/checkpoint2/
├── Checkpoint2Application.java
├── controller/
│   └── PedidoController.java
├── model/
│   └── Pedido.java
├── repository/
│   └── PedidoRepository.java
└── service/
    └── PedidoService.java

src/main/resources/
├── application.properties
└── db/migration/
    └── V1__create_pedidos_table.sql
```

---

## 🚀 Como executar

### Pré-requisitos
- Java 21 instalado  
- Maven instalado (ou use a wrapper `./mvnw`)

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/isadorameneghetti/checkpoint2-web.git
cd checkpoint2-web

# 2. Execute o projeto
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8085`  
Console H2: `http://localhost:8085/h2-console`

> **Configuração do H2 Console:**  
> JDBC URL: `jdbc:h2:file:~/checkpoint2db` | User: `sa` | Password: `password`

---

## 📡 Endpoints

| Método | Endpoint | Descrição | Status de sucesso |
|--------|----------|-----------|-------------------|
| `POST` | `/pedidos` | Cria um novo pedido | 201 Created |
| `GET` | `/pedidos` | Lista todos os pedidos | 200 OK |
| `GET` | `/pedidos/{id}` | Busca um pedido por ID | 200 OK |
| `PUT` | `/pedidos/{id}` | Atualiza um pedido existente | 200 OK |
| `DELETE` | `/pedidos/{id}` | Remove um pedido por ID | 204 No Content |

---

## 🧪 Exemplos de Requisições

### POST /pedidos
```json
{
  "clienteNome": "Maria Silva",
  "valorTotal": 150.00
}
```

### PUT /pedidos/{id}
```json
{
  "clienteNome": "Maria Oliveira",
  "valorTotal": 200.00,
  "dataPedido": "2026-04-27"
}
```

---

## ✅ Validações

| Campo | Regra |
|-------|-------|
| `clienteNome` | Obrigatório (não pode ser vazio) |
| `valorTotal` | Não pode ser negativo (mínimo 0.0) |
| `dataPedido` | Preenchida automaticamente via `@PrePersist` |
