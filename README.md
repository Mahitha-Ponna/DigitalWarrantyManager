# Digital Warranty Manager

A **Java-based Digital Warranty Manager** that helps users store and manage product warranty details digitally using MySQL. The application eliminates the need for physical warranty cards by securely maintaining warranty records, automatically calculating warranty expiry dates, and allowing users to easily track active and expired warranties.

---

## Features

* User Authentication
* Add Product Warranty Records
* View All Products
* Search Products
* Update Product Information
* Delete Product Records
* Dashboard with Warranty Statistics
* Automatic Warranty Expiry Calculation
* Active Warranty Tracking
* Expired Warranty Tracking

---

## Technologies Used

| Technology      | Purpose                 |
| --------------- | ----------------------- |
| Java            | Application Development |
| JDBC            | Database Connectivity   |
| MySQL           | Database Storage        |
| MySQL Workbench | Database Management     |
| Eclipse IDE     | Development Environment |

---

## Project Structure

```text
DigitalWarrantyManager
│
├── src
│   ├── application
│   │     └── Main.java
│   │
│   ├── dataaccess
│   │     ├── ProductDAO.java
│   │     └── UserDAO.java
│   │
│   ├── database
│   │     └── DatabaseConnection.java
│   │
│   └── models
│         ├── Product.java
│         └── User.java
│
├── SQL
│     └── warranty_manager.sql
│
├── README.md
└── .gitignore
```

---

## System Workflow

```text
        User Login
             │
             ▼
      Authentication
             │
             ▼
         Main Menu
             │
   ┌─────────┼──────────┐
   │         │          │
   ▼         ▼          ▼
Add      View/Search   Update/Delete
Product    Product         Product
             │
             ▼
         Dashboard
             │
             ▼
   Active & Expired Warranty
             │
             ▼
        MySQL Database
```

---

## Database

**Database Name:** `warranty_manager`

### users

| Column   | Description     |
| -------- | --------------- |
| user_id  | Primary Key     |
| username | User Login Name |
| password | User Password   |

### products

| Column          | Description                |
| --------------- | -------------------------- |
| product_id      | Primary Key                |
| user_id         | Foreign Key                |
| product_name    | Product Name               |
| brand           | Brand Name                 |
| category        | Product Category           |
| purchase_date   | Purchase Date              |
| warranty_months | Warranty Duration (Months) |
| expiry_date     | Warranty Expiry Date       |
| seller          | Seller Name                |
| price           | Product Price              |

---

## Core Functionalities

* User Login Authentication
* Product Warranty Management
* Create, Read, Update, and Delete (CRUD) Operations
* Automatic Warranty Expiry Date Calculation
* Dashboard Statistics
* Active and Expired Warranty Identification
* JDBC-Based Database Connectivity

---

## How to Run

### Prerequisites

* Java JDK 8 or above
* Eclipse IDE (or any Java IDE)
* MySQL Server
* MySQL Workbench

### Steps

1. Clone the repository.
2. Open the project in Eclipse IDE.
3. Import the `warranty_manager.sql` file into MySQL.
4. Update the database credentials in `DatabaseConnection.java`.
5. Run `Main.java`.
6. Log in using a registered user account.
7. Start managing product warranties.

---

## Author

**Mahitha**

**B.Tech – Computer Science Engineering**
