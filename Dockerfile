FROM openjdk:17-jdk-slim

COPY target/payment-management-service-*.jar payment-management-service.jar

ENTRYPOINT ["java", "-jar", "payment-management-service.jar"]
