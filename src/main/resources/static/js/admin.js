// ----------------------------
// Admin Dashboard Initialization
// ----------------------------

document.addEventListener("DOMContentLoaded", () => {

    const token = getToken();

    if (!token) {

        alert("Please login first.");

        window.location.href = "login.html";

        return;

    }

    loadAdminDashboard();

    loadUsers();

    loadComplaints();

    loadReports();

});

// ----------------------------
// Load Dashboard Statistics
// ----------------------------

async function loadAdminDashboard() {

    try {

        const dashboard = await getRequest("/admin/dashboard");

        document.getElementById("totalUsers").innerText =
            dashboard.totalUsers || 0;

        document.getElementById("totalComplaints").innerText =
            dashboard.totalComplaints || 0;

        document.getElementById("openComplaints").innerText =
            dashboard.openComplaints || 0;

        document.getElementById("resolvedComplaints").innerText =
            dashboard.resolvedComplaints || 0;

    } catch (error) {

        console.error(error);

    }

}

// ----------------------------
// Load Users
// ----------------------------

async function loadUsers() {

    try {

        const users = await getRequest("/admin/users");

        const table =
            document.getElementById("usersTable");

        table.innerHTML = "";

        users.forEach(user => {

            table.innerHTML += `

                <tr>

                    <td>${user.id}</td>

                    <td>${user.fullName}</td>

                    <td>${user.email}</td>

                    <td>${user.department}</td>

                    <td>${user.role}</td>

                </tr>

            `;

        });

    } catch (error) {

        console.error(error);

    }

}

// ----------------------------
// Load Complaints
// ----------------------------

async function loadComplaints() {

    try {

        const complaints =
            await getRequest("/admin/complaints");

        const table =
            document.getElementById("adminComplaintsTable");

        table.innerHTML = "";

        complaints.forEach(complaint => {

            table.innerHTML += `

                <tr>

                    <td>${complaint.id}</td>

                    <td>${complaint.title}</td>

                    <td>${complaint.status}</td>

                    <td>${complaint.priority}</td>

                    <td>${complaint.assignedTo || "-"}</td>

                </tr>

            `;

        });

    } catch (error) {

        console.error(error);

    }

}

// ----------------------------
// Load Reports
// ----------------------------

async function loadReports() {

    try {

        const department =
            await getRequest("/admin/reports/department");

        const category =
            await getRequest("/admin/reports/category");

        const status =
            await getRequest("/admin/reports/status");

        const report =
            document.getElementById("reportContainer");

        report.innerHTML = `

            <h3>Department Report</h3>

            <pre>${JSON.stringify(department, null, 2)}</pre>

            <h3>Category Report</h3>

            <pre>${JSON.stringify(category, null, 2)}</pre>

            <h3>Status Report</h3>

            <pre>${JSON.stringify(status, null, 2)}</pre>

        `;

    } catch (error) {

        console.error(error);

    }

}