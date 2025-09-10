# Manual Start Guide - Program Chair Management System

If the automated scripts are not working, follow these manual steps:

## Backend (Spring Boot)

### Step 1: Open Command Prompt/Terminal

```bash
# Navigate to project root
cd C:\Users\harsh\Desktop\ISG
```

### Step 2: Build Backend

```bash
cd program-chair-backend
mvn clean install
```

### Step 3: Run Backend

```bash
mvn spring-boot:run
```

**Expected Output:**

- Build should complete successfully
- Application should start on port 8080
- You should see "Started ProgramChairApplication" in the logs

**Access Points:**

- API: http://localhost:8080/api/program-chairs
- H2 Console: http://localhost:8080/h2-console

## Frontend (Angular)

### Step 1: Open New Command Prompt/Terminal

```bash
# Navigate to project root (new terminal)
cd C:\Users\harsh\Desktop\ISG
```

### Step 2: Install Dependencies

```bash
cd program-chair-frontend
npm install
```

### Step 3: Run Frontend

```bash
npm start
```

OR if that doesn't work:

```bash
npx ng serve
```

**Expected Output:**

- Dependencies should install successfully
- Angular dev server should start on port 4200
- Browser should open automatically or navigate to http://localhost:4200

## Troubleshooting

### Backend Issues

1. **Java Version Check:**

   ```bash
   java -version
   ```

   Should show Java 17 or higher

2. **Maven Check:**

   ```bash
   mvn -version
   ```

   Should show Maven 3.6+

3. **Port 8080 in use:**

   ```bash
   netstat -ano | findstr :8080
   ```

   If occupied, kill the process or change port in application.yml

4. **Build Errors:**
   - Delete `target` folder and rebuild
   - Check for compilation errors in the output

### Frontend Issues

1. **Node.js Version Check:**

   ```bash
   node --version
   ```

   Should show 18.0 or higher

2. **npm Check:**

   ```bash
   npm --version
   ```

   Should show version number

3. **Clear npm cache:**

   ```bash
   npm cache clean --force
   rm -rf node_modules
   npm install
   ```

4. **Port 4200 in use:**

   ```bash
   netstat -ano | findstr :4200
   ```

   Or start on different port:

   ```bash
   ng serve --port 4201
   ```

5. **Angular CLI not found:**
   ```bash
   npm install -g @angular/cli
   ```

## Alternative Simple Commands

### Quick Backend Start

```bash
cd program-chair-backend
java -jar target/program-chair-backend-1.0.0.jar
```

(Only works after mvn clean install)

### Quick Frontend Start

```bash
cd program-chair-frontend
npx ng serve --open
```

## Verification Steps

### Backend Running Successfully

1. Open http://localhost:8080/h2-console
2. Use connection: `jdbc:h2:mem:testdb`, username: `sa`, password: (empty)
3. Check if tables are created

### Frontend Running Successfully

1. Open http://localhost:4200
2. You should see the Program Chair Management interface
3. Try adding a new program chair

### Full Integration Test

1. Backend running on 8080
2. Frontend running on 4200
3. Open frontend, click "Add Program Chair"
4. Fill form and submit
5. Check if data appears in the list

## Common Error Solutions

### "mvn command not found"

- Install Maven from https://maven.apache.org/download.cgi
- Add Maven bin directory to PATH

### "ng command not found"

- Install Angular CLI: `npm install -g @angular/cli`
- Or use npx: `npx ng serve`

### "npm install fails"

- Try: `npm install --legacy-peer-deps`
- Clear cache: `npm cache clean --force`
- Delete node_modules and package-lock.json, then npm install

### CORS Errors

- Ensure backend is running on 8080
- Check backend logs for startup errors
- Verify CORS configuration allows localhost:4200

## Need Help?

If manual steps still don't work:

1. **Check System Requirements:**

   - Java 17+ installed and in PATH
   - Maven 3.6+ installed and in PATH
   - Node.js 18+ installed and in PATH
   - npm installed with Node.js

2. **Verify Project Structure:**

   ```
   ISG/
   ├── program-chair-backend/
   │   ├── src/
   │   ├── pom.xml
   │   └── mvnw
   ├── program-chair-frontend/
   │   ├── src/
   │   ├── package.json
   │   └── angular.json
   └── README.md
   ```

3. **Get More Details:**
   - Run commands with verbose output
   - Check log files for specific error messages
   - Ensure no antivirus/firewall blocking ports

## Quick Test Commands

```bash
# Test Java
java -version

# Test Maven
mvn -version

# Test Node
node --version

# Test npm
npm --version

# Test Angular CLI
ng version

# Test backend API (after starting)
curl http://localhost:8080/api/program-chairs

# Test frontend (after starting)
curl http://localhost:4200
```
