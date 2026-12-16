FROM amazoncorretto:21-alpine-jdk
COPY target/*.jar weather-service.jar
ENTRYPOINT ["java", "-jar","/weather-service.jar"]