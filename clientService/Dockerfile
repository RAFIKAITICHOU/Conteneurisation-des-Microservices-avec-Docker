FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY ./pom.xml .
COPY ./src ./src
RUN mvn clean package

FROM eclipse-temurin:17-jdk-alpine
VOLUME /tmp
ARG JAR_FILE=/app/target/*.jar
COPY --from=builder ${JAR_FILE} client-service.jar
ENTRYPOINT ["java","-jar","/client-service.jar"]
