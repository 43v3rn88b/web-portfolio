Dynamic Web Portfolio (Spring MVC & Thymeleaf)
----------------------------------------------

This project is a server-side rendered web application. It serves as a live demonstration of my ability to build full-stack Java applications using the **Model-View-Controller (MVC)** architecture.

### 🚀 Overview

Unlike a static HTML site, this **Web Portfolio** is a dynamic Spring Boot application. It utilizes a backend service layer to manage project data, a controller layer to handle navigation logic, and a templating engine to render a responsive, data-driven user interface.

### 🛠️ Key Features

*   **Model-View-Controller Architecture:** Demonstrated clean separation of concerns. The **Controller** manages the flow, the **Model** carries data (Projects/Skills), and **Thymeleaf** handles the presentation.
    
*   **Dynamic Project Gallery:** Instead of hardcoding HTML, project details are stored in a backend service and injected into the view dynamically, allowing for easy updates and scalability.
    
*   **Form Processing & Validation:** Features a "Contact Me" module that uses **Spring Validation (JSR-303)** to ensure user input is correctly formatted before processing.
    
*   **Fragment-Based Templating:** Used **Thymeleaf Fragments** to create reusable UI components (Navbar), significantly reducing code duplication across different pages.
    

### 🏗️ Tech Stack

*   **Backend:** Java 17, Spring Boot 3.x, Spring MVC
    
*   **Frontend:** Thymeleaf, Bootstrap 5, CSS3
    
*   **Build Tool:** Maven
    

### 🚦 How to Run

1.  Clone the repository: 
    ```bash
    git clone https://github.com/43v3rn88b/web-portfolio.git
    ```
2.  Navigate to the directory:
    ```bash
    cd web-portfolio
    ```
3.  Run the application:
    ```bash
    ./mvnw spring-boot:run
    ```
4.  Open your browser to:
    ```bash
    http://localhost:8080
    ```
    

### 🛣️ Production Roadmap

To transform this portfolio into a production-grade CMS (Content Management System), the following features are planned:

*   **Spring Security Integration:** Adding an /admin dashboard protected by **OAuth2/JWT** to allow for adding or editing projects directly through the browser.
    
*   **Database Persistence:** Migrating from an in-memory list to **Spring Data JPA** with a PostgreSQL database to store project descriptions and user messages.
    
*   **File Uploads:** Implementing a multi-part file handler to allow for uploading project screenshots and resumes directly to an **Amazon S3** bucket.
    
*   **Email Service:** Integrating **Spring Mail** to automatically send a notification email whenever a visitor submits the "Contact" form.
    
*   **Global Exception Handling:** Implement custom error pages (404, 500) to ensure a professional user experience even when a resource is not found.
