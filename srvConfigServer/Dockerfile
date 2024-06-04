FROM ubuntu:latest AS Build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y

COPY . .

RUN apt-get install maven -y

RUN mvn clean install -DskipTests

FROM amazoncorretto:21-alpine-jdk

COPY target/*.jar app.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","app.jar"]

