# API Zoológico

API de gerenciamento de animais, habitats e cuidadores de um zoológico, construída em **Java** com **Spring Boot** e **JPA/Hibernate**.

## Funcionalidades

- Cadastro, atualização, consulta e remoção de **animais**.
- Cadastro, atualização, consulta e remoção de **cuidadores**.
- Cadastro, atualização, consulta e remoção de **habitats**.
- Registro de **alimentação** dos animais.
- Relacionamento entre animais, cuidadores e habitats.
- Validação de dados de entrada e tratamento de erros.

## Tecnologias

- Java 17  
- Spring Boot  
- Spring Data JPA  
- Hibernate  
- Banco de Dados MySQL  
- Lombok  
- Maven  


## Endpoints Principais

### Animais
- `POST /animal` – Criar um novo animal  
- `GET /animal` – Listar todos os animais  
- `GET /animal/{id}` – Buscar animal por ID  
- `PUT /animal/{id}` – Atualizar animal  
- `DELETE /animal/{id}` – Deletar animal  

### Cuidadores
- `POST /cuidador` – Criar cuidador  
- `GET /cuidador` – Listar cuidadores  
- `PUT /cuidador/{id}` – Atualizar cuidador  
- `DELETE /cuidador/{id}` – Deletar cuidador  

### Habitats
- `POST /habitat` – Criar habitat  
- `GET /habitat` – Listar habitats  
- `PUT /habitat/{id}` – Atualizar habitat  
- `DELETE /habitat/{id}` – Deletar habitat  

### Alimentação
- `POST /alimentacao` – Registrar alimentação do animal  
- `GET /alimentacao` – Listar alimentações  
- `PUT /alimentacao/{id}` – Atualizar alimentação  
- `DELETE /alimentacao/{id}` – Remover alimentação  

### Autores
- Pedro Henrique
- Brena Barradas
- Luiz Vinicius
- Kaua Reis
