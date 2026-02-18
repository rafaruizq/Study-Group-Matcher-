# Frontend - React Application

A modern React.js frontend for the Student Group Matcher application.

## Features

- **Profile Management**: Create and manage student profiles
- **Availability Scheduler**: Set weekly study availability
- **Smart Matching**: Find compatible study partners
- **Responsive Design**: Mobile-friendly UI with professional minimalist aesthetic

## Technologies

- React 18.2
- Axios for API communication
- CSS Grid and Flexbox for responsive layout
- React Hooks (useState, useContext, useCallback)

## Installation

```bash
npm install
```

## Running the Application

```bash
npm start
```

The frontend will run on `http://localhost:3000`

## Building for Production

```bash
npm run build
```

## Project Structure

```
src/
├── components/
│   ├── common/           # Reusable UI components
│   ├── forms/            # Form components
│   └── dashboard/        # Dashboard layouts
├── context/              # React Context for state management
├── hooks/                # Custom React hooks
├── services/             # API service layer with Axios
├── styles/               # Global and component styles
├── App.js                # Main application component
└── index.js              # Entry point
```

## API Integration

The frontend communicates with the Spring Boot backend at `http://localhost:8080/api` by default.

### Environment Variables

Set `REACT_APP_API_URL` to use a different API endpoint:

```bash
REACT_APP_API_URL=http://your-api-url:8080/api npm start
```

## Design System

The application uses a **Professional Minimalist** design approach:

- **Colors**: Neutral tones with Indigo accent (#4F46E5)
- **Typography**: System sans-serif fonts
- **Spacing**: Consistent 0.5rem and 1rem increments
- **Components**: Modular, reusable UI elements

## Available Scripts

- `npm start` - Start development server
- `npm test` - Run tests
- `npm run build` - Create production build
- `npm run eject` - Eject from Create React App (one-way operation)
