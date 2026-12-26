#!/bin/bash
set -e

DOCKER_SOCKET="/var/run/docker.sock"

if [ -S "$DOCKER_SOCKET" ]; then
    DOCKER_GID=$(stat -c '%g' "$DOCKER_SOCKET")

    if ! getent group "$DOCKER_GID" >/dev/null; then
        groupadd -g "$DOCKER_GID" docker-host
    fi

    DOCKER_GROUP=$(getent group "$DOCKER_GID" | cut -d: -f1)

    usermod -aG "$DOCKER_GROUP" jenkins
fi

# Ensure Jenkins home belongs to Jenkins
chown -R jenkins:jenkins /var/jenkins_home

# Start Jenkins as the Jenkins user
exec su -s /bin/bash jenkins -c \
    "exec /usr/bin/tini -- /usr/local/bin/jenkins.sh"
