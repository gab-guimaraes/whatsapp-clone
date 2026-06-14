FROM maven:3.9.9-eclipse-temurin-22 AS build
WORKDIR /workspace

COPY pom.xml .
COPY websocket-server-api/pom.xml websocket-server-api/pom.xml
COPY websocket-server-api/src websocket-server-api/src

RUN mvn -f websocket-server-api/pom.xml package -DskipTests

FROM eclipse-temurin:22-jre
WORKDIR /app
COPY --from=build /workspace/websocket-server-api/target/websocket-server-api-1.0-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
