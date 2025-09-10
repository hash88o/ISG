# Quick Start Guide - Program Chair Management System

## 🚀 Start the Application

#### Alternative Simple Scripts:

```bash
# Backend (Terminal 1)
start-backend-simple.bat

# Frontend (Terminal 2)
start-frontend-simple.bat
```

### Method 2: Manual Commands

#### Backend (Terminal 1):

```bash
cd program-chair-backend
mvn clean install
mvn spring-boot:run
```

#### Frontend (Terminal 2):

```bash
cd program-chair-frontend
npm install
ng serve
```

## 🌐 Access Points

- **Frontend Application**: http://localhost:4200
- **Backend API**: http://localhost:8080/api
- **H2 Database Console**: http://localhost:8080/h2-console
  - URL: `jdbc:h2:mem:testdb`
  - Username: `sa`
  - Password: (leave empty)

## ✨ What's Fixed

### Frontend Issues Resolved:

- ✅ All TypeScript compilation errors fixed
- ✅ Model interfaces updated with missing properties
- ✅ Import references consolidated
- ✅ Form validation and field mapping corrected
- ✅ Relationship handling improved

### Backend Features:

- ✅ Auto-generation of Chair IDs (format: PC12345678)
- ✅ All inheritance patterns implemented
- ✅ All relationship types working
- ✅ Sample data auto-loaded

## 🎯 Key Features Ready to Test

### 1. Program Chair Management

- **Add new chairs** with full form validation
- **Institution selection** from dropdown
- **Research area selection** with checkboxes
- **Professional information** fields

### 2. Relationship Types

- **One-to-One**: Chair ↔ Profile
- **One-to-Many**: Chair → Conferences
- **Many-to-One**: Chair → Institution
- **Many-to-Many**: Chair ↔ Research Areas, Chair ↔ Committees

### 3. Inheritance Patterns

- **Single Table**: Person → Author, ChairPerson, Reviewer
- **Joined**: Academic → Professor, Researcher
- **Table Per Class**: Contact → EmailContact, PhoneContact, AddressContact

## 🧪 Testing the Application

### 1. Basic CRUD Operations

1. Open http://localhost:4200
2. Click "Add Program Chair"
3. Fill in required fields:
   - Email (validated format)
   - Name (2-100 characters)
   - Phone (minimum 10 digits)
   - Affiliation (required)
4. Optional fields:
   - Years of experience
   - Specialization
   - Biography
5. Select institution and research areas
6. Click "Create"

### 2. Database Verification

1. Open http://localhost:8080/h2-console
2. Connect with:
   - URL: `jdbc:h2:mem:testdb`
   - Username: `sa`
   - Password: (empty)
3. Check tables:
   - `program_chairs` - main data
   - `institutions` - reference data
   - `research_areas` - reference data
   - `chair_research_areas` - many-to-many join table

### 3. API Testing

- GET http://localhost:8080/api/program-chairs
- POST http://localhost:8080/api/program-chairs (with JSON body)
- GET http://localhost:8080/api/institutions
- GET http://localhost:8080/api/research-areas

## 🔧 If You Encounter Issues

### Frontend Won't Start:

```bash
cd program-chair-frontend
rm -rf node_modules package-lock.json
npm install
ng serve
```

### Backend Won't Start:

```bash
cd program-chair-backend
mvn clean install
mvn spring-boot:run
```

### Port Issues:

- Backend default: 8080
- Frontend default: 4200
- Check for conflicting processes: `netstat -ano | findstr :8080`

## 📚 Documentation

- **Main README**: [README.md](README.md)
- **Backend Guide**: [program-chair-backend/README.md](program-chair-backend/README.md)
- **Frontend Guide**: [program-chair-frontend/README.md](program-chair-frontend/README.md)
- **Manual Setup**: [MANUAL_START_GUIDE.md](MANUAL_START_GUIDE.md)

## 🎉 Success Indicators

### Backend Started Successfully:

```
Started ProgramChairApplication in X.XXX seconds
```

### Frontend Started Successfully:

```
Local:   http://localhost:4200/
webpack compiled successfully
```

### Application Working:

- Frontend loads without errors
- Can add new program chairs
- Data appears in H2 console
- API endpoints respond correctly

---

**All systems are now ready! Enjoy testing your Program Chair Management System! 🚀**
