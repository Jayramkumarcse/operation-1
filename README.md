# LearningEra - Online Course Platform

A comprehensive full-stack e-learning platform built with Spring Boot and React, featuring modern UI/UX, responsive design, and robust functionality for online education.

## 🌟 Features

### Core Functionality
- **User Authentication & Authorization** - JWT-based security with role-based access control
- **Course Management** - Create, publish, and manage online courses
- **Student Enrollment** - Course discovery, enrollment, and progress tracking
- **Instructor Tools** - Course creation, student management, and analytics
- **Responsive Design** - Mobile-first design with Material-UI components

### Technical Features
- **Spring Boot Backend** - RESTful APIs with JPA/Hibernate
- **React Frontend** - Modern React with hooks and context API
- **Database Integration** - H2 (development) with MySQL support
- **Security** - JWT authentication with Spring Security
- **API Documentation** - Swagger/OpenAPI integration
- **Modern UI** - Material-UI with custom theming

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Node.js 16+ and npm
- Git

### Development Setup

1. **Clone the repository**
```bash
git clone <repository-url>
cd learning-era
```

2. **Start development environment**
```bash
chmod +x run-dev.sh
./run-dev.sh
```

This will start:
- Backend on http://localhost:8080
- Frontend on http://localhost:3000
- H2 Database Console: http://localhost:8080/api/h2-console
- API Documentation: http://localhost:8080/api/swagger-ui.html

### Production Build

```bash
chmod +x build.sh
./build.sh
```

Run the application:
```bash
java -jar target/learning-era-1.0.0.jar
```

## 📁 Project Structure

```
learning-era/
├── src/main/java/com/learningera/          # Spring Boot backend
│   ├── controller/                         # REST controllers
│   ├── entity/                            # JPA entities
│   ├── repository/                        # Data repositories
│   ├── service/                           # Business logic
│   ├── security/                          # Security configuration
│   ├── dto/                               # Data transfer objects
│   └── config/                            # Configuration classes
├── src/main/resources/                     # Backend resources
│   ├── application.yml                     # Application configuration
│   └── static/                            # Static web content
├── frontend/                              # React frontend
│   ├── src/
│   │   ├── components/                    # Reusable components
│   │   ├── pages/                         # Page components
│   │   ├── services/                      # API services
│   │   ├── contexts/                      # React contexts
│   │   └── App.js                         # Main app component
│   ├── public/                            # Public assets
│   └── package.json                       # NPM dependencies
├── pom.xml                                # Maven configuration
├── build.sh                               # Production build script
├── run-dev.sh                             # Development script
└── README.md                              # This file
```

## 🛠 Technology Stack

### Backend
- **Spring Boot 3.2.0** - Application framework
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Data persistence
- **JWT** - Token-based authentication
- **H2 Database** - Development database
- **MySQL** - Production database support
- **Swagger** - API documentation

### Frontend
- **React 18** - UI library
- **Material-UI 5** - Component library
- **React Router** - Client-side routing
- **React Query** - Data fetching & caching
- **React Hook Form** - Form management
- **Axios** - HTTP client

## 🔧 Configuration

### Backend Configuration
The application configuration is in `src/main/resources/application.yml`:

```yaml
# Database Configuration
spring:
  datasource:
    url: jdbc:h2:mem:learningera
    username: sa
    password: password

# JWT Configuration
app:
  jwt:
    secret: your-secret-key
    expiration: 86400000
```

### Frontend Configuration
The frontend proxies API requests to the backend via the `proxy` setting in `package.json`.

## 📊 Database Schema

### Core Entities
- **User** - Students, instructors, and administrators
- **Course** - Course information and metadata
- **Lesson** - Individual course lessons/modules
- **Enrollment** - Student-course relationships

### Key Relationships
- Users can have multiple roles (Student, Instructor, Admin)
- Instructors can create multiple courses
- Students can enroll in multiple courses
- Courses contain multiple lessons

## 🔐 API Endpoints

### Authentication
- `POST /api/auth/signin` - User login
- `POST /api/auth/signup` - User registration
- `POST /api/auth/check-email` - Email availability

### Courses (Public)
- `GET /api/courses/public` - List published courses
- `GET /api/courses/public/search` - Search courses
- `GET /api/courses/public/categories` - Get categories
- `GET /api/courses/public/{id}` - Get course details

### Courses (Authenticated)
- `POST /api/courses` - Create course (Instructor)
- `PUT /api/courses/{id}` - Update course (Instructor)
- `DELETE /api/courses/{id}` - Delete course (Instructor)
- `GET /api/courses/my-courses` - Get instructor courses

## 🎨 UI/UX Features

### Design System
- **Modern Material Design** - Clean, professional interface
- **Responsive Layout** - Mobile-first responsive design
- **Dark/Light Theme** - Consistent theming throughout
- **Accessibility** - WCAG compliant components

### User Experience
- **Intuitive Navigation** - Clear navigation with breadcrumbs
- **Loading States** - Skeleton loaders and progress indicators
- **Error Handling** - User-friendly error messages
- **Form Validation** - Real-time validation with helpful messages

## 🚀 Deployment

### Local Development
```bash
./run-dev.sh
```

### Production Build
```bash
./build.sh
java -jar target/learning-era-1.0.0.jar
```

### Docker Deployment
```dockerfile
FROM openjdk:17-jre-slim
COPY target/learning-era-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### Environment Variables
```bash
# Database
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/learningera
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password

# JWT
JWT_SECRET=your-secret-key

# Email (optional)
EMAIL_USERNAME=your-email@gmail.com
EMAIL_PASSWORD=your-app-password
```

## 📈 Future Enhancements

### Planned Features
- [ ] Video streaming integration
- [ ] Payment processing
- [ ] Course reviews and ratings
- [ ] Certificates and badges
- [ ] Advanced analytics
- [ ] Mobile applications
- [ ] Discussion forums
- [ ] Live streaming classes

### Technical Improvements
- [ ] Microservices architecture
- [ ] Redis caching
- [ ] Elasticsearch integration
- [ ] File upload system
- [ ] Advanced security features
- [ ] Performance optimization

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🆘 Support

### Database Access
- **H2 Console**: http://localhost:8080/api/h2-console
  - JDBC URL: `jdbc:h2:mem:learningera`
  - Username: `sa`
  - Password: `password`

### API Documentation
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html

### Default Users
The application creates default users on startup:
- **Admin**: admin@learningera.com / password
- **Instructor**: instructor@learningera.com / password
- **Student**: student@learningera.com / password

### Common Issues
1. **Port conflicts**: Make sure ports 3000 and 8080 are available
2. **Java version**: Ensure Java 17+ is installed and JAVA_HOME is set
3. **Node.js issues**: Clear npm cache with `npm cache clean --force`
4. **Build failures**: Run `mvn clean install` to refresh dependencies

---

**Built with ❤️ by the LearningEra Team**

*Transform your future with LearningEra - Your Gateway to Online Learning Excellence*
