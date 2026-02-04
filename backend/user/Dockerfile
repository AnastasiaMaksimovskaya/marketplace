FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY target/user-0.0.1-SNAPSHOT.jar app.jar

# 4. Указываем команду запуска
ENTRYPOINT ["java","-jar","/app/app.jar"]
