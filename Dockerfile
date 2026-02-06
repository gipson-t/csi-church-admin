# Multi-stage Dockerfile for CSI Church Administration System
# Stage 1: Build the application using Maven
FROM maven:3.9.6-eclipse-temurin-17-alpine AS build
WORKDIR /app

# Copy the project files
COPY pom.xml .
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests

# Stage 2: Create the production image
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy only the built jar from the build stage
COPY --from=build /app/target/church-admin-1.0.0.jar app.jar

# Expose port 8080
EXPOSE 8080

# Environment variables with default values
ENV SERVER_PORT=8080

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
