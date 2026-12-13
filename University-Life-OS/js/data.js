/*
 * University Life OS
 * Default/sample data.
 *
 * This file contains realistic demo data used when the application
 * is opened for the first time.
 */

const DEFAULT_APP_DATA = {
    profile: {
        name: "Ammara Gul",
        degree: "BS Software Engineering",
        semester: 2,
        university: "University Student"
    },

    courses: [
        {
            id: "course-pf",
            name: "Programming Fundamentals",
            code: "CP113",
            instructor: "Dr. Ahmed",
            credits: 3,
            section: "BSSE-2A",
            room: "Lab 4",
            attendance: {
                present: 18,
                total: 20
            }
        },
        {
            id: "course-calculus",
            name: "Calculus & Analytical Geometry",
            code: "MAT113",
            instructor: "Dr. Sara",
            credits: 3,
            section: "BSSE-2A",
            room: "Room 203",
            attendance: {
                present: 17,
                total: 20
            }
        },
        {
            id: "course-dld",
            name: "Digital Logic & Design",
            code: "AR102",
            instructor: "Dr. Hamza",
            credits: 2,
            section: "BSSE-2A",
            room: "Lab 2",
            attendance: {
                present: 15,
                total: 20
            }
        },
        {
            id: "course-english",
            name: "Expository Writing",
            code: "ENG211",
            instructor: "Ms. Hina",
            credits: 3,
            section: "BSSE-2A",
            room: "Room 105",
            attendance: {
                present: 19,
                total: 20
            }
        },
        {
            id: "course-civics",
            name: "Civics & Community Engagement",
            code: "CCE201",
            instructor: "Mr. Ali",
            credits: 2,
            section: "BSSE-2A",
            room: "Room 112",
            attendance: {
                present: 14,
                total: 20
            }
        }
    ],

    timetable: [
        {
            id: "class-1",
            courseId: "course-pf",
            day: "Monday",
            start: "09:00",
            end: "11:00",
            room: "Lab 4"
        },
        {
            id: "class-2",
            courseId: "course-calculus",
            day: "Tuesday",
            start: "10:00",
            end: "11:00",
            room: "Room 203"
        },
        {
            id: "class-3",
            courseId: "course-dld",
            day: "Tuesday",
            start: "11:00",
            end: "12:00",
            room: "Lab 2"
        },
        {
            id: "class-4",
            courseId: "course-pf",
            day: "Wednesday",
            start: "09:00",
            end: "10:00",
            room: "Lab 4"
        },
        {
            id: "class-5",
            courseId: "course-english",
            day: "Wednesday",
            start: "12:00",
            end: "13:00",
            room: "Room 105"
        },
        {
            id: "class-6",
            courseId: "course-dld",
            day: "Thursday",
            start: "10:00",
            end: "11:00",
            room: "Lab 2"
        },
        {
            id: "class-7",
            courseId: "course-calculus",
            day: "Thursday",
            start: "11:00",
            end: "12:00",
            room: "Room 203"
        },
        {
            id: "class-8",
            courseId: "course-civics",
            day: "Friday",
            start: "10:00",
            end: "11:00",
            room: "Room 112"
        }
    ],

    tasks: [
        {
            id: "task-1",
            title: "PF Assignment #3",
            description: "Complete the array and function exercises.",
            type: "assignment",
            courseId: "course-pf",
            dueDate: "2026-09-05",
            priority: "high",
            status: "in-progress"
        },
        {
            id: "task-2",
            title: "Calculus Quiz Preparation",
            description: "Review differentiation rules and practice problems.",
            type: "quiz",
            courseId: "course-calculus",
            dueDate: "2026-09-07",
            priority: "medium",
            status: "pending"
        },
        {
            id: "task-3",
            title: "DLD Project Report",
            description: "Finalize the automated MCQ answer checker report.",
            type: "project",
            courseId: "course-dld",
            dueDate: "2026-09-04",
            priority: "high",
            status: "completed"
        },
        {
            id: "task-4",
            title: "English Presentation Outline",
            description: "Prepare the structure and key talking points.",
            type: "presentation",
            courseId: "course-english",
            dueDate: "2026-09-10",
            priority: "medium",
            status: "pending"
        },
        {
            id: "task-5",
            title: "Weekly Java Practice",
            description: "Practice functions, arrays and ArrayList problems.",
            type: "study",
            courseId: "course-pf",
            dueDate: "2026-09-06",
            priority: "low",
            status: "pending"
        }
    ],

    assessments: [
        {
            id: "assessment-1",
            courseId: "course-pf",
            name: "Assignments",
            obtained: 14,
            total: 15,
            weight: 15
        },
        {
            id: "assessment-2",
            courseId: "course-pf",
            name: "Quizzes",
            obtained: 13,
            total: 15,
            weight: 15
        },
        {
            id: "assessment-3",
            courseId: "course-pf",
            name: "Midterm",
            obtained: 21,
            total: 25,
            weight: 25
        },
        {
            id: "assessment-4",
            courseId: "course-calculus",
            name: "Assignments",
            obtained: 13,
            total: 15,
            weight: 15
        },
        {
            id: "assessment-5",
            courseId: "course-calculus",
            name: "Midterm",
            obtained: 19,
            total: 25,
            weight: 25
        },
        {
            id: "assessment-6",
            courseId: "course-dld",
            name: "Lab Work",
            obtained: 18,
            total: 20,
            weight: 20
        },
        {
            id: "assessment-7",
            courseId: "course-dld",
            name: "Midterm",
            obtained: 19,
            total: 25,
            weight: 25
        },
        {
            id: "assessment-8",
            courseId: "course-english",
            name: "Assignments",
            obtained: 14,
            total: 15,
            weight: 15
        },
        {
            id: "assessment-9",
            courseId: "course-english",
            name: "Presentation",
            obtained: 18,
            total: 20,
            weight: 20
        },
        {
            id: "assessment-10",
            courseId: "course-civics",
            name: "Midterm",
            obtained: 17,
            total: 25,
            weight: 25
        }
    ],

    academicHistory: [
        {
            semester: "Semester 1",
            gpa: 3.42,
            credits: 15
        }
    ]
};