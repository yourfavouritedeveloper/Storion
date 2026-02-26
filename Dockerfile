FROM eclipse-temurin:21-jdk AS build-registry
WORKDIR /app
COPY server-registry/ .
RUN chmod +x gradlew && ./gradlew build -x test

FROM eclipse-temurin:21-jdk AS build-apikey
WORKDIR /app
COPY api-key-service/ .
RUN chmod +x gradlew && ./gradlew build -x test

FROM eclipse-temurin:21-jdk AS build-file
WORKDIR /app
COPY file-service/ .
RUN chmod +x gradlew && ./gradlew build -x test

FROM eclipse-temurin:21-jdk AS build-gateway
WORKDIR /app
COPY api-gateway/ .
RUN chmod +x gradlew && ./gradlew build -x test

FROM eclipse-temurin:21-jre AS server-registry
WORKDIR /app
COPY --from=build-registry /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:21-jre AS api-key-service
WORKDIR /app
COPY --from=build-apikey /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:21-jre AS file-service
WORKDIR /app
COPY --from=build-file /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:21-jre AS api-gateway
WORKDIR /app
COPY --from=build-gateway /app/build/libs/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]