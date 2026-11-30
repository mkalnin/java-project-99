FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY app/gradle app/gradle
COPY app/gradlew app/gradlew
COPY app/gradlew.bat app/gradlew.bat
COPY app/settings.gradle.kts app/build.gradle.kts ./
RUN chmod +x gradlew && ./gradlew --no-daemon dependencies

COPY app/src app/src
COPY app/config app/config
COPY app/Makefile ./
RUN make setup

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/app-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 10000

ENTRYPOINT ["java", "-jar", "app.jar"]
