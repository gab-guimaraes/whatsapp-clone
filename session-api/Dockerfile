FROM maven:3.9.9-eclipse-temurin-22 AS build
WORKDIR /workspace

COPY pom.xml .
COPY session-api/pom.xml session-api/pom.xml
COPY session-api/src session-api/src

RUN mvn -f session-api/pom.xml package -DskipTests

FROM eclipse-temurin:22-jre
WORKDIR /app
COPY --from=build /workspace/session-api/target/session-api-1.0-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
