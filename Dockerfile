FROM eclipse-temurin:21-jdk-jammy

COPY target/rest-demo.jar app.jar

ENTRYPOINT ["java", "-jar", "/app.jar"]