# Student Group Matcher

A full-stack web application that facilitates the formation of study groups by matching students based on shared courses and compatible availability.

## Project Overview

The Student Group Matcher is a modern web application built with a **Spring Boot REST API backend** and a **React.js frontend**. It helps students find compatible study partners through an intelligent matching algorithm that considers both academic courses and schedule availability.

## Quick Start

This project is organized as a monorepo with two main directories:

- **`backend/`** - Spring Boot REST API (Java 17, Spring Boot 3.2.2, H2 Database)
- **`frontend/`** - React.js web application (React 18, Axios, CSS Grid/Flexbox)

### Prerequisites

- **Backend**: Java 17 JDK and Maven 3.8+
- **Frontend**: Node.js 16+ and npm 8+

### Starting Both Services

#### Terminal 1 - Start Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Backend runs on `http://localhost:8080/api`

#### Terminal 2 - Start Frontend
```bash
cd frontend
npm install
npm start
```
Frontend runs on `http://localhost:3000`

## Architecture Overview

### Backend Structure
```
backend/
├── pom.xml                                # Maven configuration
├── src/main/java/com/sgm/
│   ├── StudentGroupMatcherApplication.java    # Main entry point
│   ├── controller/                            # REST controllers
│   ├── service/                               # Business logic
│   ├── entity/                                # JPA entities
│   ├── repository/                            # Data access layer
│   └── dto/                                   # Data transfer objects
└── src/main/resources/
    └── application.properties                 # Spring configuration
```

### Frontend Structure
```
frontend/
├── package.json                          # npm configuration
├── public/
│   └── index.html                        # HTML entry point
├── src/
│   ├── components/
│   │   ├── common/                       # Reusable UI components
│   │   ├── forms/                        # Form components
│   │   └── dashboard/                    # Dashboard layouts
│   ├── context/                          # React Context
│   ├── hooks/                            # Custom hooks
│   ├── services/                         # API communication
│   ├── styles/                           # CSS files
│   ├── App.js                            # Main component
│   └── index.js                          # Entry point
└── .gitignore
```

## Key Features

### Core Functionality

- **Student Profiles**: Register with major, email, and contact information
- **Course Enrollment**: Associate students with their current courses
- **Availability Scheduling**: Set weekly study availability by hourly time slots
- **AI-Powered Matching**: Algorithm that scores compatibility based on:
  - Common enrolled courses
  - Overlapping study time slots
  - Overall compatibility ranking

### User Interface

- **Professional Minimalist Design**: Clean, high-contrast interface with Indigo accent color
- **Responsive Layout**: Mobile-friendly CSS Grid and Flexbox
- **Multi-Step Forms**: Intuitive profile and availability setup
- **Real-time Feedback**: Error and success messages

## Backend API Documentation

### Base URL
```
http://localhost:8080/api
```

### Student Endpoints
- `GET /students` - Get all students
- `GET /students/{id}` - Get student by ID
- `POST /students` - Create student
- `PUT /students/{id}` - Update student
- `DELETE /students/{id}` - Delete student
- `POST /students/{studentId}/courses/{courseId}` - Add course
- `DELETE /students/{studentId}/courses/{courseId}` - Remove course

### Course Endpoints
- `GET /courses` - Get all courses
- `GET /courses/{id}` - Get course by ID
- `POST /courses` - Create course
- `PUT /courses/{id}` - Update course
- `DELETE /courses/{id}` - Delete course

### Availability Endpoints
- `GET /availability` - Get all records
- `GET /availability/student/{studentId}` - Get by student
- `POST /availability` - Create record
- `PUT /availability/{id}` - Update record
- `DELETE /availability/{id}` - Delete record

### Matching Endpoint
- `GET /matches/student/{studentId}` - Find matches

## Database Schema

### students
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, Auto-increment |
| first_name | VARCHAR | NOT NULL |
| last_name | VARCHAR | NOT NULL |
| email | VARCHAR | NOT NULL, UNIQUE |
| major | VARCHAR | NOT NULL |
| phone_number | VARCHAR | |

