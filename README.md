# 📚 CRUD de Usuários - Spring Boot

Um projeto simples de **CRUD (Create, Read, Update e Delete)** desenvolvido com **Java 17** e **Spring Boot**, utilizando **Spring Data JPA**, **Lombok** e banco de dados **H2 em memória**.

Este projeto foi desenvolvido com o objetivo de praticar os principais conceitos do ecossistema Spring e servir como parte do meu portfólio.

---

## 🚀 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Lombok
- H2 Database (In-Memory)
- Maven

---

## 📋 Funcionalidades

- ✅ Cadastrar um usuário
- ✅ Listar todos os usuários
- ✅ Buscar usuário por email
- ✅ Atualizar informações de um usuário
- ✅ Remover usuário
- ✅ Persistência utilizando JPA
- ✅ Banco H2 em memória para testes rápidos

---

## 📂 Estrutura do Projeto

```
src
├── main
│   ├── java
│   │   └── com
│   │       └── campregheer
│   │           ├── business
│   │           ├── controller
│   │           ├── infrastructure
│   │           └── CrudApplication.java
│   │
│   └── resources
│       └── application.properties
└── test
```

---

## ⚙️ Como executar

### Clone o repositório

```bash
git clone https://github.com/campregheer/cadastro-user.git
```

Entre na pasta

```bash
cd adastro-user
```

Execute a aplicação

```bash
./mvnw spring-boot:run
```

Ou

```bash
mvn spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8081
```

---

## 🗄️ Banco H2

Como o banco é **em memória**, todos os dados são apagados quando a aplicação é encerrada.

### Console H2

```
http://localhost:8081/h2-console
```

Configuração padrão:

| Campo | Valor                  |
|--------|------------------------|
| JDBC URL | `jdbc:h2:mem:usuarios` |
| User Name | `sa`                   |
| Password | *(vazio)*              |

---



## 🧪 Exemplo de JSON

### Criar usuário

```json
{
    "name": "Daniel",
    "email": "daniel@email.com"
}
```

Resposta

```json
{
    "id": 1,
    "name": "Daniel",
    "email": "daniel@email.com"
}
```

---

## 📌 Objetivos do Projeto

Este projeto foi desenvolvido para praticar:

- Desenvolvimento de APIs REST
- Arquitetura em camadas
- Spring Boot
- Spring Data JPA
- Persistência de dados
- Operações CRUD
- Uso do Lombok para redução de código boilerplate
- Integração com banco H2

---



## 👨‍💻 Autor

Desenvolvido por **Daniel Junior**.

Caso tenha sugestões ou queira trocar ideias sobre desenvolvimento Java, fique à vontade para entrar em contato.

---

## 📄 Licença

Este projeto está sob a licença MIT. Sinta-se livre para utilizá-lo como base para estudos.
