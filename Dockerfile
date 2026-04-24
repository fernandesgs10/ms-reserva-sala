# Build stage
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build

# Copia o código fonte
COPY . /home/reserva-sala/ms-reserva-sala
WORKDIR /home/reserva-sala/ms-reserva-sala

# Verifica o diretório atual e lista o conteúdo para debug
RUN pwd && ls -la

# Compila o projeto, ignorando os testes para ser mais rápido
RUN mvn clean install -DskipTests -U

# Package stage
FROM bellsoft/liberica-openjdk-alpine:21

# Criar usuário e grupo
RUN addgroup -S reservagroup && adduser -S reservauser -G reservagroup

# Mudar para o usuário não-root
USER reservauser

# Expõe a porta 8080
EXPOSE 8080

# Copia o JAR gerado
ARG JAR_FILE=/home/reserva-sala/ms-reserva-sala/target/*.jar
COPY --from=build ${JAR_FILE} /ms-reserva-sala.jar

# Comando de inicialização da aplicação
ENTRYPOINT ["java", "-jar", "/ms-reserva-sala.jar"]