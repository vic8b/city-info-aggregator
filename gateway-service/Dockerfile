FROM amazoncorretto:21-alpine-jdk
COPY target/*.jar gateway-service.jar
ENTRYPOINT ["java", "-jar","/gateway-service.jar"]