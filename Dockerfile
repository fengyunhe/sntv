FROM --platform=linux/amd64 eclipse-temurin:11-jre

WORKDIR /app

COPY build/libs/sntv-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 7979

ENTRYPOINT ["java", "-jar", "app.jar"]
