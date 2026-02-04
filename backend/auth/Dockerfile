FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/auth-0.0.1-SNAPSHOT.jar app.jar

ENV SPRING_REDIS_HOST=redis
ENV SPRING_REDIS_PORT=6379
# ENV SPRING_REDIS_PASSWORD=yourRedisPassword

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]
