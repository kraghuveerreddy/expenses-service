FROM openjdk:26-ea-21-jdk-slim-trixie

COPY target/expenses-service-0.0.1-SNAPSHOT.jar expenses-service-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java","-jar","expenses-service-0.0.1-SNAPSHOT.jar"]