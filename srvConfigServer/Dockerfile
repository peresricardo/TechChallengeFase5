FROM amazoncorretto:21-alpine-jdk as builder

WORKDIR /app

COPY .mvn/ .mvn

COPY mvnw pom.xml ./

RUN ./mvnw dependency:go-offline

COPY ./src ./src

RUN ./mvnw clean install

FROM amazoncorretto:21-alpine-jdk

WORKDIR /app

COPY --from=builder /app/target/*.jar /opt/app/*.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","/app/app.jar"]

