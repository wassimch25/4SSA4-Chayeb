FROM eclipse-temurin:17-jre
WORKDIR /app
COPY tpDependencyInjection/target/tpDependencyInjection-1.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
