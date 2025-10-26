# Base image with Java
FROM eclipse-temurin:21-jdk-alpine

# Set working directory inside container
WORKDIR /app

# Copy the built JAR
COPY target/employeeapp-0.0.1-SNAPSHOT.jar employeeapp.jar

# Expose port your app uses
EXPOSE 8080

# Run the JAR
ENTRYPOINT ["java","-jar","employeeapp.jar"]