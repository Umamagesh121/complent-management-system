// -------------------------
// Login
// -------------------------

const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        const email = document.getElementById("email").value.trim();
        const password = document.getElementById("password").value.trim();

        if (!email || !password) {
            alert("Please enter email and password.");
            return;
        }

        try {

            const response = await postRequest("/auth/login", {
                email: email,
                password: password
            });

            // Backend returns { accessToken, tokenType, userId, ... }
            if (response.accessToken) {

                setToken(response.accessToken);

                // Store user info for display
                localStorage.setItem("userId",    response.userId    || "");
                localStorage.setItem("userEmail", response.email     || email);
                localStorage.setItem("userRole",  response.role      || "");
                localStorage.setItem("userName",
                    (response.firstName || "") + " " + (response.lastName || ""));

                window.location.href = "dashboard.html";

            } else {

                alert(response.message || "Invalid credentials.");

            }

        } catch (error) {

            console.error(error);
            alert("Login failed. Please check your credentials.");

        }

    });

}

// -------------------------
// Register
// -------------------------

const registerForm = document.getElementById("registerForm");

if (registerForm) {

    registerForm.addEventListener("submit", async function (event) {

        event.preventDefault();

        const fullName = document.getElementById("fullName").value.trim();
        const email = document.getElementById("email").value.trim();
        const phone = document.getElementById("phone").value.trim();
        const department = document.getElementById("department").value;
        const password = document.getElementById("password").value;
        const confirmPassword = document.getElementById("confirmPassword").value;

        if (password !== confirmPassword) {
            alert("Passwords do not match.");
            return;
        }

        if (password.length < 8) {
            alert("Password must be at least 8 characters.");
            return;
        }

        // RegisterRequest DTO fields: name, username, email, password, departmentId, roleId
        const user = {
            name:     fullName,
            username: email.split("@")[0],   // auto-generate username from email prefix
            email:    email,
            phone:    phone,
            password: password
        };

        try {

            const response = await postRequest("/auth/register", user);

            if (response.id) {

                alert("Registration Successful! Please login.");
                window.location.href = "login.html";

            } else {

                alert(response.message || "Registration failed. Try a different email.");

            }

        } catch (error) {

            console.error(error);
            alert("Unable to register. Please try again.");

        }

    });

}

// -------------------------
// Logout
// -------------------------

function logoutUser() {

    localStorage.clear();
    window.location.href = "login.html";

}