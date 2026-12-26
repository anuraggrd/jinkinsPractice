
FROM jenkins-custom:lts-jdk21

USER root

# Install Docker Compose CLI plugin
RUN mkdir -p /usr/local/lib/docker/cli-plugins \
    && curl -fSL https://github.com/docker/compose/releases/download/v5.8.1/docker-compose-linux-x86_64 \
       -o /usr/local/lib/docker/cli-plugins/docker-compose \
    && chmod +x /usr/local/lib/docker/cli-plugins/docker-compose

# Add the startup script
COPY jenkins-entrypoint.sh /usr/local/bin/jenkins-entrypoint.sh

RUN chmod +x /usr/local/bin/jenkins-entrypoint.sh

# Start Jenkins through our custom entrypoint
ENTRYPOINT ["/usr/local/bin/jenkins-entrypoint.sh"]
