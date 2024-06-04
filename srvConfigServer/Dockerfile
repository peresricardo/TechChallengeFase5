FROM amazoncorretto:21-alpine-jdk as builder
WORKDIR application
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} application.jar

FROM amazoncorretto:21-alpine-jdk

WORKDIR application

COPY --from=builder application/*.jar application.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","application.jar"]

