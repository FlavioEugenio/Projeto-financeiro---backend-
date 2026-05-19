# 💰 Controle Financeiro Pessoal — API REST

> 🎓 Projeto acadêmico desenvolvido durante o curso de Ciência da Computação — UNIESP Centro Universitário.

API REST para gerenciamento financeiro pessoal desenvolvida com Java e Spring Boot. O sistema permite controlar categorias, lançamentos financeiros e contatos de forma organizada e eficiente.

---

## 🚀 Funcionalidades

- 📂 **Gerenciamento de Categorias** — cadastro e organização de categorias financeiras
- 💸 **Lançamentos Financeiros** — registro de receitas e despesas
- 👤 **Gerenciamento de Contatos** — cadastro de pessoas vinculadas aos lançamentos
- 🔗 **API REST** completa com endpoints bem definidos
- 🏗️ **Clean Architecture** — padrão DTOs e Repository Pattern

---

## 🛠️ Tecnologias

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Git](https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white)

- Java
- Spring Boot
- Spring Data JPA
- MySQL + MySQL Workbench
- XAMPP (servidor local MySQL)
- Insomnia (testes de API)

---

## ⚙️ Como rodar

### Pré-requisitos

- Java 17+
- XAMPP instalado e rodando (Apache + MySQL ativos)
- MySQL Workbench (opcional, para visualizar o banco)

### Configuração do banco de dados

1. Abra o **XAMPP** e inicie o módulo **MySQL**
2. Crie o banco de dados no MySQL Workbench ou pelo terminal:

```sql
CREATE DATABASE financeiro;
```

3. Configure as credenciais no arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/financeiro
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

> ⚠️ Certifique-se de que o **XAMPP está rodando** com o módulo **MySQL ativo** antes de iniciar a aplicação.

### Rodando o projeto

```bash
# Clone o repositório
git clone https://github.com/FlavioEugenio/Projeto-financeiro---backend-.git

# Entre na pasta do projeto
cd Projeto-financeiro---backend-

# Rode o projeto
./mvnw spring:boot run
```

A API estará disponível em: `http://localhost:8080`

---

## 📡 Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/categorias` | Lista todas as categorias |
| POST | `/categorias` | Cria uma nova categoria |
| GET | `/lancamentos` | Lista todos os lançamentos |
| POST | `/lancamentos` | Cria um novo lançamento |
| GET | `/pessoas` | Lista todos os contatos |
| POST | `/pessoas` | Cria um novo contato |

> Teste os endpoints com o **Insomnia** ou qualquer cliente HTTP.

---

## 🧠 O que aprendi

- Criação de APIs REST com Spring Boot
- Uso de DTOs para separação de camadas
- Repository Pattern com Spring Data JPA
- Integração com banco de dados MySQL via XAMPP
- Boas práticas de desenvolvimento backend

---

⭐ Se esse projeto te ajudou, deixa uma estrela no repositório — significa muito!
