# 2BL23CS178-UserPreferenceSaver

## Student Details

| Field | Details |
|---------------|----------------------------------|
| Name | Varada Hakkapakki |
| USN | 2BL23CS178 |
| Branch | Computer Science & Engineering |
| Semester | VI Semester |
| Subject | Advanced Java Programming |
| Problem No. | Problem 27 |
| Problem Title | User Preference Saver |

---

## Problem Statement

This project is a User Preference Saver application developed using Java Servlets and HttpSession. The application allows users to select their preferred background colour and font size through an HTML form. After submission, the servlet stores these preferences in a session and dynamically applies them to the response page styling.

The project demonstrates session management in Java Servlets using HttpSession along with HTML form handling, request parameter processing, and dynamic HTML response generation using PrintWriter.

---

## Objectives of the Project

- To understand the working of Java Servlets
- To practice HttpSession for session management
- To handle HTML form data using Servlets
- To generate dynamic web pages using PrintWriter
- To apply user preferences dynamically using CSS styling

---

## Technologies Used

- Java (Servlets)
- HTML5
- CSS3 (Internal and Inline CSS)
- HttpSession
- Apache Tomcat 10
- Eclipse IDE Enterprise Edition
- Git & GitHub

---

## Software Requirements

- JDK 11 or above
- Apache Tomcat 10
- Eclipse IDE for Enterprise Edition
- Git
- GitHub Account
- Web Browser

---

## Features

- User-friendly HTML form
- Background colour selection
- Font size customization
- Session-based preference storage
- Dynamic page styling
- Form validation handling
- Responsive and clean UI
- Beginner-friendly implementation

---

## Project Folder Structure

```text
2BL23CS178-UserPreferenceSaver/
│
├── src/
│   └── com/
│       └── varada/
│           └── PreferenceServlet.java
│
├── WebContent/
│   ├── WEB-INF/
│   │   └── web.xml
│   │
│   └── index.html
│
├── screenshots/
│   ├── screenshot1.png
│   └── screenshot2.png
│
└── README.md
```

---

## How to Run This Project

1. Install JDK 11 or above.
2. Install Apache Tomcat 10.
3. Open Eclipse IDE Enterprise Edition.
4. Import the project as a Dynamic Web Project.
5. Configure Apache Tomcat 10 server in Eclipse.
6. Right-click the project.
7. Select:

```text
Run As → Run on Server
```

8. Choose Apache Tomcat v10.x and click Finish.
9. The application will open at:

```text
http://localhost:8080/2BL23CS178-UserPreferenceSaver/index.html
```

10. Select a background colour and font size from the dropdowns.
11. Click Save Preferences.
12. The result page will display with your selected styling applied.

---

## Servlet Concept Practiced

### HttpSession

HttpSession is used to store user-specific data across multiple HTTP requests within a single browser session. In this project, HttpSession stores the user's selected background colour and font size preferences.

**Key Methods Used:**

| Method | Description |
|--------|-------------|
| `request.getSession(true)` | Creates a new session or returns the existing one |
| `session.setAttribute(key, value)` | Stores a preference value in the session |
| `session.getAttribute(key)` | Retrieves a stored preference value from the session |

---

## File Descriptions

| File | Description |
|------|-------------|
| `index.html` | HTML form page with background colour and font size dropdowns |
| `PreferenceServlet.java` | Servlet class that handles form data, stores preferences in HttpSession, and generates a styled response page |
| `web.xml` | Deployment descriptor with servlet declaration and URL mapping |
| `README.md` | Project documentation |

---

## Screenshots

### Screenshot 1 — Preference Selection Form
![Preference Form](screenshots/screenshot1.png)

### Screenshot 2 — Preferences Saved Confirmation Page
![Preferences Saved](screenshots/screenshot2.png)

---

## URL Mapping

| Component | Value |
|-----------|-------|
| Servlet Name | PreferenceServlet |
| Servlet Class | com.varada.PreferenceServlet |
| URL Pattern | /PreferenceServlet |
| Form Action | PreferenceServlet |
| Form Method | POST |

---

## License

This project is created for academic purposes as part of the Advanced Java Programming course.
