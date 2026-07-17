const API_BASE_URL = "http://localhost:8080/api";

function getToken() {
    return localStorage.getItem("token");
}

function setToken(token) {
    localStorage.setItem("token", token);
}

function removeToken() {
    localStorage.removeItem("token");
}

function getHeaders() {

    const headers = {
        "Content-Type": "application/json"
    };

    const token = getToken();

    if (token) {
        headers["Authorization"] = "Bearer " + token;
    }

    return headers;
}

async function getRequest(endpoint) {

    const response = await fetch(API_BASE_URL + endpoint, {
        method: "GET",
        headers: getHeaders()
    });

    return response.json();
}

async function postRequest(endpoint, data) {

    const response = await fetch(API_BASE_URL + endpoint, {
        method: "POST",
        headers: getHeaders(),
        body: JSON.stringify(data)
    });

    return response.json();
}

async function putRequest(endpoint, data) {

    const response = await fetch(API_BASE_URL + endpoint, {
        method: "PUT",
        headers: getHeaders(),
        body: JSON.stringify(data)
    });

    return response.json();
}

async function patchRequest(endpoint, data) {

    const response = await fetch(API_BASE_URL + endpoint, {
        method: "PATCH",
        headers: getHeaders(),
        body: JSON.stringify(data)
    });

    return response.json();
}

async function deleteRequest(endpoint) {

    const response = await fetch(API_BASE_URL + endpoint, {
        method: "DELETE",
        headers: getHeaders()
    });

    return response;
}

function logout() {

    removeToken();

    window.location.href = "login.html";
}