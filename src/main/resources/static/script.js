const API_BASE = "/api";

// =====================================================
// CORE AUTH HELPERS
// =====================================================

function getToken() {
    return localStorage.getItem("token") || "";
}

function getRole() {
    return (localStorage.getItem("role") || "").toUpperCase();
}

function getUserName() {
    return localStorage.getItem("userName") || "";
}

function isLoggedIn() {
    return !!getToken();
}

function isAdmin() {
    return getRole() === "ADMIN";
}

function getAuthHeaders(extraHeaders = {}) {
    const headers = {
        "Content-Type": "application/json",
        ...extraHeaders
    };

    const token = getToken();
    if (token) {
        headers.Authorization = `Bearer ${token}`;
    }

    return headers;
}

function logout() {
    localStorage.removeItem("token");
    localStorage.removeItem("role");
    localStorage.removeItem("userName");
    localStorage.removeItem("selectedMovieId");
    localStorage.removeItem("selectedShowId");
    localStorage.removeItem("selectedScreenId");
    localStorage.removeItem("selectedSeats");
    window.location.href = "index.html";
}

function saveSession({ token, role, userName }) {
    if (token) localStorage.setItem("token", token);
    if (role) localStorage.setItem("role", role);
    if (userName) localStorage.setItem("userName", userName);
}

function clearSession() {
    localStorage.removeItem("token");
    localStorage.removeItem("role");
    localStorage.removeItem("userName");
    clearSelection();
}

// =====================================================
// SAFE FETCH WRAPPER
// =====================================================

async function request(url, options = {}) {
    const response = await fetch(`${API_BASE}${url}`, {
        ...options,
        headers: {
            ...(options.headers || {})
        }
    });

    let data = null;
    const contentType = response.headers.get("content-type") || "";

    try {
        if (contentType.includes("application/json")) {
            data = await response.json();
        } else {
            data = await response.text();
        }
    } catch {
        data = null;
    }

    if (!response.ok) {
        const message =
            (data && typeof data === "object" && (data.message || data.error)) ||
            (typeof data === "string" && data) ||
            `Request failed with status ${response.status}`;
        throw new Error(message);
    }

    return data;
}

async function getJSON(url, auth = false) {
    return request(url, {
        method: "GET",
        headers: auth ? getAuthHeaders() : { "Content-Type": "application/json" }
    });
}

