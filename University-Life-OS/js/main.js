/*
 * University Life OS
 * main.js
 *
 * Application entry point.
 */

import {
    getState,
    setState
} from "./state.js";

import {
    loadState,
    saveState
} from "./storage.js";

import {
    renderAll
} from "./ui.js";

import {
    initializeEvents
} from "./events.js";


function initializeApplication() {

    const savedState = loadState();

    if (savedState) {
        setState(savedState);
    }

    const controller = {
        persist() {
            saveState(getState());
        }
    };

    initializeEvents(controller);

    renderAll(getState());

    console.log("University Life OS initialized successfully.");
}


document.addEventListener(
    "DOMContentLoaded",
    initializeApplication
);