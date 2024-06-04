FROM amazoncorretto:21-alpine-jdk

WORKDIR /app

COPY --from=build /app/target/srvConfigServer-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 8888

ENTRYPOINT ["java","-jar","app.jar"]
