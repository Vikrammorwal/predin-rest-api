// ============================================================
// api.js — Central API layer for Predin frontend
// All calls to the Spring Boot REST backend go through here
// ============================================================

const BASE = 'http://localhost:8080/api';

// ---- Token helpers ----
const getToken  = () => localStorage.getItem('token');
const getRole   = () => localStorage.getItem('role');
const getUserId = () => localStorage.getItem('userId');
const getName   = () => localStorage.getItem('fullName');

function authHeaders() {
    return { 'Content-Type': 'application/json', 'Authorization': 'Bearer ' + getToken() };
}

async function request(method, url, body = null, auth = true) {
    const opts = {
        method,
        headers: auth ? authHeaders() : { 'Content-Type': 'application/json' }
    };
    if (body) opts.body = JSON.stringify(body);
    const res = await fetch(BASE + url, opts);
    const data = await res.json();
    if (!data.success) throw new Error(data.message || 'Request failed');
    return data.data;
}

// ---- Auth ----
const Auth = {
    async register(payload) {
        const data = await request('POST', '/auth/register', payload, false);
        _saveAuth(data);
        return data;
    },
    async login(payload) {
        const data = await request('POST', '/auth/login', payload, false);
        _saveAuth(data);
        return data;
    },
    logout() {
        ['token','role','userId','fullName','email'].forEach(k => localStorage.removeItem(k));
        window.location.href = '/login.html';
    },
    isLoggedIn() { return !!getToken(); },
    requireCustomer() {
        if (!getToken() || getRole() !== 'CUSTOMER') window.location.href = '/login.html';
    },
    requireOwner() {
        if (!getToken() || getRole() !== 'OWNER') window.location.href = '/login.html';
    }
};

function _saveAuth(data) {
    localStorage.setItem('token',    data.token);
    localStorage.setItem('role',     data.role);
    localStorage.setItem('userId',   data.userId);
    localStorage.setItem('fullName', data.fullName);
    localStorage.setItem('email',    data.email);
}

// ---- Restaurants ----
const Restaurants = {
    getAll: (search) => request('GET', '/restaurants' + (search ? '?search=' + encodeURIComponent(search) : '')),
    getById: (id)    => request('GET', '/restaurants/' + id),
    create: (body)   => request('POST', '/owner/restaurants', body),
    update: (id, b)  => request('PUT',  '/owner/restaurants/' + id, b),
    mine:   ()       => request('GET',  '/owner/restaurants'),
};

// ---- Tables ----
const Tables = {
    getAll:       (restId)       => request('GET', '/restaurants/' + restId + '/tables'),
    getAvailable: (restId, date) => request('GET', '/restaurants/' + restId + '/tables/available?date=' + date),
    add:          (restId, body) => request('POST', '/owner/restaurants/' + restId + '/tables', body),
    setStatus:    (tableId, s)   => request('PATCH', '/owner/tables/' + tableId + '/status?status=' + s),
};

// ---- Menu ----
const Menu = {
    getPublic: (restId)       => request('GET', '/restaurants/' + restId + '/menu'),
    getFull:   (restId)       => request('GET', '/owner/restaurants/' + restId + '/menu'),
    add:       (restId, body) => request('POST', '/owner/restaurants/' + restId + '/menu', body),
    update:    (id, body)     => request('PUT',  '/owner/menu/' + id, body),
    delete:    (id)           => request('DELETE', '/owner/menu/' + id),
};

// ---- Bookings ----
const Bookings = {
    create:         (body)           => request('POST',   '/customer/bookings', body),
    mine:           ()               => request('GET',    '/customer/bookings'),
    getById:        (id)             => request('GET',    '/customer/bookings/' + id),
    cancel:         (id)             => request('DELETE', '/customer/bookings/' + id + '/cancel'),
    forRestaurant:  (restId)         => request('GET',    '/owner/restaurants/' + restId + '/bookings'),
    pending:        (restId)         => request('GET',    '/owner/restaurants/' + restId + '/bookings/pending'),
    updateStatus:   (id, status)     => request('PATCH',  '/owner/bookings/' + id + '/status', { status }),
};

// ---- Dashboard ----
const Dashboard = {
    get: (restId) => request('GET', '/owner/restaurants/' + restId + '/dashboard'),
};
