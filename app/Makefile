.DEFAULT_GOAL := build-run

setup:
	./gradlew --no-daemon clean build bootJar

clean:
	./gradlew clean

build:
	./gradlew clean build

test:
	./gradlew test

report:
	./gradlew jacocoTestReport

lint:
	./gradlew checkstyleMain checkstyleTest spotlessCheck

lint-fix:
	./gradlew spotlessApply

build-run: build

.PHONY: setup build
