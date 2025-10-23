# Build stage
FROM gradle:8.11.1-jdk21 AS build

WORKDIR /app

# Copy source code and build files
COPY . .

# Build the application using gradle directly
RUN gradle build -x test

# Runtime stage
# FROM openjdk:21-jdk  # 기존 이미지 (주석처리)
FROM openjdk:21-slim  
# Debian/Ubuntu 기반으로 변경

WORKDIR /app

# Install necessary packages
RUN apt-get update && apt-get install -y \
    curl \
    && rm -rf /var/lib/apt/lists/*

# Copy the built jar from build stage
COPY --from=build /app/build/libs/*.jar app.jar

# Create non-root user
RUN groupadd -r appuser && useradd -r -g appuser appuser
RUN chown -R appuser:appuser /app
USER appuser

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# Expose port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
