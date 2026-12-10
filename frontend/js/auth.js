
/* =================================================
   CAMPUSCARE - AUTHENTICATION MODULE
   Login + Student Registration
================================================= */


/* =================================================
   1. COMMON UTILITY FUNCTIONS
================================================= */

// Display error or success messages

function showMessage(element, message, type) {

    if (!element) return;

    element.textContent = message;

    element.className = "form-message " + type;

}


// Clear messages

function clearMessage(element) {

    if (!element) return;

    element.textContent = "";

    element.className = "form-message";

}


// Validate email format

function validateEmail(email) {

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    return emailPattern.test(email);

}


// Validate password

function validatePassword(password) {

    return (
        password.length >= 8 &&
        password.length <= 72 &&
        /[a-zA-Z]/.test(password) &&
        /\d/.test(password)
    );

}


// Toggle password visibility

function setupPasswordToggle(buttonId, inputId) {

    const button = document.getElementById(buttonId);

    const input = document.getElementById(inputId);

    if (!button || !input) return;

    button.addEventListener("click", function () {

        const isHidden = input.type === "password";

        input.type = isHidden ? "text" : "password";

        button.textContent = isHidden ? "Hide" : "Show";

        button.setAttribute(
            "aria-label",
            isHidden ? "Hide password" : "Show password"
        );

        button.setAttribute(
            "aria-pressed",
            String(isHidden)
        );

    });

}


// Clear validation messages while typing

function setupMessageClear(form, messageElement) {

    if (!form) return;

    form.querySelectorAll("input, select").forEach(function (field) {

        field.addEventListener("input", function () {

            field.removeAttribute("aria-invalid");

            clearMessage(messageElement);

        });

        field.addEventListener("change", function () {

            field.removeAttribute("aria-invalid");

            clearMessage(messageElement);

        });

    });

}


// Button loading state

function setButtonLoading(button, loading, loadingText, originalHTML) {

    if (!button) return;

    button.disabled = loading;

    button.innerHTML = loading
        ? loadingText
        : originalHTML;

}


/* =================================================
   2. LOGIN PAGE FUNCTIONALITY
================================================= */

function initializeLogin() {

    const loginForm = document.getElementById("loginForm");

    if (!loginForm) return;

    const emailInput = document.getElementById("email");

    const passwordInput = document.getElementById("password");

    const loginButton = loginForm.querySelector(".auth-submit");

    const loginMessage = document.getElementById("loginMessage");


    // Password visibility

    setupPasswordToggle("togglePassword", "password");


    // Clear old messages

    setupMessageClear(loginForm, loginMessage);


    // Login form submission

    loginForm.addEventListener("submit", function (event) {

        event.preventDefault();

        clearMessage(loginMessage);


        const email = emailInput.value.trim();

        const password = passwordInput.value;


        // Email required

        if (!email) {

            showMessage(
                loginMessage,
                "Please enter your college email address.",
                "error"
            );

            emailInput.setAttribute("aria-invalid", "true");

            emailInput.focus();

            return;

        }


        // Email format

        if (!validateEmail(email)) {

            showMessage(
                loginMessage,
                "Please enter a valid email address.",
                "error"
            );

            emailInput.setAttribute("aria-invalid", "true");

            emailInput.focus();

            return;

        }


        // Password required

        if (!password.trim()) {

            showMessage(
                loginMessage,
                "Please enter your password.",
                "error"
            );

            passwordInput.setAttribute("aria-invalid", "true");

            passwordInput.focus();

            return;

        }


        // Loading state

        const originalHTML = loginButton.innerHTML;

        setButtonLoading(
            loginButton,
            true,
            "Checking...",
            originalHTML
        );


        // Temporary frontend demonstration

        setTimeout(function () {

            setButtonLoading(
                loginButton,
                false,
                "",
                originalHTML
            );

            showMessage(
                loginMessage,
                "Frontend validation successful! Backend authentication is not connected yet.",
                "success"
            );

        }, 700);

    });

}


/* =================================================
   3. REGISTRATION PAGE FUNCTIONALITY
================================================= */

