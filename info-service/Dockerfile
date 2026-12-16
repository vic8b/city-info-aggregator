FROM amazoncorretto:21-alpine-jdk
COPY target/*.jar info-service.jar
ENTRYPOINT ["java", "-jar","/info-service.jar"]