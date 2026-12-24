
/* =========================================================
   EDUSPHERE - FRONTEND INTERACTIONS
   ========================================================= */

document.addEventListener("DOMContentLoaded", function () {

    // 1. Close mobile sidebar when clicking outside
    document.addEventListener("click", function (event) {
        const sidebar = document.getElementById("sidebar");
        const menuButton = document.querySelector(".menu-toggle");

        if (!sidebar || window.innerWidth > 700) return;

        const clickedInsideSidebar = sidebar.contains(event.target);
        const clickedMenuButton = menuButton && menuButton.contains(event.target);

        if (!clickedInsideSidebar && !clickedMenuButton) {
            sidebar.classList.remove("sidebar-open");
        }
    });

    // 2. Auto-hide success and error alerts
    const alerts = document.querySelectorAll(
        ".alert-success, .alert-error"
    );

    alerts.forEach(function (alert) {
        window.setTimeout(function () {
            alert.style.opacity = "0";

            window.setTimeout(function () {
                alert.style.display = "none";
            }, 350);

        }, 5000);
    });

    // 3. Add current year to elements that request it
    document.querySelectorAll("[data-current-year]").forEach(function (element) {
        element.textContent = new Date().getFullYear();
    });

    // 4. Student form validation
    const studentForm = document.querySelector(
        'form[th\\:action="/students/save"]'
    );

    // Thymeleaf attributes are processed server-side, so use form action instead.
    const studentSaveForm = document.querySelector(
        'form[action$="/students/save"]'
    );

    if (studentSaveForm) {
        studentSaveForm.addEventListener("submit", function (event) {
            const name = document.getElementById("name");
            const email = document.getElementById("email");

            if (name && !name.value.trim()) {
                event.preventDefault();
                showMessage("Please enter the student's name.", "error");
                name.focus();
                return;
            }

            if (email && !isValidEmail(email.value.trim())) {
                event.preventDefault();
                showMessage("Please enter a valid email address.", "error");
                email.focus();
            }
        });
    }

    // 5. Course form validation
    const courseSaveForm = document.querySelector(
        'form[action$="/courses/save"]'
    );

    if (courseSaveForm) {
        courseSaveForm.addEventListener("submit", function (event) {
            const courseName = document.getElementById("courseName");
            const courseCode = document.getElementById("courseCode");

            if (courseName && !courseName.value.trim()) {
                event.preventDefault();
                showMessage("Please enter the course name.", "error");
                courseName.focus();
                return;
            }

            if (courseCode && !courseCode.value.trim()) {
                event.preventDefault();
                showMessage("Please enter the course code.", "error");
                courseCode.focus();
            }
        });
    }

    // 6. Result form validation
    const resultForm = document.getElementById("resultForm");

    if (resultForm) {
        resultForm.addEventListener("submit", function (event) {
            const studentId = document.getElementById("studentId");
            const subject = document.getElementById("subject");
            const marks = document.getElementById("marks");
            const totalMarks = document.getElementById("totalMarks");

            const obtained = Number(marks.value);
            const total = Number(totalMarks.value);

            if (!studentId.value) {
                event.preventDefault();
                showMessage("Please select a student.", "error");
                studentId.focus();
                return;
            }

            if (!subject.value.trim()) {
                event.preventDefault();
                showMessage("Please enter a subject.", "error");
                subject.focus();
                return;
            }

            if (
                !Number.isFinite(obtained) ||
                !Number.isFinite(total) ||
                total <= 0 ||
                obtained < 0 ||
                obtained > total
            ) {
                event.preventDefault();
                showMessage(
                    "Obtained marks must be between zero and total marks.",
                    "error"
                );
                marks.focus();
            }
        });
    }

    // 7. Prevent accidental multiple form submissions
    document.querySelectorAll(
        'form[action$="/students/save"], form[action$="/courses/save"], form[action$="/results/save"]'
    ).forEach(function (form) {
        form.addEventListener("submit", function () {
            if (!form.checkValidity()) return;

            const submitButton = form.querySelector(
                'button[type="submit"]'
            );

            if (submitButton) {
                submitButton.disabled = true;
                submitButton.style.opacity = "0.7";
                submitButton.style.cursor = "wait";
            }
        });
    });

});


