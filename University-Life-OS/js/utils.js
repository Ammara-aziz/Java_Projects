/*
 * University Life OS
 * utils.js
 *
 * Pure utility and calculation functions.
 */

export function generateId(prefix = "item") {
    return `${prefix}-${Date.now()}-${Math.random()
        .toString(36)
        .slice(2, 8)}`;
}

export function getCourseById(state, courseId) {
    return state.courses.find(
        course => course.id === courseId
    );
}

export function getAttendancePercentage(attendance) {
    if (!attendance || attendance.total <= 0) {
        return 0;
    }

    return (attendance.attended / attendance.total) * 100;
}

export function getAttendanceStatus(percentage) {
    if (percentage >= 85) {
        return {
            label: "Safe",
            className: "attendance-good"
        };
    }

    if (percentage >= 75) {
        return {
            label: "Warning",
            className: "attendance-warning"
        };
    }

    return {
        label: "Critical",
        className: "attendance-danger"
    };
}

export function getGradeFromPercentage(percentage) {
    if (percentage >= 85) return { grade: "A", points: 4.0 };
    if (percentage >= 80) return { grade: "A-", points: 3.7 };
    if (percentage >= 75) return { grade: "B+", points: 3.3 };
    if (percentage >= 70) return { grade: "B", points: 3.0 };
    if (percentage >= 65) return { grade: "B-", points: 2.7 };
    if (percentage >= 60) return { grade: "C+", points: 2.3 };
    if (percentage >= 55) return { grade: "C", points: 2.0 };
    if (percentage >= 50) return { grade: "C-", points: 1.7 };
    if (percentage >= 45) return { grade: "D", points: 1.0 };

    return { grade: "F", points: 0 };
}

export function getGradeData(gradeRecord) {
    if (!gradeRecord || gradeRecord.assessments.length === 0) {
        return {
            percentage: 0,
            grade: "--",
            points: 0
        };
    }

    const totalObtained = gradeRecord.assessments.reduce(
        (sum, assessment) => sum + Number(assessment.obtained),
        0
    );

    const totalMarks = gradeRecord.assessments.reduce(
        (sum, assessment) => sum + Number(assessment.total),
        0
    );

    const percentage =
        totalMarks > 0
            ? (totalObtained / totalMarks) * 100
            : 0;

    const gradeData = getGradeFromPercentage(percentage);

    return {
        percentage,
        grade: gradeData.grade,
        points: gradeData.points
    };
}

export function calculateSemesterGpa(state) {
    let totalQualityPoints = 0;
    let totalCredits = 0;

    state.courses.forEach(course => {
        const gradeRecord = state.grades.find(
            record => record.courseId === course.id
        );

        const gradeData = getGradeData(gradeRecord);

        totalQualityPoints +=
            gradeData.points * Number(course.credits);

        totalCredits += Number(course.credits);
    });

    if (totalCredits === 0) {
        return 0;
    }

    return totalQualityPoints / totalCredits;
}

export function getTotalCredits(state) {
    return state.courses.reduce(
        (total, course) => total + Number(course.credits),
        0
    );
}

export function formatGpa(value) {
    return Number(value).toFixed(2);
}

export function formatDate(dateString) {
    if (!dateString) {
        return "No date";
    }

    const date = new Date(`${dateString}T00:00:00`);

    if (Number.isNaN(date.getTime())) {
        return "Invalid date";
    }

    return new Intl.DateTimeFormat("en-US", {
        month: "short",
        day: "numeric",
        year: "numeric"
    }).format(date);
}

export function getDaysUntil(dateString) {
    const target = new Date(`${dateString}T00:00:00`);
    const today = new Date();

    today.setHours(0, 0, 0, 0);

    const difference =
        target.getTime() - today.getTime();

    return Math.ceil(
        difference / (1000 * 60 * 60 * 24)
    );
}

export function getDueLabel(dateString) {
    const days = getDaysUntil(dateString);

    if (days < 0) {
        return "Overdue";
    }

    if (days === 0) {
        return "Today";
    }

    if (days === 1) {
        return "Tomorrow";
    }

    return `In ${days} days`;
}

export function formatTime(time) {
    const [hours, minutes] = time.split(":");
    const hour = Number(hours);

    const suffix = hour >= 12 ? "PM" : "AM";
    const twelveHour = hour % 12 || 12;

    return `${twelveHour}:${minutes} ${suffix}`;
}

export function escapeHtml(value = "") {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}

export function getTodayName() {
    return new Intl.DateTimeFormat("en-US", {
        weekday: "long"
    }).format(new Date());
}

export function getFormattedToday() {
    return new Intl.DateTimeFormat("en-US", {
        weekday: "long",
        month: "long",
        day: "numeric",
        year: "numeric"
    }).format(new Date());
}

export function sortTasksByDueDate(tasks) {
    return [...tasks].sort(
        (a, b) =>
            new Date(a.dueDate) -
            new Date(b.dueDate)
    );
}