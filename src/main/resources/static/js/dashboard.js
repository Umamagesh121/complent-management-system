// ----------------------------
// Check Authentication
// ----------------------------

document.addEventListener("DOMContentLoaded", function () {

    const token = getToken();

    if (!token) {
        alert("Please login first.");
        window.location.href = "login.html";
        return;
    }

    loadUserProfile();
    loadDashboardStatistics();
    loadRecentComplaints();

});

// ----------------------------
// Load Logged-in User
// ----------------------------

async function loadUserProfile() {

    try {

        // Try backend profile endpoint first
        const user = await getRequest("/users/profile");

        const name = (user.firstName || "") + " " + (user.lastName || "");
        document.getElementById("userName").innerText =
            "Welcome, " + (name.trim() || user.email || "User");

    } catch (error) {

        // Fall back to localStorage
        const stored = localStorage.getItem("userName");
        if (stored && stored.trim()) {
            document.getElementById("userName").innerText = "Welcome, " + stored.trim();
        }

        console.error(error);

    }

}

// ----------------------------
// Dashboard Statistics
// ----------------------------

async function loadDashboardStatistics() {

    try {

        // Use the admin dashboard endpoint for stats
        const stats = await getRequest("/admin/dashboard");

        document.getElementById("totalComplaints").innerText =
            stats.totalComplaints || 0;

        document.getElementById("openComplaints").innerText =
            stats.openComplaints || 0;

        document.getElementById("progressComplaints").innerText =
            stats.inProgressComplaints || 0;

        document.getElementById("resolvedComplaints").innerText =
            stats.resolvedComplaints || 0;

    } catch (error) {

        console.error("Stats error:", error);

    }

}

// ----------------------------
// Recent Complaints
// ----------------------------

async function loadRecentComplaints() {

    try {

        // /api/complaints returns all; take the first few for "recent"
        const complaints = await getRequest("/complaints");

        const table = document.getElementById("complaintTable");

        table.innerHTML = "";

        const recent = Array.isArray(complaints) ? complaints.slice(0, 5) : [];

        recent.forEach(function (complaint) {

            table.innerHTML += `
                <tr>
                    <td>${complaint.id}</td>
                    <td>${complaint.title}</td>
                    <td>${complaint.status}</td>
                    <td>${complaint.priority}</td>
                </tr>
            `;

        });

    } catch (error) {

        console.error("Recent complaints error:", error);

    }

}