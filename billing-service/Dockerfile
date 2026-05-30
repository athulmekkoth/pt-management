FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

# Copy pom first for layer caching
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build
COPY src ./src
RUN mvn clean package -DskipTests


# Runtime image
FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

# Copy built jar from builder stage
COPY --from=builder /app/target/billing-service-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 4000
EXPOSE 9001

ENTRYPOINT ["java", "-jar", "app.jar"]