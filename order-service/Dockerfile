FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /order-service
COPY --from=build /build/target/*.jar order-service.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "order-service.jar"]
