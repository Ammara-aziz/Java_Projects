/*
 * University Life OS
 * state.js
 *
 * Application state and initial demo data.
 */

const initialState = {
    student: {
        name: "Ammara Gul",
        degree: "BS Software Engineering",
        semester: 2,
        cgpa: 3.42
    },

    courses: [
        {
            id: "course-pf",
            name: "Programming Fundamentals",
            code: "CP113",
            instructor: "Dr. Ahmed",
            credits: 3,
            room: "Lab 4"
        },
        {
            id: "course-calculus",
            name: "Calculus & Analytical Geometry",
            code: "MAT113",
            instructor: "Dr. Sarah",
            credits: 3,
            room: "Room 203"
        },
        {
            id: "course-dld",
            name: "Digital Logic & Design",
            code: "AR102",
            instructor: "Dr. Hassan",
            credits: 2,
            room: "Lab 2"
        },
        {
            id: "course-english",
            name: "Expository Writing",
            code: "ENG211",
            instructor: "Ms. Nadia",
            credits: 3,
            room: "Room 104"
        },
        {
            id: "course-civics",
            name: "Civics & Community Engagement",
            code: "CCE201",
            instructor: "Dr. Farah",
            credits: 2,
            room: "Room 301"
        }
    ],

    timetable: [
        {
            id: "class-1",
            courseId: "course-pf",
            day: "Monday",
            start: "09:00",
            end: "11:00"
        },
        {
            id: "class-2",
            courseId: "course-calculus",
            day: "Monday",
            start: "11:30",
            end: "12:30"
        },
        {
            id: "class-3",
            courseId: "course-dld",
            day: "Tuesday",
            start: "10:00",
            end: "12:00"
        },
        {
            id: "class-4",
            courseId: "course-english",
            day: "Wednesday",
            start: "09:00",
            end: "10:00"
        },
        {
            id: "class-5",
            courseId: "course-pf",
            day: "Wednesday",
            start: "10:00",
            end: "11:00"
        },
        {
            id: "class-6",
            courseId: "course-civics",
            day: "Thursday",
            start: "11:00",
            end: "12:00"
        },
        {
            id: "class-7",
            courseId: "course-calculus",
            day: "Thursday",
            start: "12:00",
            end: "13:00"
        },
        {
            id: "class-8",
            courseId: "course-dld",
            day: "Friday",
            start: "09:00",
            end: "11:00"
        }
    ],

    tasks: [
        {
            id: "task-1",
            title: "PF Assignment #3",
            type: "Assignment",
            courseId: "course-pf",
            dueDate: "2026-09-08",
            priority: "high",
            status: "in-progress",
            description: "Complete arrays and functions exercises."
        },
        {
            id: "task-2",
            title: "Calculus Quiz Preparation",
            type: "Quiz Preparation",
            courseId: "course-calculus",
            dueDate: "2026-09-10",
            priority: "medium",
            status: "pending",
            description: "Revise differentiation rules."
        },
        {
            id: "task-3",
            title: "DLD Lab Report",
            type: "Assignment",
            courseId: "course-dld",
            dueDate: "2026-09-05",
            priority: "high",
            status: "pending",
            description: "Complete the digital logic lab report."
        },
        {
            id: "task-4",
            title: "English Presentation",
            type: "Presentation",
            courseId: "course-english",
            dueDate: "2026-09-15",
            priority: "medium",
            status: "pending",
            description: "Prepare presentation slides and speaker notes."
        },
        {
            id: "task-5",
            title: "Review Civics Chapter 4",
            type: "Study",
            courseId: "course-civics",
            dueDate: "2026-09-06",
            priority: "low",
            status: "completed",
            description: "Review approaches to community engagement."
        }
    ],

    attendance: [
        {
            courseId: "course-pf",
            attended: 20,
            total: 22
        },
        {
            courseId: "course-calculus",
            attended: 17,
            total: 20
        },
        {
            courseId: "course-dld",
            attended: 14,
            total: 18
        },
        {
            courseId: "course-english",
            attended: 18,
            total: 19
        },
        {
            courseId: "course-civics",
            attended: 13,
            total: 18
        }
    ],

    grades: [
        {
            courseId: "course-pf",
            assessments: [
                {
                    name: "Assignments",
                    obtained: 14,
                    total: 15
                },
                {
                    name: "Quizzes",
                    obtained: 13,
                    total: 15
                },
                {
                    name: "Midterm",
                    obtained: 21,
                    total: 25
                },
                {
                    name: "Final",
                    obtained: 0,
                    total: 45
                }
            ]
        },
        {
            courseId: "course-calculus",
            assessments: [
                {
                    name: "Assignments",
                    obtained: 13,
                    total: 15
                },
                {
                    name: "Quizzes",
                    obtained: 12,
                    total: 15
                },
                {
                    name: "Midterm",
                    obtained: 19,
                    total: 25
                },
                {
                    name: "Final",
                    obtained: 0,
                    total: 45
                }
            ]
        },
        {
            courseId: "course-dld",
            assessments: [
                {
                    name: "Assignments",
                    obtained: 14,
                    total: 15
                },
                {
                    name: "Quizzes",
                    obtained: 12,
                    total: 15
                },
                {
                    name: "Midterm",
                    obtained: 20,
                    total: 25
                },
                {
                    name: "Final",
                    obtained: 0,
                    total: 45
                }
            ]
        },
        {
            courseId: "course-english",
            assessments: [
                {
                    name: "Assignments",
                    obtained: 15,
                    total: 15
                },
                {
                    name: "Quizzes",
                    obtained: 13,
                    total: 15
                },
                {
                    name: "Midterm",
                    obtained: 22,
                    total: 25
                },
                {
                    name: "Final",
                    obtained: 0,
                    total: 45
                }
            ]
        },
        {
            courseId: "course-civics",
            assessments: [
                {
                    name: "Assignments",
                    obtained: 13,
                    total: 15
                },
                {
                    name: "Quizzes",
                    obtained: 11,
                    total: 15
                },
                {
                    name: "Midterm",
                    obtained: 18,
                    total: 25
                },
                {
                    name: "Final",
                    obtained: 0,
                    total: 45
                }
            ]
        }
    ]
};

let state = structuredClone(initialState);

export function getState() {
    return state;
}

export function resetState() {
    state = structuredClone(initialState);
}

export function setState(newState) {
    state = newState;
}

export function addCourse(course) {
    state.courses.push(course);

    state.attendance.push({
        courseId: course.id,
        attended: 0,
        total: 0
    });

    state.grades.push({
        courseId: course.id,
        assessments: []
    });
}

export function updateCourse(courseId, updatedCourse) {
    const index = state.courses.findIndex(
        course => course.id === courseId
    );

    if (index !== -1) {
        state.courses[index] = {
            ...state.courses[index],
            ...updatedCourse
        };
    }
}

export function deleteCourse(courseId) {
    state.courses = state.courses.filter(
        course => course.id !== courseId
    );

    state.timetable = state.timetable.filter(
        item => item.courseId !== courseId
    );

    state.tasks = state.tasks.filter(
        task => task.courseId !== courseId
    );

    state.attendance = state.attendance.filter(
        item => item.courseId !== courseId
    );

    state.grades = state.grades.filter(
        grade => grade.courseId !== courseId
    );
}

export function addTask(task) {
    state.tasks.push(task);
}

export function updateTask(taskId, updates) {
    const task = state.tasks.find(
        item => item.id === taskId
    );

    if (task) {
        Object.assign(task, updates);
    }
}

export function deleteTask(taskId) {
    state.tasks = state.tasks.filter(
        task => task.id !== taskId
    );
}