function initializeRegistration() {

    const registerForm = document.getElementById("registerForm");

    if (!registerForm) return;


    // Get form elements

    const fullName = document.getElementById("fullName");

    const email = document.getElementById("registerEmail");

    const college = document.getElementById("college");

    const department = document.getElementById("department");

    const studentId = document.getElementById("studentId");

    const password = document.getElementById("registerPassword");

    const confirmPassword = document.getElementById("confirmPassword");

    const terms = document.getElementById("terms");

    const registerButton = document.getElementById("registerButton");

    const registerMessage = document.getElementById("registerMessage");


    // Both password visibility buttons

    setupPasswordToggle(
        "togglePassword",
        "registerPassword"
    );

    setupPasswordToggle(
        "toggleConfirmPassword",
        "confirmPassword"
    );


    // Clear messages on input

    setupMessageClear(registerForm, registerMessage);


    // Registration form submission

    registerForm.addEventListener("submit", function (event) {

        event.preventDefault();

        clearMessage(registerMessage);


        // Get values

        const nameValue = fullName.value.trim();

        const emailValue = email.value.trim();

        const collegeValue = college.value;

        const departmentValue = department.value.trim();

        const studentIdValue = studentId.value.trim();

        const passwordValue = password.value;

        const confirmPasswordValue = confirmPassword.value;


        // 1. Full name validation

        if (nameValue.length < 2) {

            showMessage(
                registerMessage,
                "Please enter your full name.",
                "error"
            );

            fullName.setAttribute("aria-invalid", "true");

            fullName.focus();

            return;

        }


        // 2. Email validation

        if (!emailValue) {

            showMessage(
                registerMessage,
                "Please enter your college email address.",
                "error"
            );

            email.focus();

            return;

        }


        if (!validateEmail(emailValue)) {

            showMessage(
                registerMessage,
                "Please enter a valid email address.",
                "error"
            );

            email.setAttribute("aria-invalid", "true");

            email.focus();

            return;

        }


        // 3. College validation

        if (!collegeValue) {

            showMessage(
                registerMessage,
                "Please select your college.",
                "error"
            );

            college.focus();

            return;

        }


        // 4. Department validation

        if (!departmentValue) {

            showMessage(
                registerMessage,
                "Please enter your department.",
                "error"
            );

            department.focus();

            return;

        }


        // 5. Student ID validation

        if (!studentIdValue) {

            showMessage(
                registerMessage,
                "Please enter your student ID or roll number.",
                "error"
            );

            studentId.focus();

            return;

        }


        // 6. Password validation

        if (!validatePassword(passwordValue)) {

            showMessage(
                registerMessage,
                "Password must contain 8-72 characters, including at least one letter and one number.",
                "error"
            );

            password.setAttribute("aria-invalid", "true");

            password.focus();

            return;

        }


        // 7. Confirm password validation

        if (!confirmPasswordValue) {

            showMessage(
                registerMessage,
                "Please confirm your password.",
                "error"
            );

            confirmPassword.focus();

            return;

        }


        if (passwordValue !== confirmPasswordValue) {

            showMessage(
                registerMessage,
                "Passwords do not match. Please try again.",
                "error"
            );

            confirmPassword.setAttribute("aria-invalid", "true");

            confirmPassword.focus();

            return;

        }


        // 8. Terms and conditions

        if (!terms.checked) {

            showMessage(
                registerMessage,
                "Please accept the Terms & Conditions.",
                "error"
            );

            terms.focus();

            return;

        }


        // All frontend validations passed

        const originalHTML = registerButton.innerHTML;

        setButtonLoading(
            registerButton,
            true,
            "Processing...",
            originalHTML
        );


        // Temporary frontend demonstration

        setTimeout(function () {

            setButtonLoading(
                registerButton,
                false,
                "",
                originalHTML
            );

            showMessage(
                registerMessage,
                "All validations passed! Backend registration and email verification are not connected yet.",
                "success"
            );

        }, 700);

    });

}


/* =================================================
   4. INITIALIZE AUTHENTICATION MODULE
================================================= */

// Initialize login if login form exists

initializeLogin();


// Initialize registration if registration form exists

initializeRegistration();


