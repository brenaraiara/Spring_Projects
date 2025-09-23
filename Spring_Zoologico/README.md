# API Zoológico

API REST desenvolvida em **Spring Boot** para gerenciar informações de um zoológico, permitindo CRUD de animais, cuidadores, habitats e envio de e-mails.

---

## Tecnologias utilizadas

- Java 21
- Spring Boot 3.5.5
- Spring Data JPA
- MySQL
- Spring Mail (SMTP Mailtrap)
- JUnit 5
- Maven

## Estrutura do projeto
```
src
├── main
│ ├── java
│ │ └── com.Aula5.ProjetoZoo.ApiZoologico
│ │ ├── controllers
│ │ ├── models
│ │ ├── repositories
│ │ └── services
│ └── resources
│ └── application.properties
└── test
└── java
└── com.Aula5.ProjetoZoo.ApiZoologico
```

## Funcionalidades

- CRUD de **Animais**, **Cuidadores**, **Habitat**, etc.
- Envio de e-mail de atualização de cadastro de animais para cuidadores.
- Consultas com filtros (ex.: buscar animais por espécie ou habitat).
- Integração com banco **MySQL**.

---

## Configuração do projeto

### 1. Clone o repositório: 
- git clone https://github.com/seu-usuario/ApiZoologico.git

### 2. Configure o banco de dados MySQL em application.properties:
- spring.datasource.url=jdbc:mysql://localhost:3306/ApiZoologico?useSSL=false&serverTimezone=UTC
- spring.datasource.username=root
- spring.datasource.password=admin
- spring.jpa.hibernate.ddl-auto=update

### 3. Configure o Mailtrap:
- spring.mail.host=sandbox.smtp.mailtrap.io
- spring.mail.port=2525
- spring.mail.username=SEU_USERNAME_MAILTRAP
- spring.mail.password=SEU_PASSWORD_MAILTRAP
- spring.mail.properties.mail.smtp.auth=true
- spring.mail.properties.mail.smtp.starttls.enable=true

### 4. Rode o projeto:
- mvn spring-boot:run

### 5. Testando envio de e-mail
- Configure o e-mail do cuidador com o endereço do Mailtrap.
- Execute o teste EmailServiceTest para verificar o envio.

### 6. Endpoints principais
| Método  | Endpoint                         | Descrição                    |
|---------|----------------------------------|------------------------------|
| `GET`   | /animais                         | Retorna todos os animais     |
| `GET`   | /animais/{id}                    | Retorna um animal por ID     |
| `POST`  | /animais                         | Cria um novo animal          |
| `PUT`   | /animais/{id}                    | Atualiza um animal existente |
| `DELETE`| /animais/{id}                    | Remove um animal             |
| `GET`   | /animais/filtro?especie=Espécie  | Filtra animais por espécie   |

### 6.1. Documentação Swagger

Após rodar o projeto (`mvn spring-boot:run`), você pode acessar a documentação interativa da API via navegador no link:

[Swagger UI](http://localhost:8080/swagger-ui/index.html)

Nela, é possível:
- Visualizar todos os endpoints da API.
- Consultar parâmetros e respostas esperadas.

### 7. Testes
- Os testes estão na pasta src/test/java.
- Utilize JUnit 5.
- Mockito é usado para simular envio de e-mails.

### 8. Observações
- Para desenvolvimento, utilize o Mailtrap para evitar envio de e-mails reais.
- As credenciais do Mailtrap estão configuradas em application.properties e podem ser alteradas para uso em produção.

### 9. Licença
- Projeto open source. Sinta-se à vontade para contribuir. 💛
---
## Autores
- Pedro Henrique
- Brena Barradas
- Luiz Vinicius
- Kaua Reis
