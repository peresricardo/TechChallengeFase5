FROM ubuntu:latest AS Build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y

COPY . .

RUN apt-get install maven -y

RUN mvn clean install -DskipTests

FROM amazoncorretto:21-alpine-jdk

WORKDIR /app

COPY --from=builder /app/target/*.jar /opt/app/*.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","/app/app.jar"]

