# MS-Reserva-Sala

Microsserviço para gerenciamento de reserva de salas de reunião.

## Funcionalidades

- Criar reserva de sala
- Verificar disponibilidade de horário
- Listar reservas por sala
- Buscar reserva por ID
- Cancelar reserva
- Validação de regras de negócio:
    - Data de início deve ser no futuro
    - Data de fim deve ser posterior ao início
    - Não pode haver conflito de horários na mesma sala

## Tecnologias Utilizadas

- Java 21
- Spring Boot 3.2.2
- Spring Data JPA
- Spring Validation
- H2 Database (em memória)
- ModelMapper
- Maven

## Pré-requisitos

Para executar o projeto, você precisará das seguintes ferramentas:

- OpenJDK 21 ou superior
- Apache Maven 3.9.x ou superior
- (Opcional) Docker e Docker Compose

## Executando o Projeto

### Via Maven (recomendado para desenvolvimento)

```bash
# Compilar o projeto
mvn clean compile

# Executar os testes
mvn test

# Rodar a aplicação
mvn spring-boot:run