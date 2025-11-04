FROM openjdk:8-jdk-alpine
LABEL authors="Anna"

EXPOSE 8080

COPY target/bootauthorization-0.0.1-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]


