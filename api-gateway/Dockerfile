FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /api-gateway-service
COPY --from=build /build/target/*.jar api-gateway-service.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "api-gateway-service.jar"]
