 FROM openjdk:17-slim
 ARG JAR_FILE=target/gimnasioprueba-0.0.1.jar
 COPY ${JAR_FILE} app_gimnasio.jar
 EXPOSE 8080
 ENTRYPOINT ["java", "-jar", "app_gimnasio.jar"]