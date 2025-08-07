# Etapa de compilación
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Etapa de ejecución
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Puerto expuesto por tu API
EXPOSE 8080

# Comando para iniciar la API
ENTRYPOINT ["java", "-jar", "app.jar"]