/* =================================================
   5. APPLICATION STATUS
================================================= */

console.log(
    "CampusCare Authentication Module Loaded Successfully!"
);

/* =================================================
   6. EMAIL VERIFICATION FUNCTIONALITY
================================================= */

function initializeEmailVerification() {

    const verifyForm = document.getElementById("verifyEmailForm");

    if (!verifyForm) return;

    const otpInput = document.getElementById("verificationCode");

    const verifyButton = document.getElementById("verifyButton");

    const resendButton = document.getElementById("resendCodeButton");

    const verifyMessage = document.getElementById("verifyMessage");


    // Allow only numeric OTP

    otpInput.addEventListener("input", function () {

        otpInput.value = otpInput.value
            .replace(/\D/g, "")
            .slice(0, 6);

        otpInput.removeAttribute("aria-invalid");

        clearMessage(verifyMessage);

    });


    // Verify OTP form

    verifyForm.addEventListener("submit", function (event) {

        event.preventDefault();

        clearMessage(verifyMessage);

        const otp = otpInput.value.trim();


        // Empty OTP validation

        if (!otp) {

            showMessage(
                verifyMessage,
                "Please enter your verification code.",
                "error"
            );

            otpInput.focus();

            return;

        }


        // Six digit validation

        if (!/^\d{6}$/.test(otp)) {

            showMessage(
                verifyMessage,
                "Please enter a valid 6-digit verification code.",
                "error"
            );

            otpInput.setAttribute("aria-invalid", "true");

            otpInput.focus();

            return;

        }


        // Loading state

        const originalHTML = verifyButton.innerHTML;

        setButtonLoading(
            verifyButton,
            true,
            "Verifying...",
            originalHTML
        );


        // Temporary frontend demonstration

        setTimeout(function () {

            setButtonLoading(
                verifyButton,
                false,
                "",
                originalHTML
            );

            showMessage(
                verifyMessage,
                "OTP format is valid! Actual email verification requires backend connection.",
                "success"
            );

        }, 700);

    });


    // Resend OTP button

    resendButton.addEventListener("click", function () {

        clearMessage(verifyMessage);

        resendButton.disabled = true;

        let remainingTime = 30;

        resendButton.textContent =
            `Resend in ${remainingTime}s`;


        showMessage(
            verifyMessage,
            "Resend functionality will be available after backend integration.",
            "success"
        );


        const countdown = setInterval(function () {

            remainingTime--;

            if (remainingTime > 0) {

                resendButton.textContent =
                    `Resend in ${remainingTime}s`;

            } else {

                clearInterval(countdown);

                resendButton.disabled = false;

                resendButton.textContent = "Resend Code";

            }

        }, 1000);

    });

}


/* =================================================
   7. INITIALIZE EMAIL VERIFICATION
================================================= */

initializeEmailVerification();


console.log(
    "CampusCare Email Verification Module Loaded Successfully!"
);

/* ==========================================
   CAMPUSCARE - FORGOT PASSWORD
========================================== */

function initializeForgotPassword() {

    const form = document.getElementById("forgotPasswordForm");
    const emailInput = document.getElementById("recoveryEmail");
    const message = document.getElementById("forgotPasswordMessage");
    const button = document.getElementById("recoveryButton");

    // Stop if this page does not contain the form
    if (!form || !emailInput || !message || !button) {
        return;
    }

    // Display message
    function displayMessage(text, type) {

        message.textContent = text;
        message.className = "form-message " + type;
    }

    // Clear message
    function clearMessage() {

        message.textContent = "";
        message.className = "form-message";
    }

    // Validate email format
    function isValidEmail(email) {

        const emailPattern =
            /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        return emailPattern.test(email);
    }

    // Clear message when user edits email
    emailInput.addEventListener("input", clearMessage);

    // Form submission
    form.addEventListener("submit", function(event) {

        event.preventDefault();

        const email = emailInput.value.trim();

        // Empty email validation
        if (email === "") {

            displayMessage(
                "Please enter your college email address.",
                "error"
            );

            emailInput.focus();
            return;
        }

        // Email format validation
        if (!isValidEmail(email)) {

            displayMessage(
                "Please enter a valid email address.",
                "error"
            );

            emailInput.focus();
            return;
        }

        // Frontend validation successful
        displayMessage(
            "Email format is valid! Password reset requests will work after backend integration.",
            "success"
        );

    });

}

