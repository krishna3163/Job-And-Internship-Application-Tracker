# ====================================================================
# MULTI-STAGE DOCKERFILE FOR JOB & INTERNSHIP APPLICATION TRACKER
# ====================================================================

# --------------------------------------------------------------------
# Stage 1: Build Phase using JDK 17 & Maven
# --------------------------------------------------------------------
FROM eclipse-temurin:17-jdk-alpine AS builder

WORKDIR /app

# Install Maven package manager for reliable builds
RUN apk add --no-cache maven

# Copy pom.xml and source code
COPY pom.xml .
COPY src src
COPY .mvn .mvn
COPY mvnw* ./

# Grant executable permission to mvnw
RUN chmod +x ./mvnw || true

# Build executable JAR without running tests during Docker image creation
RUN mvn clean package -DskipTests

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
