# ---- build ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

# copia só os pom.xml primeiro pra cachear as dependências entre builds
COPY pom.xml .
COPY commons/pom.xml commons/pom.xml
COPY persistence/pom.xml persistence/pom.xml
COPY api/pom.xml api/pom.xml
RUN mvn -q -B dependency:go-offline -pl api -am

COPY commons commons
COPY persistence persistence
COPY api api
RUN mvn -q -B clean package -pl api -am -DskipTests

# ---- runtime ----
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
COPY --from=build /build/api/target/saferoute-api.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
