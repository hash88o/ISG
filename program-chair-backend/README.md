# Program Chair Management System - Backend

A comprehensive Spring Boot backend application for managing program chairs, conferences, committees, and academic relationships with support for all major JPA inheritance patterns and relationship types.

## 🚀 Features

### Core Functionality

- **Program Chair Management**: Complete CRUD operations for program chairs
- **Relationship Management**: Support for one-to-one, one-to-many, many-to-one, and many-to-many relationships
- **Inheritance Patterns**: Implementation of all JPA inheritance strategies
- **Auto-generation**: Automatic generation of chair IDs
- **Data Validation**: Comprehensive validation using Bean Validation API

### Inheritance Patterns Implemented

#### 1. Single Table Inheritance (`@InheritanceType.SINGLE_TABLE`)

- **Base Entity**: `Person.java`
- **Subclasses**: `Author`, `ChairPerson`, `Reviewer`
- **Location**: `src/main/java/com/programchair/entity/inheritance/single_table/`
- **Strategy**: All entities stored in a single table with discriminator column

#### 2. Table Per Subclass (`@InheritanceType.JOINED`)

- **Base Entity**: `Academic.java`
- **Subclasses**: `Professor`, `Researcher`
- **Location**: `src/main/java/com/programchair/entity/inheritance/joined/`
- **Strategy**: Separate tables for each subclass with foreign key relationships

#### 3. Table Per Concrete Class (`@InheritanceType.TABLE_PER_CLASS`)

- **Base Entity**: `Contact.java`
- **Subclasses**: `EmailContact`, `PhoneContact`, `AddressContact`
- **Location**: `src/main/java/com/programchair/entity/inheritance/table_per_class/`
- **Strategy**: Separate table for each concrete class

### Relationship Types

#### One-to-One

- **ProgramChair ↔ ChairProfile**: Each program chair has one profile

#### One-to-Many

- **ProgramChair → Conference**: A program chair can organize multiple conferences

#### Many-to-One

- **ProgramChair → Institution**: Multiple chairs can belong to one institution

#### Many-to-Many

- **ProgramChair ↔ ResearchArea**: Chairs can have multiple research areas
- **ProgramChair ↔ Committee**: Chairs can be members of multiple committees

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.2.x
- **Database**: H2 (In-memory for development)
- **ORM**: JPA/Hibernate
- **Validation**: Bean Validation API
- **Build Tool**: Maven
- **Java Version**: 17+

## 📁 Project Structure

```
src/main/java/com/programchair/
├── entity/
│   ├── base/
│   │   └── BaseEntity.java              # Base entity with common fields
│   ├── inheritance/
│   │   ├── single_table/                # Single table inheritance
│   │   │   ├── Person.java
│   │   │   ├── Author.java
│   │   │   ├── ChairPerson.java
│   │   │   └── Reviewer.java
│   │   ├── joined/                      # Table per subclass
│   │   │   ├── Academic.java
│   │   │   ├── Professor.java
│   │   │   └── Researcher.java
│   │   └── table_per_class/             # Table per concrete class
│   │       ├── Contact.java
│   │       ├── EmailContact.java
│   │       ├── PhoneContact.java
│   │       └── AddressContact.java
│   ├── relationships/                   # Relationship entities
│   │   ├── ChairProfile.java           # One-to-One
│   │   ├── Conference.java             # One-to-Many
│   │   ├── Institution.java            # Many-to-One
│   │   ├── ResearchArea.java           # Many-to-Many
│   │   └── Committee.java              # Many-to-Many
│   └── ProgramChair.java               # Main entity
├── repository/                         # Data access layer
├── service/                           # Business logic layer
├── controller/                        # REST API endpoints
├── config/                           # Configuration classes
└── ProgramChairApplication.java      # Main application class
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

### Installation

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd program-chair-backend
   ```

2. **Build the project**

   ```bash
   mvn clean install
   ```

3. **Run the application**

   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR directly:

   ```bash
   java -jar target/program-chair-backend-1.0.0.jar
   ```

