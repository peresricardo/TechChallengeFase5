FROM ubuntu:latest AS Build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y

COPY . .

RUN apt-get install maven -y
RUN mvn clean install

FROM amazoncorretto:21-alpine-jdk

WORKDIR /app

COPY ./target/srvConfigServer-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","app.jar"]
