#!/bin/bash

echo "🚀 Building LearningEra - Full Stack Application"
echo "================================================"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven."
    exit 1
fi

# Check if Node.js is installed
if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js."
    exit 1
fi

echo "✅ Prerequisites check passed"
echo ""

# Build Backend
echo "🔨 Building Spring Boot Backend..."
mvn clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "❌ Backend build failed"
    exit 1
fi
echo "✅ Backend build completed"
echo ""

# Build Frontend
echo "🔨 Building React Frontend..."
cd frontend
npm install
if [ $? -ne 0 ]; then
    echo "❌ Frontend dependency installation failed"
    exit 1
fi

npm run build
if [ $? -ne 0 ]; then
    echo "❌ Frontend build failed"
    exit 1
fi
echo "✅ Frontend build completed"
cd ..

# Copy frontend build to Spring Boot static resources
echo "📦 Copying frontend build to backend..."
rm -rf src/main/resources/static/*
cp -r frontend/build/* src/main/resources/static/
echo "✅ Frontend integrated with backend"

# Final build with integrated frontend
echo "🔨 Final backend build with integrated frontend..."
mvn clean package -DskipTests
if [ $? -ne 0 ]; then
    echo "❌ Final build failed"
    exit 1
fi

echo ""
echo "🎉 Build completed successfully!"
echo "📦 JAR file: target/learning-era-1.0.0.jar"
echo "🚀 Run with: java -jar target/learning-era-1.0.0.jar"
echo ""