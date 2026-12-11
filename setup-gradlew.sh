#!/bin/bash
# Gradle wrapper bootstrap script

GRADLE_VERSION=8.5

echo "Setting up Gradle wrapper..."

if ! command -v gradle &> /dev/null; then
    echo "Error: Gradle is not installed. Please install Gradle first."
    exit 1
fi

gradle wrapper --gradle-version=$GRADLE_VERSION --distribution-type=bin

echo "Gradle wrapper created successfully!"
echo "You can now use ./gradlew instead of gradle"
