/*
 * University Life OS
 * ui.js
 *
 * Handles rendering and DOM updates.
 */

import {
    getCourseById,
    getAttendancePercentage,
    getAttendanceStatus,
    getGradeData,
    calculateSemesterGpa,
    getTotalCredits,
    formatGpa,
    formatDate,
    getDueLabel,
    formatTime,
    getTodayName,
    getFormattedToday,
    escapeHtml,
    sortTasksByDueDate
} from "./utils.js";

const sectionTitles = {
    dashboard: "Dashboard",
    courses: "Courses",
    timetable: "Timetable",
    tasks: "Tasks & Assignments",
    attendance: "Attendance",
    grades: "Grades & GPA"
};

export function renderAll(state) {
    renderDashboard(state);
    renderCourses(state);
    renderTaskCourseOptions(state);
    renderTasks(state);
    renderAttendance(state);
    renderTimetable(state);
    renderGrades(state);
}

export function renderDashboard(state) {
    const summaryContainer =
        document.getElementById("summaryCards");

    const semesterGpa =
        calculateSemesterGpa(state);

    const averageAttendance =
        state.attendance.length > 0
            ? state.attendance.reduce(
                (sum, item) =>
                    sum + getAttendancePercentage(item),
                0
            ) / state.attendance.length
            : 0;

    const pendingTasks =
        state.tasks.filter(
            task => task.status !== "completed"
        ).length;

    summaryContainer.innerHTML = `
        <div class="col-6 col-xl-3">
            <div class="stat-card stat-card-primary">
                <span>Semester GPA</span>
                <strong>${formatGpa(semesterGpa)}</strong>
                <small>Current semester</small>
            </div>
        </div>

        <div class="col-6 col-xl-3">
            <div class="stat-card">
                <span>CGPA</span>
                <strong>${formatGpa(state.student.cgpa)}</strong>
                <small>Overall academic record</small>
            </div>
        </div>

        <div class="col-6 col-xl-3">
            <div class="stat-card">
                <span>Attendance</span>
                <strong>${Math.round(averageAttendance)}%</strong>
                <small>Across all courses</small>
            </div>
        </div>

        <div class="col-6 col-xl-3">
            <div class="stat-card">
                <span>Pending Tasks</span>
                <strong>${pendingTasks}</strong>
                <small>Need your attention</small>
            </div>
        </div>
    `;

    document.getElementById(
        "dashboardDate"
    ).textContent = getFormattedToday();

    renderTodayClasses(state);
    renderDashboardTasks(state);
    renderDashboardAttendance(state);

    const gpaSnapshot =
        document.getElementById("gpaSnapshot");

    gpaSnapshot.innerHTML = `
        <div class="gpa-display">
            <div>
                <div class="gpa-number">
                    ${formatGpa(semesterGpa)}
                </div>

                <div class="gpa-label">
                    Current semester GPA
                </div>
            </div>

            <i class="bi bi-mortarboard-fill fs-2 text-primary"></i>
        </div>

        <div class="mt-3 small text-muted">
            ${getTotalCredits(state)} credit hours currently registered.
        </div>
    `;
}

