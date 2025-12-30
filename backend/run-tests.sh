#!/bin/bash

# DEMOPROJECT Backend Test Runner
# This script runs the Spring Boot application context tests with TestContainers

echo "🚀 Running DEMOPROJECT Backend Tests with TestContainers..."
echo "===================================================="

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed or not in PATH"
    echo "📥 Please install Java 17+ from:"
    echo "   - Oracle JDK: https://www.oracle.com/java/technologies/downloads/"
    echo "   - OpenJDK: https://adoptium.net/"
    echo "   - Or use Homebrew: brew install openjdk@17"
    exit 1
fi

# Check Java version
echo "☕ Java version:"
java -version

# Check colima is running
if ! colima status 2>&1 | grep "colima is running" &> /dev/null; then
    colima start --runtime docker --network-address
fi
if ! colima status 2>&1 | grep "colima is running" &> /dev/null; then
    echo "❌ Colima is not running"
    echo "🐳 Please start Colima:"
    echo "   - Colima: https://github.com/abiosoft/colima"
    exit 1
fi

# Check if Docker is running
if ! docker info &> /dev/null; then
    echo "❌ Docker is not running or not accessible"
    echo "🐳 Please start Docker Desktop or install Docker:"
    echo "   - Docker Desktop: https://www.docker.com/products/docker-desktop"
    echo "   - Or use Homebrew: brew install --cask docker"
    exit 1
fi

echo ""
echo "🐳 Docker status:"
docker --version

if ! docker ps | grep "demoproject-postgres-test" | grep "6432->5432" &> /dev/null; then
  echo "❌ PostgreSQL is not running or not accessible. Trying to start it..."
  docker-compose -f docker-compose-postgres-test.yml up -d
fi

if ! docker ps | grep "demoproject-postgres-test" | grep "6432->5432" &> /dev/null; then
  echo "❌ PostgreSQL is not accessible"
  exit 1
fi

echo ""
echo "🧪 Running tests with PostgreSQL TestContainers..."
echo "📋 This will:"
echo "   - Start a PostgreSQL container automatically"
echo "   - Run Liquibase migrations"
echo "   - Execute all integration tests"
echo "   - Clean up containers after tests"

# Run all tests
./gradlew clean test --info

echo ""
echo "✅ Test execution complete!"
echo "📊 Check build/reports/tests/test/index.html for detailed results"
