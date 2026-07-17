// ----------------------------
// Load Complaints
// ----------------------------

document.addEventListener("DOMContentLoaded", () => {

    if (document.getElementById("complaintsTable")) {

        loadComplaints();

    }

});

// ----------------------------
// Show Complaint Form
// ----------------------------

function showComplaintForm() {

    const form = document.getElementById("complaintForm");

    if (form.style.display === "none") {

        form.style.display = "block";

    } else {

        form.style.display = "none";

    }

}

// ----------------------------
// Load All Complaints
// ----------------------------

async function loadComplaints() {

    try {

        const complaints =
            await getRequest("/complaints");

        const table =
            document.getElementById("complaintsTable");

        table.innerHTML = "";

        complaints.forEach(complaint => {

            table.innerHTML += `

                <tr>

                    <td>${complaint.id}</td>

                    <td>${complaint.title}</td>

                    <td>${complaint.status}</td>

                    <td>${complaint.priority}</td>

                    <td>${complaint.category}</td>

                    <td>

                        <button
                            onclick="viewComplaint(${complaint.id})">

                            View

                        </button>

                        <button
                            onclick="deleteComplaint(${complaint.id})">

                            Delete

                        </button>

                    </td>

                </tr>

            `;

        });

    } catch (error) {

        console.error(error);

        alert("Unable to load complaints.");

    }

}

// ----------------------------
// Submit Complaint
// ----------------------------

const complaintForm =
    document.getElementById("newComplaintForm");

if (complaintForm) {

    complaintForm.addEventListener("submit",

        async function (event) {

            event.preventDefault();

            const complaint = {

                title:
                    document.getElementById("title").value,

                description:
                    document.getElementById("description").value,

                category:
                    document.getElementById("category").value,

                priority:
                    document.getElementById("priority").value

            };

            try {

                await postRequest(
                    "/complaints",
                    complaint
                );

                alert("Complaint Submitted Successfully.");

                complaintForm.reset();

                loadComplaints();

                showComplaintForm();

            } catch (error) {

                console.error(error);

                alert("Unable to submit complaint.");

            }

        });

}

// ----------------------------
// Search & Filter
// ----------------------------

async function filterComplaints() {

    const keyword =
        document.getElementById("searchInput").value;

    const status =
        document.getElementById("statusFilter").value;

    const priority =
        document.getElementById("priorityFilter").value;

    try {

        const complaints =
            await getRequest(
                `/complaints/search?keyword=${keyword}&status=${status}&priority=${priority}`
            );

        const table =
            document.getElementById("complaintsTable");

        table.innerHTML = "";

        complaints.forEach(complaint => {

            table.innerHTML += `

                <tr>

                    <td>${complaint.id}</td>

                    <td>${complaint.title}</td>

                    <td>${complaint.status}</td>

                    <td>${complaint.priority}</td>

                    <td>${complaint.category}</td>

                    <td>

                        <button
                            onclick="viewComplaint(${complaint.id})">

                            View

                        </button>

                    </td>

                </tr>

            `;

        });

    } catch (error) {

        console.error(error);

    }

}

// ----------------------------
// View Complaint
// ----------------------------

function viewComplaint(id) {

    window.location.href =
        "complaint-details.html?id=" + id;

}

// ----------------------------
// Delete Complaint
// ----------------------------

async function deleteComplaint(id) {

    if (!confirm("Delete this complaint?")) {

        return;

    }

    try {

        await deleteRequest("/complaints/" + id);

        alert("Complaint Deleted.");

        loadComplaints();

    } catch (error) {

        console.error(error);

        alert("Unable to delete complaint.");

    }

}