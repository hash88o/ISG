# Program Chair Management System - Frontend

A modern Angular frontend application for managing program chairs, conferences, committees, and academic relationships. Features a responsive design with comprehensive forms for managing complex relationships.

## 🚀 Features

### Core Functionality

- **Program Chair Management**: Complete CRUD operations with rich forms
- **Relationship Management**: Intuitive interfaces for managing all relationship types
- **Responsive Design**: Mobile-first approach with modern UI components
- **Real-time Validation**: Client-side validation with immediate feedback
- **Error Handling**: Comprehensive error handling with user-friendly messages

### Form Features

- **Multi-section Forms**: Organized forms with logical groupings
- **Dynamic Dropdowns**: Institution and research area selection
- **Checkbox Groups**: Multiple research area selection
- **Auto-validation**: Real-time form validation
- **Loading States**: Visual feedback during operations

### Data Management

- **Local Storage**: Persistent data storage (no external database required)
- **Service Layer**: Organized service architecture
- **Type Safety**: Full TypeScript support with interfaces
- **HTTP Integration**: RESTful API communication with backend

## 🛠️ Tech Stack

- **Framework**: Angular 17+
- **Language**: TypeScript
- **Styling**: CSS3 with responsive design
- **HTTP Client**: Angular HttpClient
- **Forms**: Angular Reactive Forms and Template-driven Forms
- **Routing**: Angular Router
- **Build Tool**: Angular CLI

## 📁 Project Structure

```
src/
├── app/
│   ├── components/
│   │   ├── program-chair/
│   │   │   ├── chair-form/           # Create/Edit program chair form
│   │   │   │   ├── chair-form.component.ts
│   │   │   │   ├── chair-form.component.html
│   │   │   │   └── chair-form.component.css
│   │   │   ├── chair-list/           # List all program chairs
│   │   │   │   ├── chair-list.component.ts
│   │   │   │   ├── chair-list.component.html
│   │   │   │   └── chair-list.component.css
│   │   │   └── chair-detail/         # Detailed view components
│   │   ├── conference/               # Conference management
│   │   ├── committee/                # Committee management
│   │   ├── institution/              # Institution management
│   │   └── research-area/            # Research area management
│   ├── models/
│   │   └── program-chair.model.ts    # TypeScript interfaces
│   ├── services/
│   │   ├── program-chair.service.ts  # Program chair API service
│   │   ├── institution.service.ts    # Institution API service
│   │   ├── research-area.service.ts  # Research area API service
│   │   ├── conference.service.ts     # Conference API service
│   │   ├── committee.service.ts      # Committee API service
│   │   └── api.service.ts           # Base API service
│   ├── app.routes.ts                # Application routing
│   ├── app.config.ts                # Application configuration
│   └── app.ts                       # Root component
├── styles.css                       # Global styles
└── index.html                       # Main HTML file
```

## 🚀 Getting Started

### Prerequisites

- Node.js 18+
- npm 9+
- Angular CLI 17+

### Installation

1. **Clone the repository**

   ```bash
   git clone <repository-url>
   cd program-chair-frontend
   ```

2. **Install dependencies**

   ```bash
   npm install
   ```

3. **Start the development server**

   ```bash
   npm start
   # or
   ng serve
   ```

4. **Open the application**
   Navigate to `http://localhost:4200`

### Build for Production

```bash
# Build for production
npm run build
# or
ng build --configuration production

# Serve production build locally
npm run serve:prod
```

## 🎨 UI Components

### Program Chair Form

A comprehensive form divided into logical sections:

#### Basic Information

- **Email**: Required, validated format
- **Name**: Required, 2-100 characters
- **Phone**: Required, minimum 10 digits
- **Affiliation**: Required

#### Professional Information

- **Years of Experience**: Optional, positive number
- **Specialization**: Optional text field
- **Biography**: Optional textarea

#### Affiliations

- **Institution**: Dropdown selection
- **Research Areas**: Multi-select checkboxes

### Features

- **Real-time Validation**: Immediate feedback on input errors
- **Loading States**: Visual indicators during save operations
- **Error Handling**: User-friendly error messages
- **Responsive Design**: Works on all device sizes

## 📊 Data Models

### Core Interfaces

```typescript
// Program Chair Model
interface ProgramChair {
  id?: number;
  chairId?: string;
  emailId: string;
  name: string;
  phoneNo: string;
  affiliation: string;
  yearsOfExperience?: number;
  specialization?: string;
  bio?: string;
  isActive?: boolean;
  chairProfile?: ChairProfile;
  conferences?: Conference[];
  committees?: Committee[];
  institution?: Institution;
  researchAreas?: ResearchArea[];
}

// Supporting Models
interface Institution {
  id: number;
  name: string;
  address: string;
  website?: string;
}

interface ResearchArea {
  id: number;
  name: string;
  description: string;
}

interface Conference {
  id?: number;
  name: string;
  location: string;
  startDate: string;
  endDate: string;
  description?: string;
  website?: string;
}
```

## 🔌 API Integration

