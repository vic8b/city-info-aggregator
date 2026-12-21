FROM maven:3.9-eclipse-temurin-21 AS build
ARG MODULE
WORKDIR /app
COPY . .
RUN --mount=type=cache,target=/root/.m2,sharing=locked \
    mvn -pl ${MODULE} -am clean package -DskipTests

FROM amazoncorretto:21-alpine-jdk
ARG MODULE
WORKDIR /app
COPY --from=build /app/${MODULE}/target/*.jar city-info-aggregator.jar
ENTRYPOINT ["java", "-jar","city-info-aggregator.jar"]