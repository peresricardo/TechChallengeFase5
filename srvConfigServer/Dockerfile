FROM ubuntu:latest AS Build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y
RUN apt-get update && apt-get install -y adduser

WORKDIR /app

COPY . .

RUN apt-get install maven -y

RUN mvn clean install

FROM amazoncorretto:21-alpine-jdk

RUN apt-get update && apt-get install -y adduser
RUN addgroup -S spring && adduser -S spring -G spring

USER spring:spring

WORKDIR /app

ARG JAR_FILE=target/*.jar

COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java","-jar","/app.jar"]