### courses
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, Auto-increment |
| course_code | VARCHAR | NOT NULL, UNIQUE |
| course_name | VARCHAR | NOT NULL |
| description | TEXT | |

### availability
| Column | Type | Constraints |
|--------|------|-------------|
| id | BIGINT | PK, Auto-increment |
| student_id | BIGINT | FK, NOT NULL |
| day_of_week | VARCHAR | NOT NULL |
| time_slot | INT | NOT NULL (0-23) |
| is_available | BOOLEAN | NOT NULL |

### student_course (Junction Table)
| Column | Type | Constraints |
|--------|------|-------------|
| student_id | BIGINT | FK, NOT NULL |
| course_id | BIGINT | FK, NOT NULL |

## Matching Algorithm

The matching engine calculates compatibility through:

1. **Course Intersection** - Finds students in common courses
2. **Availability Overlap** - Counts matching hourly time slots
3. **Compatibility Score** - Weighted formula:
   - `score = (common_courses × 10) + overlapping_hours`
4. **Ranking** - Returns results sorted by highest score

## H2 Database Console

Access the embedded database at:
```
http://localhost:8080/api/h2-console
```

**Credentials:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Design System

### Colors
- **Primary**: Indigo (#4F46E5)
- **Backgrounds**: White (#FFFFFF), Light Gray (#F9F9F9)
- **Text**: Dark Gray (#1A1A1A), Medium Gray (#6B7280)
- **Accents**: Green (#10B981), Red (#EF4444)

### Typography
- **Font**: System sans-serif (Inter, Roboto, or system default)
- **Sizes**: 0.875rem (small) → 1.875rem (heading)
- **Weight**: 400 (normal), 500 (medium), 600 (semibold), 700 (bold)

### Spacing
- Base unit: 0.5rem (8px)
- Common: 1rem (16px), 1.5rem (24px), 2rem (32px)

## Example API Usage

### 1. Create a Student
```bash
POST http://localhost:8080/api/students
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@university.edu",
  "major": "Computer Science",
  "phoneNumber": "+1-555-0100"
}
```

### 2. Create a Course
```bash
POST http://localhost:8080/api/courses
Content-Type: application/json

{
  "courseCode": "CS101",
  "courseName": "Intro to Programming",
  "description": "Fundamentals of programming and algorithms"
}
```

### 3. Add Course to Student
```bash
POST http://localhost:8080/api/students/1/courses/1
```

### 4. Set Availability
```bash
POST http://localhost:8080/api/availability?studentId=1
Content-Type: application/json

{
  "dayOfWeek": "MONDAY",
  "timeSlot": 14,
  "isAvailable": true
}
```

### 5. Find Matches
```bash
GET http://localhost:8080/api/matches/student/1
```

## Development Notes

- The H2 database resets on each application restart (in-memory only)
- Frontend proxy configuration automatically routes API requests to backend
- CORS is enabled for cross-origin requests
- Both applications use UTF-8 encoding

## Deployment Considerations

For production:
- Replace H2 with PostgreSQL or MySQL
- Deploy backend as JAR on application server
- Build frontend for production: `npm run build`
- Configure environment variables for API endpoints
- Enable HTTPS and authentication
- Set up database backups and migrations

## Technology Stack

### Backend
- Java 17
- Spring Boot 3.2.2
- Spring Data JPA
- H2 Database
- Lombok
- Maven 3.8+

### Frontend
- React 18.2
- Axios 1.6
- CSS Grid & Flexbox
- React Hooks (useState, useContext, useCallback)
- npm/yarn

## Future Enhancements

- [ ] User authentication and authorization
- [ ] Messaging system between matched students
- [ ] File uploads for resume/portfolio
- [ ] Advanced search and filtering
- [ ] Real-time notifications
- [ ] Group chat functionality
- [ ] Rating and review system
- [ ] Database persistence and migrations
- [ ] Unit and integration tests
- [ ] Docker containerization

## Support & Documentation

- See `backend/README.md` for backend-specific documentation
- See `frontend/README.md` for frontend-specific documentation
- API documentation available at H2 console and endpoint references above

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

MIT License © 2026 Rafa
