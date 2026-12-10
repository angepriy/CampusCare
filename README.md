# CampusCare – Campus Issue Reporting System(Ongoing)

**CampusCare** is a multi-college campus management platform designed to make campus issue reporting and management more organized.

\<em>🚧 Project Status: In Development\</em>

## Tech Stack

- **Backend:** Java 21, Spring Boot, Spring Data JPA, Hibernate
- **Database:** MySQL
- **Security:** Spring Security, BCrypt
- **Frontend:** HTML, CSS, JavaScript
- **Tools:** Maven, IntelliJ IDEA, VS Code, Git

## Key Features

- College registration and management.
- Department-wise management for multiple colleges.
- Student registration with college email domain validation.
- REST APIs for college and department operations.
- DTO-based architecture and global exception handling.
- Initial authentication and registration UI pages.

## Project Structure

```text
CampusCare/
├── backend/
│   └── campuscare-backend/
│       ├── src/
│       └── pom.xml
├── frontend/
│   ├── assets/
│   ├── css/
│   ├── js/
│   └── pages/
├── .gitignore
└── README.md
```

## Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/angepriy/CampusCare.git
cd CampusCare
```

**2. Create the MySQL database**

```sql
CREATE DATABASE campuscare_db;
```

**3. Configure database credentials**

Set your local database username and password in the backend's `application.properties`. Never commit credentials to GitHub.

**4. Run the backend**

```powershell
cd backend/campuscare-backend
.\mvnw.cmd spring-boot:run
```

**5. Run the frontend**

Open the `frontend` folder in VS Code and launch the landing page using Live Server.

## Upcoming Features

- Complete authentication and authorization.
- Email verification.
- Staff and admin dashboards.
- Campus issue reporting and tracking.
- Department-wise staff assignment.
- Issue reopening and approval workflow.
- Frontend-backend integration.

## Author

**Angel**

GitHub: [@angepriy](https://github.com/angepriy)

---

*CampusCare – Making Campus Problem Reporting More Organized.*