/* =========================================================
   1. SIDEBAR
   ========================================================= */

function toggleSidebar() {
    const sidebar = document.getElementById("sidebar");

    if (sidebar) {
        sidebar.classList.toggle("sidebar-open");
    }
}


/* =========================================================
   2. PASSWORD VISIBILITY
   ========================================================= */

function togglePassword(inputId, button) {
    const input = document.getElementById(inputId);

    if (!input) return;

    const icon = button.querySelector("i");

    if (input.type === "password") {
        input.type = "text";

        if (icon) {
            icon.classList.remove("fa-eye");
            icon.classList.add("fa-eye-slash");
        }

        button.setAttribute("aria-label", "Hide password");

    } else {
        input.type = "password";

        if (icon) {
            icon.classList.remove("fa-eye-slash");
            icon.classList.add("fa-eye");
        }

        button.setAttribute("aria-label", "Show password");
    }
}


/* =========================================================
   3. TABLE SEARCH
   ========================================================= */

function searchTable(input, tableId) {
    const filter = input.value.toLowerCase().trim();
    const table = document.getElementById(tableId);

    if (!table) return;

    const rows = table.querySelectorAll("tbody tr");

    rows.forEach(function (row) {
        const isEmptyState = row.querySelector(".empty-state");

        if (isEmptyState) return;

        const rowText = row.textContent.toLowerCase();

        row.style.display = rowText.includes(filter) ? "" : "none";
    });
}


/* =========================================================
   4. EMAIL VALIDATION
   ========================================================= */

function isValidEmail(email) {
    const pattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return pattern.test(email);
}


/* =========================================================
   5. NOTIFICATION MESSAGE
   ========================================================= */

function showMessage(message, type) {

    const oldMessage = document.querySelector(".js-notification");

    if (oldMessage) {
        oldMessage.remove();
    }

    const notification = document.createElement("div");

    notification.className = "alert js-notification " +
        (type === "error" ? "alert-error" : "alert-success");

    notification.textContent = message;

    notification.style.position = "fixed";
    notification.style.top = "20px";
    notification.style.right = "20px";
    notification.style.zIndex = "2000";
    notification.style.maxWidth = "350px";
    notification.style.boxShadow = "0 10px 30px rgba(0,0,0,0.3)";

    document.body.appendChild(notification);

    window.setTimeout(function () {
        notification.style.opacity = "0";

        window.setTimeout(function () {
            notification.remove();
        }, 350);

    }, 3500);
}


/* =========================================================
   6. DELETE CONFIRMATION
   ========================================================= */

function confirmDelete(message) {
    return window.confirm(
        message || "Are you sure you want to delete this record?"
    );
}


/* =========================================================
   7. RESULT PERCENTAGE CALCULATION
   ========================================================= */

function calculatePercentage(marks, totalMarks) {

    marks = Number(marks);
    totalMarks = Number(totalMarks);

    if (
        !Number.isFinite(marks) ||
        !Number.isFinite(totalMarks) ||
        totalMarks <= 0 ||
        marks < 0 ||
        marks > totalMarks
    ) {
        return 0;
    }

    return (marks / totalMarks) * 100;
}


/* =========================================================
   8. GRADE CALCULATION
   ========================================================= */

function calculateGrade(percentage) {

    if (percentage >= 90) return "A+";
    if (percentage >= 80) return "A";
    if (percentage >= 70) return "B";
    if (percentage >= 60) return "C";
    if (percentage >= 40) return "D";

    return "Fail";
}


/* =========================================================
   9. RESET SEARCH
   ========================================================= */

function resetSearch(inputId, tableId) {

    const input = document.getElementById(inputId);

    if (input) {
        input.value = "";
        searchTable(input, tableId);
    }
}


/* =========================================================
   10. CLOSE SIDEBAR AFTER RESIZING TO DESKTOP
   ========================================================= */

window.addEventListener("resize", function () {

    const sidebar = document.getElementById("sidebar");

    if (sidebar && window.innerWidth > 700) {
        sidebar.classList.remove("sidebar-open");
    }

});
