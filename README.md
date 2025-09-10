# Program Chair Management System

A comprehensive full-stack application for managing program chairs, conferences, committees, and academic relationships. Built with **Spring Boot** backend and **Angular** frontend, featuring all major JPA inheritance patterns and relationship types.

## 🚀 Quick Start

### Prerequisites

- **Java 17+** (for backend)
- **Maven 3.6+** (for backend)
- **Node.js 18+** (for frontend)
- **npm 9+** (for frontend)

### Option 1: Using Startup Scripts (Recommended)

#### Windows Users

```bash
# Terminal 1 - Start Backend
start-backend.bat

# Terminal 2 - Start Frontend
start-frontend.bat
```

#### Linux/Mac Users

```bash
# Terminal 1 - Start Backend
./start-backend.sh

# Terminal 2 - Start Frontend
./start-frontend.sh
```

### Option 2: Manual Setup

#### Backend

```bash
cd program-chair-backend
mvn clean install
mvn spring-boot:run
```

#### Frontend

```bash
cd program-chair-frontend
npm install
npm start
```

### Access the Application

- **Frontend**: http://localhost:4200
- **Backend API**: http://localhost:8080/api
- **H2 Database Console**: http://localhost:8080/h2-console

## 📋 Features Overview

### ✅ All Required Patterns Implemented

#### 🔗 Relationship Types

- **One-to-One**: ProgramChair ↔ ChairProfile
- **One-to-Many**: ProgramChair → Conference
- **Many-to-One**: ProgramChair → Institution
- **Many-to-Many**: ProgramChair ↔ ResearchArea, ProgramChair ↔ Committee

#### 🏗️ Inheritance Patterns

- **Single Table Inheritance**: Person → Author, ChairPerson, Reviewer
- **Table Per Subclass (Joined)**: Academic → Professor, Researcher
- **Table Per Concrete Class**: Contact → EmailContact, PhoneContact, AddressContact

### 🎯 Core Functionality

- **CRUD Operations**: Complete Create, Read, Update, Delete for all entities
- **Auto-generated IDs**: Automatic chairId generation (format: PC12345678)
- **Data Validation**: Comprehensive validation on both frontend and backend
- **Responsive UI**: Modern, mobile-friendly interface
- **Error Handling**: User-friendly error messages and validation
- **Local Storage**: H2 in-memory database (no external DB setup required)

## 📊 System Architecture

```
┌─────────────────┐     HTTP/REST     ┌─────────────────┐
│   Angular       │ ←────────────────→ │   Spring Boot   │
│   Frontend      │    Port 4200     │   Backend       │
│                 │                   │                 │
│ ┌─────────────┐ │                   │ ┌─────────────┐ │
│ │ Components  │ │                   │ │ Controllers │ │
│ │ Services    │ │                   │ │ Services    │ │
│ │ Models      │ │                   │ │ Entities    │ │
│ └─────────────┘ │                   │ │ Repositories│ │
└─────────────────┘                   │ └─────────────┘ │
                                      │        │        │
                                      │ ┌─────────────┐ │
                                      │ │ H2 Database │ │
                                      │ │ (In-Memory) │ │
                                      │ └─────────────┘ │
                                      └─────────────────┘
                                        Port 8080
```

## 🗃️ Database Schema

### Core Tables

- `program_chairs` - Main entity with basic information
- `chair_profiles` - One-to-one relationship with additional details
- `conferences` - One-to-many relationship
- `institutions` - Many-to-one relationship
- `research_areas` - Many-to-many relationship
- `committees` - Many-to-many relationship

### Inheritance Tables

- **Single Table**: `persons` (with discriminator column)
- **Joined**: `academics`, `professors`, `researchers`
- **Table Per Class**: `email_contacts`, `phone_contacts`, `address_contacts`

## 🛠️ Development Guide

### Project Structure

