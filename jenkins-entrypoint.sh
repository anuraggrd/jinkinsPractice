#!/bin/bash
set -e

DOCKER_SOCKET="/var/run/docker.sock"

# Configure Docker socket access while running as root
if [ -S "$DOCKER_SOCKET" ]; then
    DOCKER_GID=$(stat -c '%g' "$DOCKER_SOCKET")

    if ! getent group "$DOCKER_GID" >/dev/null; then
        groupadd -g "$DOCKER_GID" docker-host
    fi

    DOCKER_GROUP=$(getent group "$DOCKER_GID" | cut -d: -f1)

    usermod -aG "$DOCKER_GROUP" jenkins
fi

# Start Jenkins using its original non-root user
exec su -s /bin/bash jenkins -c \
    "exec /usr/bin/tini -- /usr/local/bin/jenkins.sh"