async function postJSON(url, body = {}, auth = false) {
    return request(url, {
        method: "POST",
        headers: auth ? getAuthHeaders() : { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });
}

async function putJSON(url, body = {}, auth = false) {
    return request(url, {
        method: "PUT",
        headers: auth ? getAuthHeaders() : { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });
}

async function deleteJSON(url, auth = false) {
    return request(url, {
        method: "DELETE",
        headers: auth ? getAuthHeaders() : { "Content-Type": "application/json" }
    });
}

// =====================================================
// UI HELPERS
// =====================================================

function showSuccess(message) {
    alert(`✅ ${message}`);
}

function showError(message) {
    alert(`❌ ${message}`);
}

function showInfo(message) {
    alert(`ℹ️ ${message}`);
}

function formatDate(date) {
    if (!date) return "-";
    const d = new Date(date);
    if (Number.isNaN(d.getTime())) return "-";

    return d.toLocaleString("en-IN", {
        dateStyle: "medium",
        timeStyle: "short"
    });
}

function formatCurrency(value) {
    const num = Number(value || 0);
    return `₹${num.toLocaleString("en-IN")}`;
}

function escapeHtml(str) {
    return String(str || "")
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll('"', "&quot;")
        .replaceAll("'", "&#039;");
}

function shortText(text, length = 80) {
    const value = String(text || "");
    return value.length > length ? `${value.slice(0, length)}...` : value;
}

function toTitleCase(text) {
    return String(text || "")
        .toLowerCase()
        .replace(/\b\w/g, (c) => c.toUpperCase());
}

function parseRole(role) {
    return String(role || "")
        .replace("ROLE_", "")
        .trim()
        .toUpperCase();
}

function sleep(ms) {
    return new Promise((resolve) => setTimeout(resolve, ms));
}

function safeJsonParse(value, fallback = null) {
    try {
        return JSON.parse(value);
    } catch {
        return fallback;
    }
}

function setLoading(buttonOrSelector, isLoading, loadingText = "Loading...") {
    const el = typeof buttonOrSelector === "string"
        ? document.querySelector(buttonOrSelector)
        : buttonOrSelector;

    if (!el) return;

    if (isLoading) {
        if (!el.dataset.originalText) {
            el.dataset.originalText = el.textContent || "";
        }
        el.disabled = true;
        el.textContent = loadingText;
    } else {
        el.disabled = false;
        if (el.dataset.originalText) {
            el.textContent = el.dataset.originalText;
            delete el.dataset.originalText;
        }
    }
}

function showMessage(target, type, message) {
    const el = typeof target === "string" ? document.getElementById(target) : target;
    if (!el) return;

    const safeMessage = escapeHtml(message);

    el.innerHTML = `
        <div class="badge badge-${type === "success" ? "success" : "danger"}"
             style="padding:0.9rem 1rem; width:100%; justify-content:center;">
            ${safeMessage}
        </div>
    `;
}

function clearMessage(target) {
    const el = typeof target === "string" ? document.getElementById(target) : target;
    if (el) el.innerHTML = "";
}

// =====================================================
// AUTH / ROUTE PROTECTION
// =====================================================

function requireLogin() {
    if (!isLoggedIn()) {
        alert("Please login first");
        window.location.href = "index.html";
        return false;
    }
    return true;
}

function requireAdmin() {
    if (!requireLogin()) return false;

    if (!isAdmin()) {
        alert("Access denied");
        window.location.href = "movies.html";
        return false;
    }

    return true;
}

function redirectBasedOnRole() {
    if (!isLoggedIn()) {
        window.location.href = "index.html";
        return;
    }

    if (isAdmin()) {
        window.location.href = "admin.html";
    } else {
        window.location.href = "movies.html";
    }
}

function initAuthUI() {
    const userName = getUserName();
    const role = getRole();

    const userNameEl = document.querySelector("[data-user-name]");
    if (userNameEl && userName) {
        userNameEl.textContent = userName;
    }

    const roleBadgeEls = document.querySelectorAll("[data-role-badge]");
    roleBadgeEls.forEach((el) => {
        if (!role) return;
        el.textContent = role;
        el.style.display = "inline-flex";
    });

    const adminOnlyEls = document.querySelectorAll("[data-admin-only]");
    adminOnlyEls.forEach((el) => {
        el.style.display = isAdmin() ? "" : "none";
    });

    const loggedInOnlyEls = document.querySelectorAll("[data-logged-in-only]");
    loggedInOnlyEls.forEach((el) => {
        el.style.display = isLoggedIn() ? "" : "none";
    });

    const guestOnlyEls = document.querySelectorAll("[data-guest-only]");
    guestOnlyEls.forEach((el) => {
        el.style.display = isLoggedIn() ? "none" : "";
    });
}

// =====================================================
// LOCAL STORAGE HELPERS
// =====================================================

function saveSelectedMovie(movieId) {
    localStorage.setItem("selectedMovieId", movieId);
}

function getSelectedMovie() {
    return localStorage.getItem("selectedMovieId");
}

function saveSelectedShow(showId) {
    localStorage.setItem("selectedShowId", showId);
}

function getSelectedShow() {
    return localStorage.getItem("selectedShowId");
}

function saveSelectedScreen(screenId) {
    localStorage.setItem("selectedScreenId", screenId);
}

function getSelectedScreen() {
    return localStorage.getItem("selectedScreenId");
}

function saveSelectedSeats(seats) {
    localStorage.setItem("selectedSeats", JSON.stringify(seats || []));
}

function getSelectedSeats() {
    return safeJsonParse(localStorage.getItem("selectedSeats") || "[]", []);
}

function clearSelection() {
    localStorage.removeItem("selectedMovieId");
    localStorage.removeItem("selectedShowId");
    localStorage.removeItem("selectedScreenId");
    localStorage.removeItem("selectedSeats");
}

// =====================================================
// MOVIES API
// =====================================================

async function fetchMovies() {
    return getJSON("/movies");
}

async function fetchMovieById(movieId) {
    return getJSON(`/movies/${movieId}`);
}

async function createMovie(movieData) {
    return postJSON("/movies", movieData, true);
}

async function updateMovie(movieId, movieData) {
    return putJSON(`/movies/${movieId}`, movieData, true);
}

async function deleteMovie(movieId) {
    await deleteJSON(`/movies/${movieId}`, true);
    return true;
}

// =====================================================
// SHOWS API
// =====================================================

async function fetchShowsByMovie(movieId) {
    return getJSON(`/shows/movie/${movieId}`);
}

async function fetchShowById(showId) {
    return getJSON(`/shows/${showId}`);
}

async function createShow(showData) {
    return postJSON("/shows", showData, true);
}

async function updateShow(showId, showData) {
    return putJSON(`/shows/${showId}`, showData, true);
}

async function deleteShow(showId) {
    await deleteJSON(`/shows/${showId}`, true);
    return true;
}

async function fetchAllShows() {
    return getJSON("/shows", true);
}

// =====================================================
// SEATS API
// =====================================================

async function fetchSeatsByScreen(screenId) {
    return getJSON(`/seats/screen/${screenId}`);
}

async function fetchSeatsByShow(showId) {
    return getJSON(`/seats/show/${showId}`);
}

async function updateSeatStatus(seatId, seatData) {
    return putJSON(`/seats/${seatId}`, seatData, true);
}

// =====================================================
// BOOKINGS API
// =====================================================

async function createBooking(showId, seatIds) {
    return postJSON(
        "/bookings/create",
        {
            showId,
            seatIds
        },
        true
    );
}

async function payBooking(bookingId) {
    return postJSON(`/bookings/pay/${bookingId}`, {}, true);
}

async function fetchUserBookings() {
    return getJSON("/users/bookings", true);
}

async function fetchAllBookings() {
    return getJSON("/bookings", true);
}

async function cancelBooking(bookingId) {
    await putJSON(`/bookings/cancel/${bookingId}`, {}, true);
    return true;
}

async function getTicket(bookingId) {
    return getJSON(`/bookings/ticket/${bookingId}`, true);
}

// =====================================================
// USERS / ADMIN API
// =====================================================

async function fetchAllUsers() {
    return getJSON("/users", true);
}

async function fetchUserById(userId) {
    return getJSON(`/users/${userId}`, true);
}

async function deleteUser(userId) {
    await deleteJSON(`/users/${userId}`, true);
    return true;
}

async function makeAdmin(userId) {
    return putJSON(`/users/${userId}/make-admin`, {}, true);
}

async function removeAdmin(userId) {
    return putJSON(`/users/${userId}/remove-admin`, {}, true);
}

// =====================================================
// DASHBOARD / ANALYTICS API
// =====================================================

async function fetchAdminStats() {
    return getJSON("/admin/stats", true);
}

async function fetchAdminAnalytics() {
    return getJSON("/admin/analytics", true);
}

async function fetchRevenueReport() {
    return getJSON("/admin/revenue", true);
}

async function fetchRecentBookings() {
    return getJSON("/admin/bookings/recent", true);
}

async function fetchRecentUsers() {
    return getJSON("/admin/users/recent", true);
}

// =====================================================
// DASHBOARD RENDER HELPERS
// =====================================================

function setText(selector, value) {
    const el = document.querySelector(selector);
    if (el) el.textContent = value;
}

function setHTML(selector, value) {
    const el = document.querySelector(selector);
    if (el) el.innerHTML = value;
}

function renderCount(selector, value) {
    const el = document.querySelector(selector);
    if (el) el.textContent = Number(value || 0).toLocaleString("en-IN");
}

function renderTableEmpty(rowCount, colCount, message = "No data available") {
    return rowCount
        ? ""
        : `<tr><td colspan="${colCount}" style="text-align:center; padding: 1.5rem; color: rgba(255,255,255,0.65);">${escapeHtml(message)}</td></tr>`;
}

function buildStatusChip(status) {
    const value = String(status || "").toUpperCase();

    if (value === "CONFIRMED" || value === "PAID" || value === "ACTIVE") {
        return `<span class="table-chip chip-success">${escapeHtml(value)}</span>`;
    }

    if (value === "PENDING") {
        return `<span class="table-chip chip-warning">${escapeHtml(value)}</span>`;
    }

    if (value === "CANCELLED" || value === "DELETED" || value === "BLOCKED") {
        return `<span class="table-chip chip-danger">${escapeHtml(value)}</span>`;
    }

    return `<span class="table-chip chip-info">${escapeHtml(value || "-")}</span>`;
}

function buildActionButton(label, action, variant = "primary") {
    return `<button class="btn btn-${variant}" data-action="${escapeHtml(action)}">${escapeHtml(label)}</button>`;
}

function createEmptyState(message = "No data available") {
    return `
        <div style="padding: 1.5rem; text-align: center; opacity: 0.8;">
            ${escapeHtml(message)}
        </div>
    `;
}

// =====================================================
// AJAX HELPERS FOR TABLES / FORMS
// =====================================================

async function handleApiCall(apiFn, onSuccess, onError, loadingTarget) {
    try {
        if (loadingTarget) setLoading(loadingTarget, true);
        const result = await apiFn();
        if (typeof onSuccess === "function") onSuccess(result);
        return result;
    } catch (error) {
        const message = error?.message || "Something went wrong";
        if (typeof onError === "function") onError(message);
        else showError(message);
        throw error;
    } finally {
        if (loadingTarget) setLoading(loadingTarget, false);
    }
}

// =====================================================
// INIT LOGS
// =====================================================

console.log("🎬 Smart Movie Booking Script Loaded");

// =====================================================
// AUTO INIT
// =====================================================

document.addEventListener("DOMContentLoaded", () => {
    initAuthUI();

    const autoRequireLogin = document.body?.dataset?.requireLogin === "true";
    const autoRequireAdmin = document.body?.dataset?.requireAdmin === "true";

    if (autoRequireAdmin) {
        requireAdmin();
    } else if (autoRequireLogin) {
        requireLogin();
    }
});

// =====================================================
// OPTIONAL GLOBAL EXPORTS
// =====================================================

window.API_BASE = API_BASE;

window.getToken = getToken;
window.getRole = getRole;
window.getUserName = getUserName;
window.isLoggedIn = isLoggedIn;
window.isAdmin = isAdmin;
window.logout = logout;
window.saveSession = saveSession;
window.clearSession = clearSession;
window.getAuthHeaders = getAuthHeaders;

window.requireLogin = requireLogin;
window.requireAdmin = requireAdmin;
window.redirectBasedOnRole = redirectBasedOnRole;
window.initAuthUI = initAuthUI;

window.formatDate = formatDate;
window.formatCurrency = formatCurrency;
window.escapeHtml = escapeHtml;
window.shortText = shortText;
window.toTitleCase = toTitleCase;
window.parseRole = parseRole;
window.sleep = sleep;
window.safeJsonParse = safeJsonParse;
window.setLoading = setLoading;
window.showMessage = showMessage;
window.clearMessage = clearMessage;

window.showSuccess = showSuccess;
window.showError = showError;
window.showInfo = showInfo;

window.saveSelectedMovie = saveSelectedMovie;
window.getSelectedMovie = getSelectedMovie;
window.saveSelectedShow = saveSelectedShow;
window.getSelectedShow = getSelectedShow;
window.saveSelectedScreen = saveSelectedScreen;
window.getSelectedScreen = getSelectedScreen;
window.saveSelectedSeats = saveSelectedSeats;
window.getSelectedSeats = getSelectedSeats;
window.clearSelection = clearSelection;

window.fetchMovies = fetchMovies;
window.fetchMovieById = fetchMovieById;
window.createMovie = createMovie;
window.updateMovie = updateMovie;
window.deleteMovie = deleteMovie;

window.fetchShowsByMovie = fetchShowsByMovie;
window.fetchShowById = fetchShowById;
window.createShow = createShow;
window.updateShow = updateShow;
window.deleteShow = deleteShow;
window.fetchAllShows = fetchAllShows;

window.fetchSeatsByScreen = fetchSeatsByScreen;
window.fetchSeatsByShow = fetchSeatsByShow;
window.updateSeatStatus = updateSeatStatus;

window.createBooking = createBooking;
window.payBooking = payBooking;
window.fetchUserBookings = fetchUserBookings;
window.fetchAllBookings = fetchAllBookings;
window.cancelBooking = cancelBooking;
window.getTicket = getTicket;

window.fetchAllUsers = fetchAllUsers;
window.fetchUserById = fetchUserById;
window.deleteUser = deleteUser;
window.makeAdmin = makeAdmin;
window.removeAdmin = removeAdmin;

window.fetchAdminStats = fetchAdminStats;
window.fetchAdminAnalytics = fetchAdminAnalytics;
window.fetchRevenueReport = fetchRevenueReport;
window.fetchRecentBookings = fetchRecentBookings;
window.fetchRecentUsers = fetchRecentUsers;

window.setText = setText;
window.setHTML = setHTML;
window.renderCount = renderCount;
window.renderTableEmpty = renderTableEmpty;
window.buildStatusChip = buildStatusChip;
window.buildActionButton = buildActionButton;
window.createEmptyState = createEmptyState;
window.handleApiCall = handleApiCall;