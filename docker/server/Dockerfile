FROM maven:3.9.16-eclipse-temurin-17 AS build
WORKDIR /workspace

COPY serverES/pom.xml serverES/pom.xml
COPY serverES/src serverES/src

WORKDIR /workspace/serverES
RUN mvn -q -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

COPY --from=build /workspace/serverES/target/server-emotionalsongs-2.0-jar-with-dependencies.jar /app/server.jar

EXPOSE 1099 1100 1101 1102 1103

CMD ["sh", "-c", "java -Djava.rmi.server.hostname=${RMI_HOSTNAME:-localhost} -jar /app/server.jar"]