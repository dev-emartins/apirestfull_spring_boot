# API RESTful Spring Boot - Produtos e Clientes

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-green.svg)  
![Java](https://img.shields.io/badge/Java-21-blue.svg)

API RESTful desenvolvida com Spring Boot para gerenciamento de produtos e clientes, com documentação Swagger UI integrada.

---

## 📋 Índice

- [📚 Documentação da API](#-documentação-da-api)
- [💻 Como rodar o projeto](#-como-rodar-o-projeto)
  - [Pré-requisitos](#pré-requisitos)
  - [Instalação](#instalação)
- [🗄 Banco de Dados](#-banco-de-dados)
- [📊 Monitoramento](#-monitoramento)
- [📌 Anotações utilizadas](#-anotações-utilizadas)
- [📜 Endpoints](#-endpoints)
- [🧩 Esquemas (Schemas)](#-esquemas-schemas)

---

## 📚 Documentação da API

Documentação interativa via Swagger UI:  

🔗 [Swagger UI](http://localhost:8080/swagger-ui.html)  
🔗 [OpenAPI Docs (JSON)](http://localhost:8080/v3/api-docs)

---

## 💻 Como rodar o projeto

### Pré-requisitos

- Java JDK 21+
- Gradle 8.0+
- Git

### Instalação

```bash
git clone https://github.com/seu-usuario/apirestfull_spring_boot.git
cd apirestfull_spring_boot/
./gradlew bootRun
```

---

## 🗄 Banco de Dados

- **H2 Database** (em memória)
- **Flyway** cria as tabelas automaticamente na inicialização
- Console H2: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
  - JDBC URL: `jdbc:h2:mem:data_db`

---

## 📊 Monitoramento

- **Spring Boot Actuator**
- Endpoint de saúde: [http://localhost:8080/actuator/health](http://localhost:8080/actuator/health)

---

## 📌 Anotações utilizadas

- `@Entity`, `@Id`, `@GeneratedValue`, `@Repository`
- `@Data` (Lombok)
- Relacionamentos: `@OneToOne`, `@OneToMany`, `@ManyToOne`
- `@JoinColumn` para chave estrangeira
- `mappedBy` para mapeamento bidirecional

---

## 📜 Endpoints

### **Produto Controller**
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/produtos/{id}` | Busca um produto pelo ID |
| `PUT` | `/produtos/{id}` | Atualiza um produto pelo ID |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID |
| `GET` | `/produtos` | Lista todos os produtos |
| `POST` | `/produtos` | Cria um novo produto |
| `GET` | `/produtos/prefix/{prefix}` | Busca produtos pelo prefixo |

### **Cliente Controller**
| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/clientes/{id}` | Busca um cliente pelo ID |
| `PUT` | `/clientes/{id}` | Atualiza um cliente pelo ID |
| `DELETE` | `/clientes/{id}` | Remove um cliente pelo ID |
| `GET` | `/clientes` | Lista todos os clientes |
| `POST` | `/clientes` | Cria um novo cliente |
| `GET` | `/clientes/prefix/{prefix}` | Busca clientes pelo prefixo |

---

## 🧩 Esquemas (Schemas)

- **ProdutoRequestDTO**  
- **ProdutoResponseDTO**  
- **ClienteRequestDTO**  
- **ClienteResponseDTO**  
