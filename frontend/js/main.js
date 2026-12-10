
/* ==========================================
   CAMPUSCARE - MAIN JAVASCRIPT
========================================== */


/* ==========================================
   1. MOBILE NAVIGATION
========================================== */

const menuToggle = document.getElementById("menuToggle");

const navMenu = document.getElementById("navMenu");


if (menuToggle && navMenu) {

    // Open and close mobile menu

    menuToggle.addEventListener("click", function () {

        const isOpen = navMenu.classList.toggle("show");

        menuToggle.setAttribute("aria-expanded", isOpen);

        menuToggle.setAttribute(
            "aria-label",
            isOpen ? "Close navigation menu" : "Open navigation menu"
        );

    });


    // Close menu when a navigation link is clicked

    const navLinks = navMenu.querySelectorAll("a");

    navLinks.forEach(function (link) {

        link.addEventListener("click", function () {

            navMenu.classList.remove("show");

            menuToggle.setAttribute("aria-expanded", "false");

            menuToggle.setAttribute(
                "aria-label",
                "Open navigation menu"
            );

        });

    });


    // Close menu when clicking outside

    document.addEventListener("click", function (event) {

        const clickedInsideMenu = navMenu.contains(event.target);

        const clickedToggle = menuToggle.contains(event.target);

        if (!clickedInsideMenu && !clickedToggle) {

            navMenu.classList.remove("show");

            menuToggle.setAttribute("aria-expanded", "false");

            menuToggle.setAttribute(
                "aria-label",
                "Open navigation menu"
            );

        }

    });


    // Close menu when screen becomes desktop size

    window.addEventListener("resize", function () {

        if (window.innerWidth > 768) {

            navMenu.classList.remove("show");

            menuToggle.setAttribute("aria-expanded", "false");

        }

    });

}


/* ==========================================
   2. ACTIVE NAVIGATION LINKS
========================================== */

const navigationLinks = document.querySelectorAll(".nav-link");

navigationLinks.forEach(function (link) {

    link.addEventListener("click", function () {

        navigationLinks.forEach(function (item) {

            item.classList.remove("active");

        });

        link.classList.add("active");

    });

});


/* ==========================================
   3. AUTOMATIC COPYRIGHT YEAR
========================================== */

const currentYear = document.getElementById("currentYear");

if (currentYear) {

    currentYear.textContent = new Date().getFullYear();

}


/* ==========================================
   4. CONSOLE MESSAGE
========================================== */

console.log("CampusCare Landing Page Loaded Successfully!");
