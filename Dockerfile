FROM eclipse-temurin:21-jre

RUN mkdir -p /opt/store-microservice-kotlin

WORKDIR /opt/store-microservice-kotlin

COPY build/libs/store-microservice-kotlin-0.0.1-SNAPSHOT.jar store-microservice-kotlin.jar

CMD ["java", "-jar", "store-microservice-kotlin.jar"]