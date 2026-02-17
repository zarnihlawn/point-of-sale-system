# LavenderPOS

**All-in-One Point of Sale System for Every Business—Whether Large or Small—Even for Non-Profit Usage.**

LavenderPOS is a comprehensive business management system developed as a COS 209 Final Project. It consists of a Java Swing desktop application for day-to-day operations, a React web portal for downloads and information, and a MySQL database backend that stores all business data.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Database Setup](#database-setup)
- [Running the Application](#running-the-application)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)

---

## Overview

LavenderPOS is a multi-component system designed to help businesses manage:

- **Organizations** — Create and manage organizations with invite links and member roles  
- **Products** — Product catalog with categories, inventory, and images  
- **Customers & Contacts** — Customer and contact management  
- **Inventory** — Track inventory across organizations  
- **Calendar & Tasks** — Planning, events, and todo lists  
- **Tracks** — Process tracking with start/end dates  
- **Reports** — Submit and manage reports  

The system supports multiple user accounts, organization membership, and role-based access (owner vs. member).

---

## Project Structure

```
.
├── lavenderpos_gui/          # Java Swing desktop application
│   ├── src/lavenderpos_gui/
│   │   ├── JFrame/           # UI frames (Login, Main, CRUD dialogs)
│   │   ├── Component/        # Reusable components
│   │   ├── Config/           # user.json, organization.json
│   │   ├── Assets/           # Icons and images
│   │   ├── Jar/              # JAR dependencies
│   │   ├── Lavenderpos_gui.java    # Main entry point
│   │   ├── DatabaseLogic.java      # All database operations
│   │   └── ...
│   ├── build/                # Compiled classes
│   ├── dist/                 # lavenderpos_gui.jar (runnable)
│   └── nbproject/            # NetBeans project config
│
├── lavenderpos_web/          # React web application (landing page)
│   ├── public/
│   │   └── executables/      # lavenderpos_gui.zip for download
│   ├── src/
│   │   ├── components/       # NavigationBar, FooterBar
│   │   ├── pages/            # Home page
│   │   └── static/           # logo.png, icon_full.jpeg, platform icons
│   └── package.json
│
├── lavenderpos.sql           # MySQL database schema + seed data
└── README.md
```

---

## Features

### lavenderpos_gui (Desktop Application)

| Feature | Description |
|---------|-------------|
| **Authentication** | Login, signup, stay signed in, lock on inactivity |
| **Profile** | Account settings, profile image, email/password update |
| **Organizations** | Create, join (invite link), leave, switch organizations |
| **Organization Members** | View members, remove members (owner only) |
| **Products** | Create, update, delete products with image, category, inventory |
| **Categories** | CRUD for product categories |
| **Inventory** | CRUD for inventory locations |
| **Customers** | CRUD for customer records |
| **Contacts** | CRUD for contact records |
| **Todos** | Create, update, delete task items with status |
| **Calendar** | Create, update, delete calendar events |
| **Tracks** | Create, update, delete process tracks with start/end dates |
| **Reports** | Submit reports (title, description) |
| **Settings** | Theme, lock behavior, stay signed in |
| **Custom Tables** | Owner can create custom tables for organization data |

### lavenderpos_web (Web Portal)

- Landing page with branding and tagline  
- Platform-specific downloads (Windows, Linux, macOS) for the desktop app  
- Responsive design with Tailwind CSS  
- Navigation bar and footer  

### lavenderpos.sql (Database)

- MySQL/MariaDB database schema  
- 13 tables with foreign key relationships  
- Sample seed data for development and testing  

---

## Prerequisites

### For lavenderpos_gui

- **Java 8** (or higher)
- **MySQL Server** (e.g., XAMPP, WAMP, MariaDB)
- JARs included in project:
  - MySQL Connector/J 8.0.11
  - JSON (org.json)
  - JCalendar 1.4
  - JGoodies Looks 2.4.1
  - rs2xml

### For lavenderpos_web

- **Node.js** 16+ and **npm**

### For Database

- **MySQL 5.7+** or **MariaDB 10.4+**

---

## Installation

### 1. Clone or extract the project

```bash
cd "Zarni Hlawn (1630) HDIT Class D [ COS 209 Final Project ]"
```

### 2. lavenderpos_gui (Desktop)

**Option A — Run from built JAR (recommended)**

```bash
cd lavenderpos_gui/dist
java -jar lavenderpos_gui.jar
```

**Option B — Build with NetBeans**

1. Open `lavenderpos_gui` as a NetBeans project.  
2. Build the project (F11).  
3. Run (F6).

**Option C — Build from command line**

```bash
cd lavenderpos_gui
javac -cp "src/lavenderpos_gui/Jar/*" -d build/classes src/lavenderpos_gui/**/*.java
# Then package into JAR using your preferred build tool
```

### 3. lavenderpos_web (Web)

```bash
cd lavenderpos_web
npm install
npm start
```

App runs at [http://localhost:3000](http://localhost:3000).

Build for production:

```bash
npm run build
```

---

## Database Setup

1. **Start MySQL/MariaDB**

2. **Create database and import schema**

```bash
mysql -u root -p < lavenderpos.sql
```

Or use phpMyAdmin:

1. Create a database named `lavenderpos`.  
2. Import `lavenderpos.sql`.

3. **Configure the GUI connection**

The GUI connects to:

- **Host:** `localhost:3306`  
- **Database:** `lavenderpos`  
- **User:** `root`  
- **Password:** `` (empty)

To change these, edit `lavenderpos_gui/src/lavenderpos_gui/DatabaseLogic.java`:

```java
private final String URL = "jdbc:mysql://localhost:3306/lavenderpos?useSSL=false";
private final String USERNAME = "root";
private final String PASSWORD = "";
```

---

## Running the Application

1. Ensure MySQL is running and `lavenderpos` database exists.  
2. Import `lavenderpos.sql` if not already done.  
3. Run the GUI:
   ```bash
   java -jar lavenderpos_gui/dist/lavenderpos_gui.jar
   ```
4. Or run the web app:
   ```bash
   cd lavenderpos_web && npm start
   ```

---

## Architecture

### Database Schema

| Table | Purpose |
|-------|---------|
| `account` | User accounts (email, password, theme, lock, stay signed in) |
| `account_profile` | Profile images (BLOB) per account |
| `organization` | Organizations (name, invite link, owner) |
| `organization_member` | Links accounts to organizations |
| `category` | Product categories per organization |
| `inventory` | Inventory locations per organization |
| `product` | Products (name, description, quantity, price, category, inventory) |
| `customer` | Customer records per organization |
| `contact` | Contact records per organization |
| `todo` | Todo items per account and organization |
| `calendar` | Calendar events per organization |
| `track` | Process tracks with start/end dates per organization |
| `report` | Reports (title, description) |

Relationships:

- Organizations have one owner (account) and many members.  
- Products belong to categories and inventory.  
- Customers, contacts, products, categories, inventory, calendar, track, and todo are scoped by `organization_id`.  

### lavenderpos_gui Architecture

- **Lavenderpos_gui.java** — Main entry, checks config and opens Login or MainFrame.  
- **DatabaseLogic.java** — All JDBC queries and business logic.  
- **MainFrame.java** — Main window with tabs (Profile, Account, Organization, Settings).  
- **LoginFrame.java** — Login/signup.  
- **JFrame/CRUD/** — Dialogs for create/update/delete.  
- **Config/user.json** — Current user and stay-signed-in state.  
- **Config/organization.json** — Current organization context.  

### lavenderpos_web Architecture

- **React** — Single-page app.  
- **React Router** — Routing (currently Home page).  
- **Tailwind CSS** — Styling.  
- **Home.js** — Landing and download links.  
- **NavigationBar.js**, **FooterBar.js** — Layout components.  

---

## Technologies Used

| Component | Technologies |
|-----------|--------------|
| Desktop GUI | Java 8, Java Swing, NetBeans |
| Web | React 18, React Router 5, Tailwind CSS |
| Database | MySQL / MariaDB |
| Desktop Dependencies | MySQL Connector/J, org.json, JCalendar, JGoodies Looks, rs2xml |
| Web Dependencies | create-react-app, web-vitals |

---

## Configuration Files

### user.json (lavenderpos_gui/Config/)

Stores current user session:

```json
{
  "uId": "1",
  "uEmail": "user@example.com",
  "uTheme": "1",
  "uLock": "0",
  "uStay": "0",
  "uPassword": "****"
}
```

### organization.json (lavenderpos_gui/Config/)

Stores current organization:

```json
{
  "owId": "1",
  "oLink": "org/invite-code",
  "oId": "1",
  "oName": "Organization Name"
}
```

---

## Distribution

To distribute the desktop app:

1. Zip the `lavenderpos_gui/dist` folder (including the `lib` folder).  
2. Place `lavenderpos_gui.zip` in `lavenderpos_web/public/executables/` for web downloads.  
3. Users download and run:

   ```bash
   java -jar lavenderpos_gui.jar
   ```

---

## Author

**Zarni Hlawn** — COS 209 Final Project — HDIT Class D (1630)

---

## License

This project is for educational use as part of COS 209 coursework.
