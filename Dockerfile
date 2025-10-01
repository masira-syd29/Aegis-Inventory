FROM ubuntu:latest
LABEL authors="Madiha Sayed"

ENTRYPOINT ["top", "-b"]
# Stage 1: Build the application using Maven
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

# Copy the pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy the rest of the application source code
COPY src ./src

# Build the application JAR
RUN mvn clean package -DskipTests

# Stage 2: Create a lightweight final image
FROM openjdk:17-jdk-slim
WORKDIR /app

# Copy the executable JAR from the build stage
COPY --from=build /app/target/aegis-inventory-0.0.1-SNAPSHOT.jar ./app.jar

# Expose the port the application runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