```
Program-Chair-Management-System/
├── program-chair-backend/          # Spring Boot backend
│   ├── src/main/java/com/programchair/
│   │   ├── entity/                 # JPA entities
│   │   │   ├── inheritance/        # All inheritance patterns
│   │   │   └── relationships/      # Relationship entities
│   │   ├── repository/             # Data access layer
│   │   ├── service/                # Business logic
│   │   └── controller/             # REST endpoints
│   └── README.md                   # Backend documentation
├── program-chair-frontend/         # Angular frontend
│   ├── src/app/
│   │   ├── components/             # UI components
│   │   ├── services/               # HTTP services
│   │   └── models/                 # TypeScript interfaces
│   └── README.md                   # Frontend documentation
├── start-backend.bat/.sh           # Backend startup scripts
├── start-frontend.bat/.sh          # Frontend startup scripts
└── README.md                       # This file
```

### API Endpoints

#### Program Chairs

- `GET /api/program-chairs` - List all
- `POST /api/program-chairs` - Create new
- `PUT /api/program-chairs/{id}` - Update existing
- `DELETE /api/program-chairs/{id}` - Delete

#### Relationship Management

- `PUT /api/program-chairs/{chairId}/institution/{institutionId}` - Assign institution
- `POST /api/program-chairs/{chairId}/research-areas/{areaId}` - Add research area
- `POST /api/program-chairs/{chairId}/committees/{committeeId}` - Add to committee

#### Inheritance Examples

- `GET /api/inheritance/single-table/authors` - Single table inheritance
- `GET /api/inheritance/joined/professors` - Joined inheritance
- `GET /api/inheritance/table-per-class/email-contacts` - Table per class

## 📝 Sample Data

The application includes sample data that's automatically created on startup:

### Program Chairs

- Dr. John Smith (Machine Learning specialist)
- Dr. Sarah Johnson (Database Systems expert)
- Prof. Michael Brown (Software Engineering)

### Institutions

- MIT, Stanford, Harvard, UC Berkeley

### Research Areas

- Artificial Intelligence, Database Systems, Software Engineering, Computer Networks

## 🧪 Testing the Application

### 1. Create a New Program Chair

1. Go to http://localhost:4200
2. Click "Add Program Chair"
3. Fill in the required fields:
   - Email (must be valid format)
   - Name (2-100 characters)
   - Phone (minimum 10 digits)
   - Affiliation (required)
4. Optional: Add years of experience, specialization, bio
5. Select an institution from dropdown
6. Choose research areas (multi-select)
7. Click "Create"

### 2. Test Relationships

- **One-to-One**: Each chair automatically gets a profile
- **One-to-Many**: Add conferences to chairs
- **Many-to-One**: Assign chairs to institutions
- **Many-to-Many**: Associate chairs with research areas and committees

### 3. Test Inheritance Patterns

- Access inheritance endpoints via API or H2 console
- Create different types of persons, academics, and contacts
- Verify table structures in H2 console

## 🔍 Troubleshooting

### Common Issues

1. **Backend won't start**

   - Check Java 17+ is installed: `java -version`
   - Check Maven is installed: `mvn -version`
   - Verify port 8080 is not in use

2. **Frontend won't start**

   - Check Node.js 18+ is installed: `node --version`
   - Check npm is installed: `npm --version`
   - Verify port 4200 is not in use
   - Try deleting `node_modules` and running `npm install`

3. **CORS errors**

   - Ensure backend is running on port 8080
   - Check CORS configuration in backend allows localhost:4200

4. **Database issues**
   - Access H2 console: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:testdb`
   - Username: `sa`, Password: (empty)

### Development Tips

- Use browser developer tools to inspect network requests
- Check backend logs for detailed error messages
- Use H2 console to inspect database state
- Verify API responses using tools like Postman

## 📚 Learning Resources

This project demonstrates:

- **JPA/Hibernate**: All inheritance strategies and relationship types
- **Spring Boot**: REST API development, dependency injection
- **Angular**: Component architecture, reactive forms, HTTP services
- **TypeScript**: Type-safe frontend development
- **Responsive Design**: Mobile-first CSS approach

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is for educational purposes and demonstrates enterprise application development patterns.

---

**Happy Coding! 🚀**

For detailed documentation on individual components, see:

- [Backend README](program-chair-backend/README.md)
- [Frontend README](program-chair-frontend/README.md)
