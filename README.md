<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-17.0.6-0095D5?style=for-the-badge&logo=java&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-3.9+-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/CSS3-Styled-1572B6?style=for-the-badge&logo=css3&logoColor=white" />
  <img src="https://img.shields.io/badge/License-MIT-green?style=for-the-badge" />
</p>

<h1 align="center">🏦 YourBank — Banking Management System</h1>

<p align="center">
  <em>A premium, production-quality desktop banking application built with <strong>Java</strong> and <strong>JavaFX</strong>,<br>
  showcasing advanced Object-Oriented Programming principles with a stunning Dark Navy UI.</em>
</p>

<p align="center">
  <a href="#-features">Features</a> •
  <a href="#%EF%B8%8F-tech-stack">Tech Stack</a> •
  <a href="#-oop-concepts">OOP Concepts</a> •
  <a href="#-quick-start">Quick Start</a> •
  <a href="#-project-structure">Structure</a>
</p>

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| 🎨 **Animated Dashboard** | A sleek control center with toast notifications, gradient cards, hover animations, and full dark-mode optimization |
| 📊 **Dynamic Charts** | Real-time **LineChart** for balance history and **PieChart** for account type distribution |
| 🏧 **4 Account Types** | `SavingsAccount` · `CurrentAccount` · `FixedDepositAccount` · `LoanAccount` — each with unique interest logic |
| 🔍 **Live Search** | Instant text-filtering across all accounts by ID or type |
| 📄 **CSV Export** | One-click export of the entire account portfolio to a `.csv` spreadsheet |
| 💰 **Transaction Simulation** | Randomized deposit injection demonstrating polymorphic method dispatch |
| 💾 **File-Based Persistence** | Data survives restarts via `ObjectOutputStream`, `BufferedWriter`, and `PrintWriter` |

---

## 🛠️ Tech Stack

```
┌──────────────────────────────────────────────────────────────┐
│  Language        │  Java 17+ (JDK)                          │
│  GUI Framework   │  JavaFX 17.0.6 (Controls, Charts, CSS)   │
│  Build Tool      │  Apache Maven (with embedded wrapper)     │
│  Styling         │  Vanilla CSS3 — Dark Navy Theme (#0f172a) │
│  Persistence     │  Native Java I/O (no external database)   │
│  Architecture    │  MVC-inspired  (models / services / ui)   │
└──────────────────────────────────────────────────────────────┘
```

---

## 🧬 OOP Concepts

This project is designed as a deep demonstration of core Object-Oriented Programming principles:

### 🔵 Classes & Objects
> Distinct entities — `Customer`, `Account`, `Transaction`, `Bank` — each encapsulate attributes and behaviors mirroring real-world banking operations.

### 🟢 Inheritance
> `Account` is an **abstract superclass**. Four specialized subclasses extend it:
> ```
> Account (abstract)
>   ├── SavingsAccount        → 4% interest gain
>   ├── CurrentAccount        → 1.5% maintenance fee
>   ├── FixedDepositAccount   → 6% fixed return
>   └── LoanAccount           → 8% interest penalty
> ```

### 🟣 Polymorphism
> - **Method Overriding** — `calculateInterest()` executes unique logic per account type
> - **Method Overloading** — `deposit(amount)` vs `deposit(amount, chequeNumber)` and multiple `search()` signatures

### 🟠 Abstraction
> The abstract `Account` class defines a contract (`calculateInterest()`) that every subclass must implement — hiding complex logic behind a clean interface.

### 🔴 Encapsulation
> Private fields with public getters/setters protect data integrity across all model classes.

### 📁 File Handling
> Three-layer persistence without any database:
> - `BufferedWriter` → `transactions.log`
> - `ObjectOutputStream` → `customers.dat`
> - `PrintWriter` → `report.csv` and `accounts.txt`

---

## 🚀 Quick Start

### Prerequisites
- **Java 17** or higher installed and available on `PATH`
- No Maven installation needed — the embedded Maven Wrapper handles everything

### Option 1: Double-Click (Windows)
```
Just double-click  →  run.bat
```
> The batch file handles compilation, dependency resolution, and launch automatically.

### Option 2: Terminal
```bash
# Clone the repository
git clone https://github.com/Akriti-bhardwaj/banking-management-system.git
cd banking-management-system

# Build and run using the Maven wrapper
.\mvnw.cmd clean compile javafx:run
```

> 💡 **First run** will download Maven and JavaFX dependencies automatically — this is a one-time process.

---

## 📁 Project Structure

```
banking-management-system/
│
├── 📄 run.bat                             # One-click Windows launcher
├── 📄 pom.xml                             # Maven build configuration
├── 📄 ProjectReport.md                    # Detailed academic project report
│
├── 📂 .mvn/                               # Embedded Maven Wrapper
│   └── wrapper/
│       ├── maven-wrapper.jar
│       └── maven-wrapper.properties
│
├── 📂 src/main/
│   ├── 📂 java/com/bank/
│   │   ├── 🚀 Launcher.java              # JavaFX module bypass entry point
│   │   ├── 🏁 Main.java                  # Application bootstrap & sample data
│   │   │
│   │   ├── 📂 models/                    # ── Data Layer ──
│   │   │   ├── Account.java              # Abstract superclass (inheritance root)
│   │   │   ├── SavingsAccount.java       # 4% interest, min balance rules
│   │   │   ├── CurrentAccount.java       # 1.5% maintenance fee logic
│   │   │   ├── FixedDepositAccount.java  # 6% locked interest
│   │   │   ├── LoanAccount.java          # 8% debt interest
│   │   │   ├── Customer.java             # Serializable customer entity
│   │   │   └── Transaction.java          # Immutable transaction record
│   │   │
│   │   ├── 📂 services/                  # ── Business Logic ──
│   │   │   └── Bank.java                 # Core operations, search, file I/O
│   │   │
│   │   └── 📂 ui/                        # ── Presentation Layer ──
│   │       └── Dashboard.java            # Full JavaFX dashboard with charts
│   │
│   └── 📂 resources/
│       └── 🎨 styles.css                 # Dark Navy CSS theme
│
├── 📄 mvnw / mvnw.cmd                    # Maven wrapper scripts
└── 📄 .gitignore
```

---

## 🎨 UI Theme

The application features a meticulously crafted **Dark Navy** aesthetic:

| Element | Color | Hex |
|---------|-------|-----|
| 🌑 Background | Dark Navy | `#0f172a` |
| 📋 Sidebar | Slate | `#1e293b` |
| 🔵 Primary Accent | Sky Blue | `#38bdf8` |
| 🟢 Savings Cards | Emerald | `#10b981` |
| 🔴 Loan Cards | Red | `#ef4444` |
| 🟡 FD / Gold Cards | Amber | `#f59e0b` |
| 🔷 Current Cards | Blue | `#3b82f6` |

---

## 📋 Sample Data

The application auto-generates sample data on startup for demonstration:
- **4 Customers** with unique UUIDs
- **4 Account Types** with opening balances
- **Transaction history** with logged entries
- **Chart visualizations** populated in real-time

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

<p align="center">
  <strong>Built with ❤️ using Java & JavaFX</strong><br>
  <sub>A comprehensive demonstration of Object-Oriented Programming in action</sub>
</p>
