FROM debian:bookworm-slim
LABEL org.opencontainers.image.licenses="AGPL-3.0-only"

RUN apt update -y \
    && apt upgrade -y \
    && apt install -y  \
      openjdk-17-jre-headless

WORKDIR /app
COPY build/libs/nct-ptz-control-0.0.1-SNAPSHOT.jar /app
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/nct-ptz-control-0.0.1-SNAPSHOT.jar"]