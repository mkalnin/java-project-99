FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY app/ ./

RUN ls -la && chmod +x ./gradlew && sh ./gradlew --no-daemon dependencies

RUN make setup

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/app-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 10000

ENTRYPOINT ["java", "-jar", "app.jar"]
