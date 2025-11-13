# ============================
# Dockerfile (auth-service)
# ============================
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# 🔹 Chạy với profile "docker"
ENV SPRING_PROFILES_ACTIVE=docker

EXPOSE 8010
ENTRYPOINT ["java", "-jar", "app.jar"]