### Configuration

The application uses H2 in-memory database by default. Configuration can be found in:

- `src/main/resources/application.yml`
- `src/main/resources/application.properties`

#### Default Configuration:

- **Server Port**: 8080
- **Database**: H2 (in-memory)
- **H2 Console**: http://localhost:8080/h2-console
- **Database URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (empty)

## 📚 API Documentation

### Base URL

```
http://localhost:8080/api
```

### Main Endpoints

#### Program Chairs

- `GET /program-chairs` - Get all program chairs
- `GET /program-chairs/{id}` - Get program chair by ID
- `GET /program-chairs/chair-id/{chairId}` - Get by chair ID
- `GET /program-chairs/email/{email}` - Get by email
- `POST /program-chairs` - Create new program chair
- `PUT /program-chairs/{id}` - Update program chair
- `DELETE /program-chairs/{id}` - Delete program chair

#### Relationship Management

- `POST /program-chairs/{chairId}/conferences` - Add conference
- `PUT /program-chairs/{chairId}/institution/{institutionId}` - Assign institution
- `POST /program-chairs/{chairId}/research-areas/{areaId}` - Add research area
- `POST /program-chairs/{chairId}/committees/{committeeId}` - Add to committee

#### Query Endpoints

- `GET /program-chairs/by-affiliation/{affiliation}` - Filter by affiliation
- `GET /program-chairs/active` - Get active chairs only
- `GET /program-chairs/experience/{minYears}` - Filter by experience
- `GET /program-chairs/research-area/{areaName}` - Filter by research area

### Sample Request/Response

#### Create Program Chair

```bash
curl -X POST http://localhost:8080/api/program-chairs \
  -H "Content-Type: application/json" \
  -d '{
    "emailId": "john.doe@university.edu",
    "name": "Dr. John Doe",
    "phoneNo": "+1-555-123-4567",
    "affiliation": "University of Technology",
    "yearsOfExperience": 10,
    "specialization": "Machine Learning",
    "bio": "Experienced researcher in AI and ML"
  }'
```

#### Response

```json
{
  "id": 1,
  "chairId": "PC12345678",
  "emailId": "john.doe@university.edu",
  "name": "Dr. John Doe",
  "phoneNo": "+1-555-123-4567",
  "affiliation": "University of Technology",
  "yearsOfExperience": 10,
  "specialization": "Machine Learning",
  "bio": "Experienced researcher in AI and ML",
  "isActive": true,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

## 🔧 Development

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
mvn clean package -Pproduction
```

### Database Access

- **H2 Console**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (leave empty)

### Sample Data

The application includes a data initializer (`DataInitializer.java`) that creates sample data on startup for testing purposes.

## 🔍 Features in Detail

### Auto-generated Chair IDs

- Format: `PC{8-character-UUID}`
- Example: `PC1A2B3C4D`
- Automatically generated when not provided

### Validation Rules

- **Email**: Must be valid format and unique
- **Name**: Required, 2-100 characters
- **Phone**: Required, minimum 10 characters
- **Affiliation**: Required
- **Years of Experience**: Non-negative number

### Relationship Features

- **Cascade Operations**: Proper cascade settings for related entities
- **Lazy Loading**: Optimized loading strategies
- **Bidirectional Relationships**: Properly maintained relationships
- **Orphan Removal**: Automatic cleanup of orphaned entities

## 🚨 CORS Configuration

The backend is configured to accept requests from `http://localhost:4200` (Angular frontend).

## 🔄 Database Schema

The application automatically creates the database schema on startup using Hibernate DDL auto-generation.

## 📝 Logging

- **SQL Logging**: Enabled for development
- **Hibernate Statistics**: Available for performance monitoring
- **Log Level**: DEBUG for SQL statements

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📞 Support

For issues and questions:

- Check the H2 console for database state
- Review application logs
- Ensure proper CORS configuration for frontend integration

---

**Note**: This is a development setup using H2 in-memory database. For production, configure a persistent database like PostgreSQL or MySQL.
