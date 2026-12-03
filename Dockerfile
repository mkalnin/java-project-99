FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY app/ ./

RUN chmod +x ./gradlew && ./gradlew --no-daemon clean build bootJar

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/app-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 10000

ENV SPRING_PROFILES_ACTIVE=prod

ENTRYPOINT ["java", "-jar", "app.jar"]
