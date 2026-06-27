FROM mcr.microsoft.com/devcontainers/java:1-17-bookworm

ARG GRADLE_VERSION=8.10.2

RUN rm -f /etc/apt/sources.list.d/yarn.list /etc/apt/sources.list.d/yarn.sources \
    && apt-get update \
    && apt-get install -y --no-install-recommends \
        build-essential \
        ca-certificates \
        curl \
        unzip \
    && rm -rf /var/lib/apt/lists/*

RUN curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o /tmp/gradle.zip \
    && unzip -q /tmp/gradle.zip -d /opt \
    && ln -s "/opt/gradle-${GRADLE_VERSION}/bin/gradle" /usr/local/bin/gradle \
    && rm /tmp/gradle.zip

ENV GRADLE_USER_HOME=/home/vscode/.gradle

RUN mkdir -p /home/vscode/.gradle \
    && chown -R vscode:vscode /home/vscode/.gradle
