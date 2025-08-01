#!/bin/bash

echo "🚀 Starting LearningEra Development Environment"
echo "=============================================="

# Function to cleanup background processes
cleanup() {
    echo ""
    echo "🛑 Stopping development servers..."
    kill $BACKEND_PID $FRONTEND_PID 2>/dev/null
    wait $BACKEND_PID $FRONTEND_PID 2>/dev/null
    echo "✅ Development servers stopped"
    exit 0
}

# Set trap to cleanup on script exit
trap cleanup SIGINT SIGTERM

# Check prerequisites
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed. Please install Java 17 or higher."
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed. Please install Maven."
    exit 1
fi

if ! command -v node &> /dev/null; then
    echo "❌ Node.js is not installed. Please install Node.js."
    exit 1
fi

echo "✅ Prerequisites check passed"
echo ""

# Start Backend
echo "🔨 Starting Spring Boot Backend..."
mvn spring-boot:run &
BACKEND_PID=$!
echo "✅ Backend started on http://localhost:8080 (PID: $BACKEND_PID)"

# Wait a moment for backend to start
sleep 5

# Start Frontend
echo "🔨 Starting React Frontend..."
cd frontend
npm install > /dev/null 2>&1
npm start &
FRONTEND_PID=$!
cd ..
echo "✅ Frontend starting on http://localhost:3000 (PID: $FRONTEND_PID)"

echo ""
echo "🎉 Development environment is starting up!"
echo "📱 Frontend: http://localhost:3000"
echo "🔧 Backend: http://localhost:8080"
echo "📊 H2 Database Console: http://localhost:8080/api/h2-console"
echo "📚 API Documentation: http://localhost:8080/api/swagger-ui.html"
echo ""
echo "Press Ctrl+C to stop all servers"

# Wait for background processes
wait $BACKEND_PID $FRONTEND_PID