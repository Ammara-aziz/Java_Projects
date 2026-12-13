# University Life OS

A responsive student productivity and academic management dashboard built with:

- HTML5
- CSS3
- Bootstrap 5
- Vanilla JavaScript ES6+
- Browser localStorage

## Features

### Dashboard

Provides an overview of:

- Semester GPA
- CGPA
- Average attendance
- Pending tasks
- Today's classes
- Upcoming tasks
- Attendance overview

### Courses

Students can:

- Add courses
- Delete courses
- View instructor
- View credit hours
- View classroom
- View attendance
- View current grade

### Timetable

Displays the weekly class schedule.

### Tasks

Students can:

- Add tasks
- Select task type
- Select course
- Set due date
- Set priority
- Mark tasks completed
- Delete tasks
- Filter by status
- Filter by priority

### Attendance

Displays:

- Attendance percentage
- Classes attended
- Total classes
- Attendance status

### Grades & GPA

Displays:

- Assessment marks
- Current percentage
- Estimated grade
- Semester GPA
- CGPA
- Credit hours

## Data persistence

The application stores its state in browser localStorage.

Storage key:

university-life-os-state

No backend is required for this version.

## Project structure

University-Life-OS/

    index.html

    assets/
        css/
            variables.css
            base.css
            layout.css
            components.css

        js/
            main.js
            state.js
            storage.js
            utils.js
            ui.js
            events.js

    README.md

## Running locally

Because the project uses JavaScript ES modules, the recommended approach is to run a small local server.

### Option 1: VS Code Live Server

1. Open the project folder in VS Code.
2. Install the Live Server extension.
3. Right-click `index.html`.
4. Select "Open with Live Server".

### Option 2: Python

If Python is installed:

    python -m http.server 5500

Then open:

    http://localhost:5500

### Option 3: Node.js

If Node.js is installed:

    npx serve .

Then open the URL shown in the terminal.

## Deployment

No build step is required.

### GitHub Pages

1. Create a GitHub repository.
2. Upload the complete project.
3. Go to Settings.
4. Select Pages.
5. Select the main branch.
6. Select the root folder.
7. Save.

GitHub Pages will serve `index.html`.

### Netlify

1. Create a Netlify account.
2. Choose "Add new site".
3. Select "Deploy manually".
4. Drag the entire University-Life-OS folder into the deployment area.

No build command is required.

### Vercel

1. Create a Vercel account.
2. Import the GitHub repository.
3. Framework preset: Other.
4. Build command: leave empty.
5. Output directory: leave empty.
6. Deploy.

## Important

This version intentionally uses localStorage rather than a backend.

If a real backend is added later, the application can replace the storage layer with API calls while keeping much of the UI and application logic.

Possible future architecture:

Frontend
    ↓
REST API
    ↓
Spring Boot
    ↓
PostgreSQL / MySQL

## Browser support

The project uses modern JavaScript features such as:

- ES modules
- structuredClone
- template literals
- optional chaining
- nullish coalescing

