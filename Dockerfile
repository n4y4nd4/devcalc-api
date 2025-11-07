FROM eclipse-temurin:17-jdk-focal
WORKDIR /app
COPY target/devcalc-api-1.0-SNAPSHOT-jar-with-dependencies.jar devcalc.jar
EXPOSE 7000
CMD ["java", "-jar", "devcalc.jar"]