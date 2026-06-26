# Comprehensive Project Manual: Job Portal System
### 🎓 A Complete Guide for Project Viva, Presentation, and Technical Explanations

Welcome to the **Job Portal System** Project Manual. This document is designed to give you a thorough, step-by-step understanding of your project’s architecture, database design, user workflows, and codebase. By reading this manual, you will be fully prepared to answer any questions your teacher or external examiner might ask during your project evaluation (viva) without any hesitation.

---

## 📌 Table of Contents
1. [Project Executive Summary](#1-project-executive-summary)
2. [Key Features & User Roles](#2-key-features--user-roles)
3. [System Architecture & Design Patterns](#3-system-architecture--design-patterns)
4. [Database Design & Schema](#4-database-design--schema)
5. [Core Business Logic: Eligibility Criteria](#5-core-business-logic-eligibility-criteria)
6. [Detailed Code Walkthrough & Flows](#6-detailed-code-walkthrough--flows)
7. [Teachers' Favorite Viva Questions (FAQs & Perfect Answers)](#7-teachers-favorite-viva-questions-faqs--perfect-answers)
8. [How to Setup and Run the Project](#8-how-to-setup-and-run-the-project)

---

## 1. Project Executive Summary

The **Job Portal System** is a desktop-based application developed in **Java** using the **Swing** framework for the User Interface and **MySQL** for the backend database. 

### What problem does it solve?
In traditional recruitment systems, job seekers apply to numerous companies without knowing if they meet the basic eligibility criteria (like minimum academic percentages), and recruiters waste hours filtering out unqualified resumes. 

This project solves that by introducing **Automated Eligibility Verification**. 
- **Job Seekers** register with their academic score (percentage).
- **Companies** register with their minimum academic cutoff (percentage).
- The system **automatically matches** them. Job seekers can only apply to companies where their score meets or exceeds the company's cutoff. Recruiters see applicants categorized instantly as *"Meets Criteria"* or *"Below Criteria"*.

---

## 2. Key Features & User Roles

The system is divided into three distinct modules based on user roles:

```mermaid
graph TD
    A[Main Screen / Welcome Portal] --> B[Job Seeker Portal]
    A --> C[Company/Recruiter Portal]
    A --> D[Admin Portal]
    
    subgraph Job Seeker
    B --> B1[Register with Academic %]
    B --> B2[Login & Edit Profile]
    B --> B3[View All Companies]
    B --> B4[Apply to Jobs if Eligible]
    B --> B5[Track Application Status]
    end
    
    subgraph Company / Recruiter
    C --> C1[Register with Cutoff %]
    C --> C2[Login & Edit Profile]
    C --> C3[View Job Applicants]
    C --> C4[Filter Seeker Eligibility]
    end
    
    subgraph Admin
    D --> D1[Secure Portal Login]
    D --> D2[Monitor All Job Seekers]
    D --> D3[Monitor All Companies]
    D --> D4[Oversee All Applications]
    end
```

### 1. Job Seeker Module
*   **Registration & Login:** Secure authentication using Email ID and Password.
*   **Profile Management:** Ability to update personal details, contact number, and academic percentage score.
*   **Company List & Real-time Eligibility Checker:** Displays all registered companies in a table with their academic cutoffs. It dynamically flags the seeker as **"Eligible"** or **"Ineligible"** for each company.
*   **One-Click Application:** Allows the seeker to apply to eligible companies. The system blocks applications if the seeker does not meet the company’s academic criteria.
*   **Duplicate Prevention:** Prevents applying to the same company multiple times.

### 2. Company/Recruiter Module
*   **Recruiter Registration & Login:** Registration with company name, email, contact, and minimum academic criteria percentage.
*   **Profile Management:** Edit cutoff criteria and contact information dynamically.
*   **Applicant Tracking Board:** Shows a table of all job seekers who have applied. The system evaluates each applicant's score against the company's cutoff and displays either **"Meets Criteria"** or **"Below Criteria"** in real time.

### 3. Administrator Module
*   **Centralized Overview:** Accesses a unified dashboard to monitor the entire system's activity.
*   **Audit Capabilities:**
    *   View all registered Job Seekers.
    *   View all registered Companies.
    *   View all job applications (`resume` entries) showing Seeker Name, Company Name, and the calculated Eligibility Status.
*   **Hardcoded Access:** Secured with standard admin credentials (`admin` / `admin`) for system integrity.

---

## 3. System Architecture & Design Patterns

The project is built using a clean, professional, and industry-standard architecture. Explain this section to your teacher to show that you didn't just write code, but designed it systematically.

```
+-------------------------------------------------------------+
|                        UI LAYER                             |
|  (com.portal.ui - MainScreen, Dashboards, Registration, etc) |
+------------------------------------+------------------------+
                                     |
                                     v
+-------------------------------------------------------------+
|                    BUSINESS LOGIC & DAO LAYER               |
|  (com.portal.dao - JobSeekerDAO, CompanyDAO, ApplicationDAO)|
+------------------------------------+------------------------+
                                     |
                                     v
+-------------------------------------------------------------+
|                  DATABASE HELPER / CONNECTOR                |
|               (com.portal.db - DBConnection)                |
+------------------------------------+------------------------+
                                     |
                                     v
+-------------------------------------------------------------+
|                      DATA STORE LAYER                       |
|                 (MySQL - job_portal_system)                 |
+-------------------------------------------------------------+
```

### Key Software Engineering Principles Used:

1.  **MVC (Model-View-Controller) Pattern:**
    *   **Model (`com.portal.model`):** Plain Old Java Objects (POJOs) like `JobSeeker.java`, `Company.java`, and `Application.java` hold data.
    *   **View (`com.portal.ui`):** Java Swing JFrames handle the visual interface.
    *   **Controller / Data Access Object (DAO) (`com.portal.dao`):** DAOs act as controllers that load data from the database and pass it to the Swing UI.
2.  **DAO (Data Access Object) Pattern:**
    *   Decouples business logic from database operations. If you change the database from MySQL to Oracle or MongoDB, you only need to change the DAO files. The Swing UI files remain completely untouched.
3.  **Singleton-style Connection Helper (`DBConnection`):**
    *   Centralizes connection details (URL, Username, Password).
    *   Implements **Self-Initializing Database** pattern—it automatically creates the database schema and tables on its first run so the user doesn't have to import a `.sql` file manually!
4.  **Resource Safety (Try-With-Resources):**
    *   Avoids memory leaks and unclosed database connections by utilizing Java's `try-with-resources` statement, which automatically closes `Connection`, `PreparedStatement`, and `ResultSet` objects.

---

## 4. Database Design & Schema

The system uses a relational database structure designed to maintain high data integrity.

*   **Database Name:** `job_portal_system`
*   **Driver:** MySQL Connector/J (`com.mysql.cj.jdbc.Driver`)

### Entity-Relationship (ER) Schema Breakdown

#### 1. `jobseeker` Table
Stores details of students/job seekers.
*   `email_id` (VARCHAR(100)) — **PRIMARY KEY** (Unique identifier for each job seeker)
*   `name` (VARCHAR(100)) — NOT NULL
*   `password` (VARCHAR(100)) — NOT NULL
*   `contact_no` (VARCHAR(20))
*   `percentage` (INT) — Academic percentage of the job seeker (used for matching)

#### 2. `company` Table
Stores details of recruiters/employers.
*   `email_id` (VARCHAR(100)) — **PRIMARY KEY** (Unique identifier for each company)
*   `name` (VARCHAR(100)) — NOT NULL
*   `password` (VARCHAR(100)) — NOT NULL
*   `contact_no` (VARCHAR(20))
*   `percentage` (INT) — The minimum cutoff percentage criteria set by the company

#### 3. `resume` Table (Job Applications)
A junction table representing the **many-to-many relationship** between `jobseeker` and `company` (a job seeker can apply to multiple companies, and a company can receive applications from multiple job seekers).
*   `company_email_id` (VARCHAR(100)) — **FOREIGN KEY** referencing `company(email_id)`
*   `jobseeker_email_id` (VARCHAR(100)) — **FOREIGN KEY** referencing `jobseeker(email_id)`
*   **Composite Primary Key:** `(company_email_id, jobseeker_email_id)` (Ensures a job seeker can apply to a specific company only once).
*   **Referential Integrity (ON DELETE CASCADE):** If a company or a job seeker is deleted from the system, all corresponding applications are automatically deleted by the database engine, avoiding "orphan records".

---

## 5. Core Business Logic: Eligibility Criteria

This is the intellectual core of the project. Explain this logic step-by-step to show how the system automates matching:

### The Mathematical Model:
$$\text{Eligibility Status} = \begin{cases} 
\text{Eligible / Meets Criteria}, & \text{if } \text{Seeker Percentage} \ge \text{Company Cutoff Percentage} \\
\text{Ineligible / Below Criteria}, & \text{if } \text{Seeker Percentage} < \text{Company Cutoff Percentage} 
\end{cases}$$

### Code Implementations of this Logic:

*   **Job Seeker Dashboard (`JobSeekerDashboard.java`):**
    ```java
    boolean isEligible = seeker.getPercentage() >= c.getMinPercentage();
    ```
    If `isEligible` is false and the user clicks "Apply Selected Job", the system blocks the application and displays a warning dialog: *"You do not meet the academic criteria for this company."*
    
*   **Company Dashboard (`CompanyDashboard.java`):**
    ```java
    boolean meetsCriteria = js.getPercentage() >= company.getMinPercentage();
    ```
    This dynamically updates the applicant board to show whether each applicant meets the cutoff criteria.

*   **Admin Dashboard (`AdminDashboard.java`):**
    The Admin sees a global view of all applications. For each application, it retrieves the job seeker and company details and performs the same calculation, displaying **"Eligible"** or **"Ineligible"** dynamically.

---

## 6. Detailed Code Walkthrough & Flows

### Scenario: A Job Seeker Applies for a Job
Here is exactly what happens behind the scenes when a job seeker clicks "Apply":

```
[UI: JobSeekerDashboard]
       │
       ▼ (Validates row selection)
       │
       ▼ (Checks if Seeker Percentage >= Company Criteria)
       ├─► [NO] ──► Shows Alert: "Ineligible" & blocks transaction.
       └─► [YES] ──► Checks if already applied.
                     ├─► [YES] ──► Shows Alert: "Already Applied" & blocks.
                     └─► [NO] ──► Calls ApplicationDAO.applyForJob()
                                        │
                                        ▼
                                [ApplicationDAO]
                                        │
                                        ▼ (Acquires connection from DBConnection)
                                        │
                                        ▼ (Executes SQL Insert)
                                "INSERT INTO resume VALUES (?, ?)"
                                        │
                                        ▼
                               [MySQL Database]
```

1.  **Selection & Click:** The job seeker selects a company in `tblCompanies` and clicks the **Apply Selected Job** button.
2.  **UI-Level Validation:** 
    *   The system checks if a row is selected.
    *   It checks the `Eligibility` column value. If it is `"Ineligible"`, it stops and displays a message.
    *   It checks the `Status` column value. If it is `"Applied"`, it stops and displays a message.
3.  **DAO Invocation:** The UI calls `applicationDAO.applyForJob(companyEmail, seekerEmail)`.
4.  **Database Connection:** `ApplicationDAO` requests a connection using `DBConnection.getConnection()`.
5.  **SQL Execution:** A `PreparedStatement` runs:
    `INSERT INTO resume (company_email_id, jobseeker_email_id) VALUES (?, ?)`
6.  **Refresh:** The UI calls `refreshTable()`, which queries `companyDAO.getAllCompanies()` and `applicationDAO.getAppliedCompaniesForSeeker()` to refresh the table with the new "Applied" status.

---

## 7. Teachers' Favorite Viva Questions (FAQs & Perfect Answers)

Be prepared to answer these questions during your viva. Reading these answers will make you look like a seasoned developer!

### Q1: Why did you use the DAO (Data Access Object) pattern instead of writing SQL queries directly inside the JFrames (UI)?
*   **Perfect Answer:** 
    > *"Sir/Ma'am, writing SQL queries directly in the UI creates tightly coupled code, which is a bad design practice. By using the DAO pattern, we decouple the presentation layer (Swing JFrames) from the data access layer (SQL queries). If we decide to switch our database from MySQL to PostgreSQL or Oracle in the future, we only need to modify our DAO classes. The UI classes will remain completely untouched. This follows the Single Responsibility Principle of software engineering."*

### Q2: How does the application connect to the database, and how do you handle resource cleanup?
*   **Perfect Answer:** 
    > *"We use JDBC (Java Database Connectivity) with the MySQL Connector/J driver. Connection parameters are centralized in `DBConnection.java`. To prevent database connection leaks, we use Java's **Try-With-Resources** statement. It automatically closes statements, result sets, and connection objects when the block finishes executing, even if SQL exceptions occur."*

### Q3: What happens if a company is deleted from the database? Will the applications in the `resume` table become invalid?
*   **Perfect Answer:** 
    > *"No, sir/ma'am. We have designed the database with strong referential integrity. In the `resume` table, both `company_email_id` and `jobseeker_email_id` are foreign keys configured with `ON DELETE CASCADE`. If a company or a job seeker is deleted, the database engine automatically deletes all corresponding applications in the `resume` table instantly. This prevents orphan records and ensures data integrity."*

### Q4: How does your database get created? Do I need to run a SQL script manually in phpMyAdmin before running your app?
*   **Perfect Answer:** 
    > *"No, you do not need to import any SQL file manually. I have implemented a **self-initializing database pattern** in `DBConnection.java`. When the application starts and requests a database connection, `DBConnection.getConnection()` checks if the database `job_portal_system` exists. If not, it executes a `CREATE DATABASE IF NOT EXISTS` statement, followed by `CREATE TABLE IF NOT EXISTS` statements for `jobseeker`, `company`, and `resume`. This makes the application completely plug-and-play."*

### Q5: How is the "Eligibility" calculated? Is it stored in the database?
*   **Perfect Answer:** 
    > *"No, Eligibility is a **computed property** and is not stored in the database to avoid redundancy. Storing it would violate database normalization because eligibility depends directly on the job seeker's percentage and the company's minimum percentage cutoff, both of which can be updated at any time. Instead, the application calculates eligibility dynamically in the Java layer during runtime using the logic `seeker.percentage >= company.minPercentage` whenever a table is loaded."*

### Q6: If two companies have the same email address, what happens?
*   **Perfect Answer:** 
    > *"The system will reject it. The `email_id` field is set as the **Primary Key** in both the `jobseeker` and `company` tables. The database engine enforces uniqueness, preventing any duplicate email registrations. In Java, this triggers an `SQLException` which is caught, displaying an error message to the user."*

### Q7: What GUI layout manager did you use for the UI screens?
*   **Perfect Answer:** 
    > *"The user interface was built using NetBeans GUI Builder, which uses **GroupLayout** (also known as Free Design). It programmatically handles components' resizing and alignment, ensuring that the interface remains clean and responsive on different screen resolutions."*

---

## 8. How to Setup and Run the Project

Follow these simple steps to deploy or run the project:

### Prerequisites:
1.  **Java JDK 8 or higher** installed.
2.  **MySQL Server** running locally (e.g., via XAMPP, WAMP, or standalone MySQL Installer).
3.  Ensure MySQL username is `root` and password is `root` (or update these constants in [DBConnection.java](file:///d:/CODING/Java%20Internship/src/Projects/JobPortal/src/com/portal/db/DBConnection.java#L12-L13)).

### Execution Steps:
1.  Start your MySQL service (e.g., open XAMPP Control Panel and click "Start" next to MySQL).
2.  Open the project in **NetBeans IDE** or any Java-supporting IDE.
3.  Add the MySQL JDBC Driver (`mysql-connector-j-xxx.jar`) to your project's libraries/classpath.
4.  Right-click on [MainScreen.java](file:///d:/CODING/Java%20Internship/src/Projects/JobPortal/src/com/portal/ui/MainScreen.java) and select **Run File**.
5.  On the first run, look at your IDE output console. You will see:
    `Database tables initialized.`
    This confirms the database has been successfully created and configured automatically!

---
*Developed with ❤️ as part of the Java Internship Program.*
