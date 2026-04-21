# GroceryMS — Grocery Management System
### Java Spring Boot + MySQL + HTML/CSS/JS
**College Project | v1.0.0**

---

## Project Structure

```
GroceryManagementSystem/
├── database/
│   └── schema.sql                  ← Run this first in MySQL
├── frontend/
│   └── index.html                  ← Open in any browser (works standalone)
├── src/main/java/com/grocery/
│   ├── GroceryManagementApplication.java   ← Main entry point
│   ├── config/
│   │   └── CorsConfig.java
│   ├── controller/
│   │   ├── GroceryItemController.java
│   │   ├── BillingController.java
│   │   └── MetaController.java
│   ├── model/
│   │   ├── GroceryItem.java
│   │   ├── Category.java
│   │   ├── Supplier.java
│   │   ├── Bill.java
│   │   └── BillItem.java
│   ├── repository/
│   │   ├── GroceryItemRepository.java
│   │   ├── CategoryRepository.java
│   │   ├── SupplierRepository.java
│   │   └── BillRepository.java
│   └── service/
│       ├── GroceryItemService.java
│       └── BillingService.java
├── src/main/resources/
│   └── application.properties      ← Set your MySQL password here
└── pom.xml                         ← Maven dependencies
```

---

## Tech Stack

| Layer      | Technology              |
|------------|-------------------------|
| Backend    | Java 17, Spring Boot 3  |
| Database   | MySQL 8.0               |
| ORM        | Spring Data JPA/Hibernate |
| Build Tool | Apache Maven 3.9        |
| Frontend   | HTML5, CSS3, JavaScript |

---

## Setup Instructions

### Step 1 — Install Required Software
- **Java JDK 17+** → https://adoptium.net
- **MySQL 8.0** → https://dev.mysql.com/downloads/installer  (choose 556MB installer)
- **Maven 3.9** → https://maven.apache.org/download.cgi  (choose Binary zip archive)
- **VS Code** → https://code.visualstudio.com

### Step 2 — Install VS Code Extensions
Search and install these in VS Code (Ctrl+Shift+X):
1. `Extension Pack for Java` by Microsoft
2. `Spring Boot Extension Pack` by VMware
3. `MySQL` by cweijan
4. `Live Server` by Ritwick Dey

### Step 3 — Set Up MySQL Database
1. Open MySQL Workbench (installed with MySQL)
2. Connect with your root password
3. Open `database/schema.sql`
4. Click the lightning bolt ⚡ button to run it
5. You should see `grocery_db` created with tables and sample data

### Step 4 — Configure the Application
Open `src/main/resources/application.properties` and change:
```
spring.datasource.password=your_password_here
```
Replace `your_password_here` with your actual MySQL root password.

### Step 5 — Run the Backend
Open VS Code terminal (`Ctrl+``) and run:
```bash
mvn spring-boot:run
```
Wait for:
```
✅ GroceryMS Backend started at http://localhost:8080
```

### Step 6 — Open the Frontend
- Right-click `frontend/index.html` in VS Code Explorer
- Click **"Open with Live Server"**
- Browser opens at `http://127.0.0.1:5500/frontend/index.html`

---

## REST API Endpoints

| Method | URL                              | Description              |
|--------|----------------------------------|--------------------------|
| GET    | /api/items                       | Get all items            |
| GET    | /api/items/{id}                  | Get item by ID           |
| POST   | /api/items                       | Add new item             |
| PUT    | /api/items/{id}                  | Update item              |
| DELETE | /api/items/{id}                  | Delete item              |
| GET    | /api/items/search?q=milk         | Search items             |
| GET    | /api/items/category/Dairy        | Filter by category       |
| GET    | /api/items/alerts/low-stock      | Get low stock items      |
| GET    | /api/items/alerts/out-of-stock   | Get out of stock items   |
| GET    | /api/items/alerts/expiring?days=7| Get expiring items       |
| PATCH  | /api/items/{id}/stock            | Adjust stock quantity    |
| GET    | /api/items/summary               | Get stock summary stats  |
| GET    | /api/bills                       | Get all bills            |
| POST   | /api/bills                       | Create a new bill        |
| GET    | /api/categories                  | Get all categories       |
| GET    | /api/suppliers                   | Get all suppliers        |

---

## Frontend Features

- Dark themed dashboard UI
- Inventory grid view and list view
- Add / Edit / Delete items
- Search and category filter
- Low stock and out-of-stock alerts with badge counter
- Quick billing with automatic stock deduction
- Item images (auto emoji icons by category)
- Toast notifications on every action
- Works standalone (no backend needed for demo)

---

## Notes for Presentation

- The `frontend/index.html` works on **any computer** — just open it in a browser
- To show full backend integration, run `mvn spring-boot:run` on the presentation PC
- MySQL must be running before starting the backend
- Default port: `8080` (backend), `5500` (frontend via Live Server)
