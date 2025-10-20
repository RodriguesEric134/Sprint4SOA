# 🧩 Sprint 4 - Arquitetura Orientada a Serviços e Web Services

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)](https://openjdk.org/projects/jdk/21/)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.1-blue?logo=swagger)](http://localhost:8080/swagger-ui/index.html)
[![Status](https://img.shields.io/badge/status-Em%20desenvolvimento-yellow)](#)

---

## 👨‍💻 Integrantes
- **Eric de Carvalho Rodrigues** – RM550249  
- **Victoria Franceschini Pizza** – RM550609  

---

## 🚀 Sobre o Projeto

Este projeto foi desenvolvido como parte da **Sprint 4** da disciplina **Arquitetura Orientada a Serviços e Web Services**.  
O sistema implementa uma **API REST** em **Spring Boot** com autenticação **JWT**, documentação **Swagger/OpenAPI**, e persistência em banco de dados **H2**.

### ⚙️ Funcionalidades Principais

- Autenticação de usuários (registro e login com JWT)
- CRUD completo de produtos (Create, Read, Update, Delete)
- Controle de acesso via token
- Documentação Swagger disponível em `/swagger-ui/index.html`
- Banco de dados em memória (H2)
- Testes automatizados (unitários e de integração)

---

## 🧱 Estrutura de Pacotes

```
src/
 └── main/java/com/fiap/sprint4/soa_webservices/
     ├── config/               # Configurações gerais (Swagger, OpenAPI)
     ├── controller/           # Controladores REST
     ├── domain/               # Entidades e DTOs
     ├── exception/            # Tratamento de exceções personalizadas
     ├── repository/           # Interfaces JPA Repository
     ├── security/             # Filtros e configuração JWT
     └── service/              # Regras de negócio e lógica de serviço
```

---

## 🧩 Endpoints Principais

### 🔐 Autenticação
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/auth/register` | Registra um novo usuário |
| POST | `/auth/login` | Gera o token JWT para autenticação |

### 🛒 Produtos
| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| POST | `/products` | Cria um novo produto |
| GET | `/products` | Lista todos os produtos |
| GET | `/products/{id}` | Busca produto por ID |
| PUT | `/products/{id}` | Atualiza um produto |
| DELETE | `/products/{id}` | Remove um produto |

---

## 🔑 Autenticação JWT

1. Registre um novo usuário:
```json
POST /auth/register
{
  "username": "eric",
  "password": "123456"
}
```
2. Faça login para obter o token:
```json
POST /auth/login
{
  "username": "eric",
  "password": "123456"
}
```
3. Use o token retornado no cabeçalho das requisições protegidas:
```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

---

## 📘 Documentação Swagger

Após iniciar o projeto, acesse:

🔗 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

Use o botão **Authorize** e insira **apenas o token JWT (sem “Bearer”)**.

---

## 🧪 Testes Automatizados

Para executar os testes unitários e de integração:

```bash
mvn clean test
```

Os testes cobrem:
- Registro e login de usuário
- Criação de produtos autenticada
- Validação de duplicidade de nome
- Atualização e remoção de produtos

---

## 🧰 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Security + JWT**
- **Spring Data JPA (H2)**
- **Swagger / OpenAPI 3.1**
- **JUnit 5 / Mockito**

---

## ⚙️ Como Executar Localmente

1. Clone este repositório:
```bash
git clone https://github.com/usuario/sprint4-soa-webservices.git
```
2. Acesse a pasta do projeto:
```bash
cd sprint4-soa-webservices
```
3. Execute a aplicação:
```bash
mvn spring-boot:run
```
4. Acesse:
- API: [http://localhost:8080](http://localhost:8080)
- Swagger: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

---

## 📄 Licença
Projeto acadêmico desenvolvido para a **FIAP - Faculdade de Informática e Administração Paulista**, sem fins comerciais.
