FROM ubuntu:latest AS Build

RUN apt-get update
RUN apt-get install openjdk-21-jdk -y

ENV PROJECT_HOME /usr/src/configserverapp
ENV JAR_NAME configserverapp.jar

RUN mkdir -p $PROJECT_HOME

WORKDIR $PROJECT_HOME

COPY . .

RUN apt-get install maven -y
RUN mvn clean install -DskipTests

RUN mv $PROJECT_HOME/target/$JAR_NAME $PROJECT_HOME/

FROM amazoncorretto:21-alpine-jdk

EXPOSE 8888

# COPY --from=build /target/srvConfigServer-0.0.1-SNAPSHOT.jar app.jar

ENTRYPOINT ["java","-jar","configserverapp.jar"]
