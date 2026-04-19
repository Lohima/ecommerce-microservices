FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /product-service
COPY --from=build /build/target/*.jar product-service.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "product-service.jar"]