// Initialize Forgot Password Page
initializeForgotPassword();

/* ==========================================
   CAMPUSCARE - RESET PASSWORD
========================================== */

function initializeResetPassword() {

    const form = document.getElementById("resetPasswordForm");

    const newPassword = document.getElementById("newPassword");

    const confirmPassword = document.getElementById("confirmPassword");

    const strengthBar = document.getElementById("strengthBar");

    const strengthText = document.getElementById("strengthText");

    const message = document.getElementById("resetPasswordMessage");

    const resetButton = document.getElementById("resetPasswordButton");


    // Check whether reset password page exists
    if (
        !form ||
        !newPassword ||
        !confirmPassword ||
        !strengthBar ||
        !strengthText ||
        !message ||
        !resetButton
    ) {
        return;
    }


    // Display message
    function showMessage(text, type) {

        message.textContent = text;
        message.className = "form-message " + type;
    }


    // Clear message
    function clearMessage() {

        message.textContent = "";
        message.className = "form-message";
    }


    // Password strength calculation
    function checkPasswordStrength(password) {

        strengthBar.className = "strength-bar";

        if (password.length === 0) {

            strengthText.textContent = "Password strength";
            return;
        }

        let score = 0;

        if (password.length >= 8) {
            score++;
        }

        if (/[A-Za-z]/.test(password) && /\d/.test(password)) {
            score++;
        }

        if (
            /[A-Z]/.test(password) &&
            /[a-z]/.test(password) &&
            /[^A-Za-z0-9]/.test(password)
        ) {
            score++;
        }


        // Weak password
        if (score === 1) {

            strengthBar.classList.add("weak");
            strengthText.textContent = "Weak Password";
        }

        // Medium password
        else if (score === 2) {

            strengthBar.classList.add("medium");
            strengthText.textContent = "Medium Password";
        }

        // Strong password
        else if (score === 3) {

            strengthBar.classList.add("strong");
            strengthText.textContent = "Strong Password";
        }
    }


    // Password input event
    newPassword.addEventListener("input", function() {

        checkPasswordStrength(newPassword.value);

        clearMessage();
    });


    // Confirm password input event
    confirmPassword.addEventListener("input", clearMessage);


    // Show / Hide Password
    const toggleButtons = form.querySelectorAll(".toggle-password");

    toggleButtons.forEach(function(button) {

        button.addEventListener("click", function() {

            const targetId = button.getAttribute("data-target");

            const passwordInput = document.getElementById(targetId);

            if (!passwordInput) {
                return;
            }

            if (passwordInput.type === "password") {

                passwordInput.type = "text";
                button.textContent = "Hide";

            } else {

                passwordInput.type = "password";
                button.textContent = "Show";
            }

        });

    });


    // Form submission
    form.addEventListener("submit", function(event) {

        event.preventDefault();

        const password = newPassword.value;
        const confirm = confirmPassword.value;


        // Empty field validation
        if (password === "" || confirm === "") {

            showMessage(
                "Please fill in both password fields.",
                "error"
            );

            return;
        }


        // Password length validation
        if (password.length < 8 || password.length > 72) {

            showMessage(
                "Password must contain between 8 and 72 characters.",
                "error"
            );

            newPassword.focus();
            return;
        }


        // Letter and number validation
        if (!/[A-Za-z]/.test(password) || !/\d/.test(password)) {

            showMessage(
                "Password must contain at least one letter and one number.",
                "error"
            );

            newPassword.focus();
            return;
        }


        // Confirm password validation
        if (password !== confirm) {

            showMessage(
                "Passwords do not match. Please try again.",
                "error"
            );

            confirmPassword.focus();
            return;
        }


        // Frontend validation successful
        showMessage(
            "Password validation successful! Actual password reset requires backend integration.",
            "success"
        );

    });

}


// Initialize Reset Password Page
initializeResetPassword();
