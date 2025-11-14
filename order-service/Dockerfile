# Use the official Eclipse Temurin JDK image
FROM eclipse-temurin:17-jdk-jammy

# Set workdir inside container
WORKDIR /app

# Copy built jar from Maven target folder
COPY target/*-1.0.0.jar app.jar

# Run the jar
ENTRYPOINT ["java", "-jar", "app.jar"]