function renderTodayClasses(state) {
    const container =
        document.getElementById("todayClasses");

    const today = getTodayName();

    const classes = state.timetable
        .filter(item => item.day === today)
        .sort((a, b) => a.start.localeCompare(b.start));

    if (classes.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <i class="bi bi-calendar-check"></i>
                <strong>No classes today</strong>
                <span>Enjoy your free time or catch up on tasks.</span>
            </div>
        `;

        return;
    }

    container.innerHTML = classes
        .map(item => {
            const course =
                getCourseById(state, item.courseId);

            return `
                <div class="class-item">
                    <div class="class-time">
                        ${formatTime(item.start)}
                        <br>
                        ${formatTime(item.end)}
                    </div>

                    <div class="class-info">
                        <strong>
                            ${escapeHtml(course?.name ?? "Unknown course")}
                        </strong>

                        <span>
                            ${escapeHtml(course?.code ?? "")}
                        </span>
                    </div>

                    <div class="class-room">
                        ${escapeHtml(course?.room ?? "TBA")}
                    </div>
                </div>
            `;
        })
        .join("");
}

function renderDashboardTasks(state) {
    const container =
        document.getElementById("dashboardTasks");

    const tasks = sortTasksByDueDate(
        state.tasks.filter(
            task => task.status !== "completed"
        )
    ).slice(0, 4);

    if (tasks.length === 0) {
        container.innerHTML = `
            <div class="empty-state">
                <i class="bi bi-check-circle"></i>
                <strong>All caught up!</strong>
                <span>No pending tasks.</span>
            </div>
        `;

        return;
    }

    container.innerHTML = tasks
        .map(task => {
            const course =
                getCourseById(state, task.courseId);

            return `
                <div class="task-item">
                    <div class="task-content">
                        <strong>
                            ${escapeHtml(task.title)}
                        </strong>

                        <span>
                            ${escapeHtml(course?.code ?? "Personal")}
                            · ${getDueLabel(task.dueDate)}
                        </span>
                    </div>

                    <span class="priority-badge priority-${task.priority}">
                        ${escapeHtml(task.priority)}
                    </span>
                </div>
            `;
        })
        .join("");
}

function renderDashboardAttendance(state) {
    const container =
        document.getElementById("dashboardAttendance");

    container.innerHTML = state.attendance
        .map(attendance => {
            const course =
                getCourseById(state, attendance.courseId);

            const percentage =
                getAttendancePercentage(attendance);

            const status =
                getAttendanceStatus(percentage);

            return `
                <div class="attendance-item">

                    <div class="attendance-header">
                        <span class="attendance-course">
                            ${escapeHtml(course?.code ?? "Unknown")}
                        </span>

                        <span class="attendance-percent">
                            ${percentage.toFixed(0)}%
                        </span>
                    </div>

                    <div class="attendance-progress">
                        <div
                            class="attendance-progress-bar ${status.className}"
                            style="width: ${Math.min(percentage, 100)}%"
                        ></div>
                    </div>

                    <div class="attendance-meta">
                        <span>
                            ${attendance.attended}/${attendance.total} attended
                        </span>

                        <span>${status.label}</span>
                    </div>

                </div>
            `;
        })
        .join("");
}

export function renderCourses(state) {
    const container =
        document.getElementById("coursesList");

    if (state.courses.length === 0) {
        container.innerHTML = `
            <div class="col-12">
                <div class="content-card">
                    <div class="empty-state">
                        <i class="bi bi-book"></i>
                        <strong>No courses yet</strong>
                        <span>Add your first course to get started.</span>
                    </div>
                </div>
            </div>
        `;

        return;
    }

    container.innerHTML = state.courses
        .map(course => {

            const attendance =
                state.attendance.find(
                    item => item.courseId === course.id
                );

            const percentage =
                getAttendancePercentage(attendance);

            const gradeRecord =
                state.grades.find(
                    item => item.courseId === course.id
                );

            const grade =
                getGradeData(gradeRecord);

            return `
                <div class="col-md-6 col-xl-4">

                    <article class="course-card">

                        <span class="course-code">
                            ${escapeHtml(course.code)}
                        </span>

                        <h3>
                            ${escapeHtml(course.name)}
                        </h3>

                        <div class="course-meta">

                            <div class="course-meta-item">
                                <span>Instructor</span>
                                <span>
                                    ${escapeHtml(course.instructor)}
                                </span>
                            </div>

                            <div class="course-meta-item">
                                <span>Credits</span>
                                <span>${course.credits}</span>
                            </div>

                            <div class="course-meta-item">
                                <span>Attendance</span>
                                <span>${percentage.toFixed(0)}%</span>
                            </div>

                            <div class="course-meta-item">
                                <span>Current Grade</span>
                                <span>${grade.grade}</span>
                            </div>

                        </div>

                        <div class="course-actions">

                            <button
                                class="btn btn-sm btn-outline-danger"
                                type="button"
                                data-delete-course="${course.id}"
                            >
                                <i class="bi bi-trash"></i>
                                Delete
                            </button>

                        </div>

                    </article>

                </div>
            `;
        })
        .join("");
}

export function renderTaskCourseOptions(state) {
    const select =
        document.getElementById("taskCourse");

    select.innerHTML = `
        <option value="">Personal / General</option>

        ${state.courses
            .map(course => `
                <option value="${course.id}">
                    ${escapeHtml(course.code)} — ${escapeHtml(course.name)}
                </option>
            `)
            .join("")}
    `;
}

export function renderTasks(state) {
    const container =
        document.getElementById("tasksList");

    const statusFilter =
        document.getElementById("taskStatusFilter").value;

    const priorityFilter =
        document.getElementById("taskPriorityFilter").value;

    let tasks = [...state.tasks];

    if (statusFilter !== "all") {
        tasks = tasks.filter(
            task => task.status === statusFilter
        );
    }

    if (priorityFilter !== "all") {
        tasks = tasks.filter(
            task => task.priority === priorityFilter
        );
    }

    tasks = sortTasksByDueDate(tasks);

    if (tasks.length === 0) {
        container.innerHTML = `
            <div class="col-12">
                <div class="content-card">
                    <div class="empty-state">
                        <i class="bi bi-check2-circle"></i>
                        <strong>No matching tasks</strong>
                        <span>
                            Try changing your filters or add a new task.
                        </span>
                    </div>
                </div>
            </div>
        `;

        return;
    }

    container.innerHTML = tasks
        .map(task => {

            const course =
                getCourseById(state, task.courseId);

            return `
                <div class="col-12">

                    <article class="task-item ${
                        task.status === "completed"
                            ? "task-completed"
                            : ""
                    }">

                        <input
                            class="form-check-input task-check"
                            type="checkbox"
                            ${task.status === "completed" ? "checked" : ""}
                            data-complete-task="${task.id}"
                            aria-label="Mark ${escapeHtml(task.title)} as complete"
                        >

                        <div class="task-content">

                            <strong>
                                ${escapeHtml(task.title)}
                            </strong>

                            <span>
                                ${escapeHtml(task.type)}
                                ·
                                ${escapeHtml(course?.code ?? "General")}
                                ·
                                Due ${formatDate(task.dueDate)}
                                ·
                                ${getDueLabel(task.dueDate)}
                            </span>

                            ${
                                task.description
                                    ? `
                                        <p class="mb-0 mt-1 small text-muted">
                                            ${escapeHtml(task.description)}
                                        </p>
                                    `
                                    : ""
                            }

                        </div>

                        <span class="priority-badge priority-${task.priority}">
                            ${escapeHtml(task.priority)}
                        </span>

                        <span class="status-badge status-${task.status}">
                            ${escapeHtml(task.status)}
                        </span>

                        <button
                            class="btn btn-sm btn-outline-danger"
                            type="button"
                            data-delete-task="${task.id}"
                            aria-label="Delete ${escapeHtml(task.title)}"
                        >
                            <i class="bi bi-trash"></i>
                        </button>

                    </article>

                </div>
            `;
        })
        .join("");
}

export function renderAttendance(state) {
    const container =
        document.getElementById("attendanceList");

    if (state.attendance.length === 0) {
        container.innerHTML = `
            <div class="col-12">
                <div class="content-card">
                    <div class="empty-state">
                        <i class="bi bi-person-check"></i>
                        <strong>No attendance data</strong>
                        <span>Add courses first.</span>
                    </div>
                </div>
            </div>
        `;

        return;
    }

    container.innerHTML = state.attendance
        .map(attendance => {

            const course =
                getCourseById(state, attendance.courseId);

            const percentage =
                getAttendancePercentage(attendance);

            const status =
                getAttendanceStatus(percentage);

            return `
                <div class="col-md-6">

                    <article class="content-card">

                        <div class="attendance-header">
                            <div>
                                <span class="course-code">
                                    ${escapeHtml(course?.code ?? "")}
                                </span>

                                <h3>
                                    ${escapeHtml(course?.name ?? "Unknown")}
                                </h3>
                            </div>

                            <strong>
                                ${percentage.toFixed(0)}%
                            </strong>
                        </div>

                        <div class="attendance-progress">
                            <div
                                class="attendance-progress-bar ${status.className}"
                                style="width: ${Math.min(percentage, 100)}%"
                            ></div>
                        </div>

                        <div class="attendance-meta">
                            <span>
                                ${attendance.attended}
                                attended out of
                                ${attendance.total}
                            </span>

                            <span>${status.label}</span>
                        </div>

                    </article>

                </div>
            `;
        })
        .join("");
}

export function renderTimetable(state) {
    const container =
        document.getElementById("timetableContainer");

    const days = [
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday"
    ];

    const times = [
        "09:00",
        "10:00",
        "11:00",
        "12:00",
        "13:00"
    ];

    let html = `
        <table class="table timetable">
            <thead>
                <tr>
                    <th>Time</th>
                    ${days.map(day => `<th>${day}</th>`).join("")}
                </tr>
            </thead>

            <tbody>
    `;

    times.forEach(time => {

        html += `
            <tr>
                <td class="time-cell">
                    ${formatTime(time)}
                </td>
        `;

        days.forEach(day => {

            const classItem =
                state.timetable.find(
                    item =>
                        item.day === day &&
                        item.start === time
                );

            if (!classItem) {
                html += "<td></td>";
                return;
            }

            const course =
                getCourseById(state, classItem.courseId);

            html += `
                <td>
                    <div class="timetable-class">

                        <strong>
                            ${escapeHtml(course?.code ?? "")}
                        </strong>

                        <span>
                            ${escapeHtml(course?.name ?? "")}
                        </span>

                        <span>
                            ${formatTime(classItem.start)}
                            -
                            ${formatTime(classItem.end)}
                        </span>

                        <span>
                            ${escapeHtml(course?.room ?? "TBA")}
                        </span>

                    </div>
                </td>
            `;
        });

        html += "</tr>";
    });

    html += `
            </tbody>
        </table>
    `;

    container.innerHTML = html;
}

export function renderGrades(state) {
    const container =
        document.getElementById("gradesList");

    const semesterGpa =
        calculateSemesterGpa(state);

    document.getElementById("semesterGpa").textContent =
        formatGpa(semesterGpa);

    document.getElementById("cgpaValue").textContent =
        formatGpa(state.student.cgpa);

    document.getElementById("creditHours").textContent =
        getTotalCredits(state);

    if (state.courses.length === 0) {
        container.innerHTML = `
            <div class="col-12">
                <div class="content-card">
                    <div class="empty-state">
                        <i class="bi bi-bar-chart"></i>
                        <strong>No grades available</strong>
                        <span>Add courses to begin tracking grades.</span>
                    </div>
                </div>
            </div>
        `;

        return;
    }

    container.innerHTML = state.courses
        .map(course => {

            const record =
                state.grades.find(
                    item => item.courseId === course.id
                );

            const gradeData =
                getGradeData(record);

            return `
                <div class="col-md-6">

                    <article class="grade-card">

                        <div class="grade-header">

                            <div>
                                <span class="course-code">
                                    ${escapeHtml(course.code)}
                                </span>

                                <h3>
                                    ${escapeHtml(course.name)}
                                </h3>
                            </div>

                            <span class="grade-value">
                                ${gradeData.grade}
                            </span>

                        </div>

                        <div class="grade-breakdown">

                            ${
                                record?.assessments?.length
                                    ? record.assessments
                                        .map(assessment => `
                                            <div class="grade-row">
                                                <span>
                                                    ${escapeHtml(assessment.name)}
                                                </span>

                                                <span>
                                                    ${assessment.obtained}
                                                    /
                                                    ${assessment.total}
                                                </span>
                                            </div>
                                        `)
                                        .join("")
                                    : `
                                        <div class="empty-state py-4">
                                            <span>
                                                No assessment data yet.
                                            </span>
                                        </div>
                                    `
                            }

                            <div class="grade-row">
                                <span>Current percentage</span>
                                <span>
                                    ${gradeData.percentage.toFixed(1)}%
                                </span>
                            </div>

                        </div>

                    </article>

                </div>
            `;
        })
        .join("");
}

export function showSection(sectionName) {
    document
        .querySelectorAll(".app-section")
        .forEach(section => {
            section.classList.remove("active");
        });

    const target =
        document.getElementById(`${sectionName}Section`);

    if (target) {
        target.classList.add("active");
    }

    document
        .querySelectorAll(".nav-link")
        .forEach(link => {
            link.classList.toggle(
                "active",
                link.dataset.section === sectionName
            );
        });

    document.getElementById(
        "currentPageTitle"
    ).textContent =
        sectionTitles[sectionName] ?? "Dashboard";
}

export function resetCourseForm() {
    document.getElementById("courseForm").reset();
    document.getElementById("courseId").value = "";

    document.getElementById(
        "courseModalTitle"
    ).textContent = "Add Course";
}

export function resetTaskForm() {
    document.getElementById("taskForm").reset();
    document.getElementById("taskId").value = "";

    document.getElementById(
        "taskModalTitle"
    ).textContent = "Add Task";
}