# ====================================================================
# MULTI-STAGE DOCKERFILE FOR JOB & INTERNSHIP APPLICATION TRACKER
# ====================================================================

# --------------------------------------------------------------------
# Stage 1: Build Phase using JDK 17
# --------------------------------------------------------------------
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app

# Maven dependencies cache layer
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .
COPY mvnw.cmd .

# Source code copy
COPY src src

# Build executable JAR without running tests during Docker build
RUN ./mvnw clean package -DskipTests || mvn clean package -DskipTests

# --------------------------------------------------------------------
# Stage 2: Lightweight Runtime Phase
# --------------------------------------------------------------------
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Create upload directory for resumes
RUN mkdir -p /app/uploads/resumes

# Copy compiled JAR artifact from Stage 1
COPY --from=builder /app/target/*.jar app.jar

# Expose HTTP Server Port
EXPOSE 8080

# Run Spring Boot Application
ENTRYPOINT ["java", "-jar", "app.jar"]
