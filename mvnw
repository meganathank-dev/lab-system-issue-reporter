#!/bin/sh
set -e
MAVEN_VERSION=3.9.11
BASE_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
MAVEN_DIR="$BASE_DIR/.mvn/apache-maven-$MAVEN_VERSION"
MAVEN_ARCHIVE="$BASE_DIR/.mvn/apache-maven-$MAVEN_VERSION-bin.tar.gz"
if [ ! -x "$MAVEN_DIR/bin/mvn" ]; then
  echo "Maven is being downloaded into this project on first use..."
  mkdir -p "$BASE_DIR/.mvn"
  URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/$MAVEN_VERSION/apache-maven-$MAVEN_VERSION-bin.tar.gz"
  if command -v curl >/dev/null 2>&1; then curl -fsSL "$URL" -o "$MAVEN_ARCHIVE"; else wget -q "$URL" -O "$MAVEN_ARCHIVE"; fi
  tar -xzf "$MAVEN_ARCHIVE" -C "$BASE_DIR/.mvn"
  rm -f "$MAVEN_ARCHIVE"
fi
exec "$MAVEN_DIR/bin/mvn" "$@"
