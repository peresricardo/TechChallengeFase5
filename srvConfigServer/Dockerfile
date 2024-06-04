FROM amazoncorretto:21-alpine-jdk as builder
WORKDIR application
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} application.jar
RUN java -jar application.jar extract

FROM amazoncorretto:21-alpine-jdk

WORKDIR application

COPY --from=builder application/application/ ./

EXPOSE 8888

ENTRYPOINT ["java","-jar","app.jar"]

