# Etapa 1: Build
FROM maven:3.9.2-eclipse-temurin-17 AS build

ARG SERVICE_DIR


WORKDIR /app

# Copiamos solo el microservicio seleccionado
COPY ./${SERVICE_DIR} ./service

WORKDIR /app/service

RUN mvn clean package -DskipTests

# Etapa 2: Runtime
FROM eclipse-temurin:17-jre

ARG SERVICE_DIR

WORKDIR /app

# Copiamos el jar construido
COPY --from=build /app/service/target/*.jar app.jar
ENV SERVICE_PROFILE=develop
EXPOSE ${SERVICE_PORT}

ENTRYPOINT ["java","-jar","app.jar"]