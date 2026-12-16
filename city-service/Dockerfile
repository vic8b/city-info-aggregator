FROM amazoncorretto:21-alpine-jdk
COPY target/*.jar city-service.jar
ENTRYPOINT ["java", "-jar","/city-service.jar"]