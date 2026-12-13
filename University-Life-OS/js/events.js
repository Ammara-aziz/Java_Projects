/*
 * University Life OS
 * events.js
 *
 * Central event handling layer.
 */

import {
    getState,
    addCourse,
    deleteCourse,
    addTask,
    updateTask,
    deleteTask
} from "./state.js";

import {
    generateId
} from "./utils.js";

import {
    renderAll,
    renderCourses,
    renderTasks,
    renderTaskCourseOptions,
    showSection,
    resetCourseForm,
    resetTaskForm
} from "./ui.js";

import {
    saveState,
    clearStoredState
} from "./storage.js";

let applicationController = null;

export function initializeEvents(controller) {
    applicationController = controller;

    initializeNavigation();
    initializeCourseForm();
    initializeTaskForm();
    initializeTaskFilters();
    initializeDynamicActions();
    initializeMobileNavigation();
    initializeResetButton();
}

function persistAndRender() {
    applicationController.persist();
    renderAll(getState());
}

function initializeNavigation() {
    document
        .querySelectorAll("[data-section]")
        .forEach(element => {

            element.addEventListener("click", () => {

                const section =
                    element.dataset.section;

                showSection(section);

                closeMobileNavigation();
            });
        });
}

function initializeCourseForm() {
    const form =
        document.getElementById("courseForm");

    form.addEventListener("submit", event => {

        event.preventDefault();

        if (!form.checkValidity()) {
            form.classList.add("was-validated");
            return;
        }

        const course = {
            id: generateId("course"),
            name:
                document.getElementById("courseName").value.trim(),
            code:
                document.getElementById("courseCode").value.trim().toUpperCase(),
            instructor:
                document.getElementById("courseInstructor").value.trim(),
            credits:
                Number(document.getElementById("courseCredits").value),
            room:
                document.getElementById("courseRoom").value.trim() || "TBA"
        };

        if (
            !course.name ||
            !course.code ||
            !course.instructor ||
            course.credits < 1
        ) {
            return;
        }

        addCourse(course);

        persistAndRender();

        bootstrap.Modal
            .getOrCreateInstance(
                document.getElementById("courseModal")
            )
            .hide();

        resetCourseForm();
    });
}

function initializeTaskForm() {
    const form =
        document.getElementById("taskForm");

    form.addEventListener("submit", event => {

        event.preventDefault();

        if (!form.checkValidity()) {
            form.classList.add("was-validated");
            return;
        }

        const title =
            document.getElementById("taskTitle")
                .value
                .trim();

        const dueDate =
            document.getElementById("taskDueDate").value;

        if (!title || !dueDate) {
            return;
        }

        const task = {
            id: generateId("task"),
            title,
            type:
                document.getElementById("taskType").value,
            courseId:
                document.getElementById("taskCourse").value || null,
            dueDate,
            priority:
                document.getElementById("taskPriority").value,
            status: "pending",
            description:
                document.getElementById("taskDescription")
                    .value
                    .trim()
        };

        addTask(task);

        persistAndRender();

        bootstrap.Modal
            .getOrCreateInstance(
                document.getElementById("taskModal")
            )
            .hide();

        resetTaskForm();
    });
}

function initializeTaskFilters() {
    document
        .getElementById("taskStatusFilter")
        .addEventListener("change", () => {
            renderTasks(getState());
        });

    document
        .getElementById("taskPriorityFilter")
        .addEventListener("change", () => {
            renderTasks(getState());
        });
}

function initializeDynamicActions() {

    document.addEventListener("click", event => {

        const deleteCourseButton =
            event.target.closest(
                "[data-delete-course]"
            );

        if (deleteCourseButton) {

            const courseId =
                deleteCourseButton.dataset.deleteCourse;

            const course =
                getState().courses.find(
                    item => item.id === courseId
                );

            if (!course) {
                return;
            }

            const confirmed =
                window.confirm(
                    `Delete ${course.name}? Related tasks, attendance and timetable entries will also be removed.`
                );

            if (!confirmed) {
                return;
            }

            deleteCourse(courseId);

            persistAndRender();

            return;
        }

        const deleteTaskButton =
            event.target.closest(
                "[data-delete-task]"
            );

        if (deleteTaskButton) {

            const taskId =
                deleteTaskButton.dataset.deleteTask;

            deleteTask(taskId);

            persistAndRender();

            return;
        }
    });

    document.addEventListener("change", event => {

        const checkbox =
            event.target.closest(
                "[data-complete-task]"
            );

        if (!checkbox) {
            return;
        }

        const taskId =
            checkbox.dataset.completeTask;

        updateTask(taskId, {
            status:
                checkbox.checked
                    ? "completed"
                    : "pending"
        });

        persistAndRender();
    });
}

function initializeMobileNavigation() {

    document
        .getElementById("mobileMenuButton")
        .addEventListener("click", () => {

            document
                .getElementById("sidebar")
                .classList.toggle("open");

            document
                .getElementById("sidebarOverlay")
                .classList.toggle("visible");
        });

    document
        .getElementById("sidebarOverlay")
        .addEventListener("click", closeMobileNavigation);
}

function closeMobileNavigation() {
    document
        .getElementById("sidebar")
        .classList.remove("open");

    document
        .getElementById("sidebarOverlay")
        .classList.remove("visible");
}

function initializeResetButton() {

    document
        .getElementById("resetDataButton")
        .addEventListener("click", () => {

            const confirmed =
                window.confirm(
                    "Reset University Life OS to the original demo data?"
                );

            if (!confirmed) {
                return;
            }

            clearStoredState();

            window.location.reload();
        });
}