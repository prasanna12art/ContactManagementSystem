# Contact Management System

A **simple Java application** to manage personal or professional contacts.  
This project uses **Java, JDBC, and MySQL** for persistent storage of contact information.

---

## **Features**

- Add new contacts with **name, phone, and email**  
- View all contacts  
- Search contacts by name  
- Update contact details  
- Delete contacts  
- Sort contacts **alphabetically by name**  
- Persistent storage with **MySQL database**  

---

## **Technologies Used**

- **Java** – Core programming  
- **JDBC (Java Database Connectivity)** – Connects Java application to MySQL  
- **MySQL** – Database for storing contacts  

---

## **Setup Instructions**

### 1️⃣ Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/ContactManagementSystem.git
2️⃣ Create MySQL Database
Open MySQL CLI or Workbench and run:

sql
Copy code
CREATE DATABASE contact_db;

USE contact_db;

CREATE TABLE contacts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100)
);
3️⃣ Update MySQL Credentials
In Main.java (or wherever the connection is made), make sure your database URL, username, and password are correct:

java
Copy code
Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/contact_db", "root", "root123"
);
4️⃣ Compile and Run
Make sure the MySQL Connector JAR is in your project folder:

bash
Copy code
cd src
javac -cp ".;../lib/mysql-connector-j-9.5.0.jar" *.java
java -cp ".;../lib/mysql-connector-j-9.5.0.jar" Main
Usage
Run the application in terminal.

Choose options from the menu:

Add contact

View all contacts

Search contact

Update contact

Delete contact

Sort contacts by name

Contacts are saved directly to MySQL and can be retrieved anytime.

