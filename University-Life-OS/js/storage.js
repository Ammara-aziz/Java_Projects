/*
 * University Life OS
 * storage.js
 *
 * Responsible only for saving and loading application state.
 */

const STORAGE_KEY = "university-life-os-state";

export function saveState(state) {
    try {
        localStorage.setItem(
            STORAGE_KEY,
            JSON.stringify(state)
        );
    } catch (error) {
        console.error("Unable to save application state:", error);
    }
}

export function loadState() {
    try {
        const savedState = localStorage.getItem(STORAGE_KEY);

        if (!savedState) {
            return null;
        }

        return JSON.parse(savedState);

    } catch (error) {
        console.error("Unable to load application state:", error);

        return null;
    }
}

export function clearStoredState() {
    try {
        localStorage.removeItem(STORAGE_KEY);
    } catch (error) {
        console.error("Unable to clear application state:", error);
    }
}