### Backend Configuration

The frontend is configured to communicate with the Spring Boot backend:

- **Backend URL**: `http://localhost:8080`
- **API Base Path**: `/api`
- **CORS**: Configured for localhost:4200

### Service Layer

#### ProgramChairService

```typescript
// Core CRUD operations
getAll(): Observable<ProgramChair[]>
getById(id: number): Observable<ProgramChair>
create(chair: ProgramChair): Observable<ProgramChair>
update(id: number, chair: ProgramChair): Observable<ProgramChair>
delete(id: number): Observable<void>

// Relationship management
assignToInstitution(chairId: number, institutionId: number): Observable<ProgramChair>
addResearchArea(chairId: number, researchAreaId: number): Observable<ProgramChair>
```

#### HTTP Interceptors

- **Error Handling**: Global error handling for HTTP requests
- **Loading States**: Automatic loading state management
- **CORS Headers**: Proper header configuration

## 🎯 Features in Detail

### Form Validation

- **Client-side Validation**: Immediate feedback using Angular validators
- **Custom Validators**: Email format, phone number length
- **Visual Feedback**: Error highlighting and messages

### Relationship Management

- **Institution Assignment**: Dropdown selection with search
- **Research Areas**: Multi-select with visual checkboxes
- **Dynamic Loading**: Real-time data loading from backend

### Error Handling

- **HTTP Errors**: Graceful handling of network errors
- **Validation Errors**: Clear field-level error messages
- **User Feedback**: Toast notifications and alerts

### Responsive Design

- **Mobile-first**: Optimized for mobile devices
- **Tablet Support**: Adapted layouts for tablets
- **Desktop**: Full-featured desktop interface

## 🎨 Styling

### CSS Architecture

- **Component Scoping**: Scoped styles for each component
- **Responsive Grid**: CSS Grid and Flexbox layouts
- **Modern Design**: Clean, professional appearance

### Key Features

- **Form Sections**: Visually grouped form sections with fieldsets
- **Button States**: Hover, focus, and disabled states
- **Loading Indicators**: Spinners and skeleton screens
- **Error States**: Visual error highlighting

### Color Scheme

- **Primary**: #007bff (Bootstrap Blue)
- **Secondary**: #6c757d (Bootstrap Gray)
- **Success**: #28a745 (Bootstrap Green)
- **Danger**: #dc3545 (Bootstrap Red)

## 🔧 Development

### Development Server

```bash
# Start dev server with hot reload
ng serve

# Start with specific port
ng serve --port 4200

# Start with open browser
ng serve --open
```

### Code Generation

```bash
# Generate new component
ng generate component components/new-component

# Generate new service
ng generate service services/new-service

# Generate new model
ng generate interface models/new-model
```

### Testing

```bash
# Run unit tests
ng test

# Run e2e tests
ng e2e

# Generate test coverage
ng test --code-coverage
```

### Linting

```bash
# Run linter
ng lint

# Fix linting issues
ng lint --fix
```

## 📱 Browser Support

- **Chrome**: Latest 2 versions
- **Firefox**: Latest 2 versions
- **Safari**: Latest 2 versions
- **Edge**: Latest 2 versions

## 🚀 Deployment

### Local Development

1. Ensure backend is running on `http://localhost:8080`
2. Start frontend with `ng serve`
3. Access application at `http://localhost:4200`

### Production Build

```bash
# Build for production
ng build --configuration production

# Output directory: dist/program-chair-frontend
# Serve static files from any web server
```

### Environment Configuration

Configure different environments in:

- `src/environments/environment.ts` (development)
- `src/environments/environment.prod.ts` (production)

## 🔍 Troubleshooting

### Common Issues

1. **Backend Connection Issues**

   - Verify backend is running on port 8080
   - Check CORS configuration
   - Ensure API endpoints are accessible

2. **Form Validation Issues**

   - Check required field markers (\*)
   - Verify email format validation
   - Ensure phone number meets minimum length

3. **Data Loading Issues**
   - Check browser console for HTTP errors
   - Verify backend API responses
   - Check network connectivity

### Development Tips

- Use browser developer tools for debugging
- Check Angular DevTools extension
- Monitor network requests in browser
- Use console.log for debugging service calls

## 📚 Additional Resources

- [Angular Documentation](https://angular.io/docs)
- [TypeScript Handbook](https://www.typescriptlang.org/docs/)
- [Angular Material](https://material.angular.io/) (for future UI enhancements)
- [Angular CLI Reference](https://angular.io/cli)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 Code Style

- Use TypeScript strict mode
- Follow Angular style guide
- Use meaningful component and variable names
- Add JSDoc comments for complex functions
- Maintain consistent indentation (2 spaces)

## 📞 Support

For questions and support:

- Check browser console for errors
- Verify backend connectivity
- Review component templates for proper data binding
- Check service layer for API integration issues

---

**Note**: This frontend application requires the corresponding Spring Boot backend to be running for full functionality. Ensure both applications are configured with proper CORS settings for seamless integration.
