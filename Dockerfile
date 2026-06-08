FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
# Copiar los archivos de la aplicación
COPY . .

RUN chmod +x ./gradlew

RUN apt-get update && \
    apt-get install -y \
    iputils-ping \
    dnsutils \
    curl

# Compilar la aplicación
RUN ./gradlew clean build

ENTRYPOINT ["java", "-jar", "build/libs/app.jar"]