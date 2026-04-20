# Project Report
## YourBank - Banking Management System

---

### Student Details
**Name:** ___________________________  
**Roll Number:** ____________________  
**Course/Section:** _________________  
**Professor/Guide:** ________________  
**Date of Submission:** _____________

---

### 1. Introduction & Objective of the Project

The transition to digital infrastructures is an ongoing revolution within the finance sector. As the population grows ever more reliant on responsive and secure technological solutions, banks are mandated to adopt seamless, user-friendly, and powerful internal systems to orchestrate sensitive operations. 

The **YourBank - Banking Management System** is an advanced, visually stunning desktop software natively engineered to mirror the fundamental mechanisms of a real-world banking institute. The principle objective of this project is to construct a fully functional and resilient ecosystem utilizing object-oriented methodologies to manage diverse customer portfolios, orchestrate multi-faceted financial transactions, and catalog immutable records persistently onto a local dataset.

By merging backend complexities with a premium, sleek *Dark Navy UI*, the project aims to demonstrate an end-to-end fluency over modern software engineering practices. From inheritance trees simulating discrete account properties, polymorphism routing sophisticated behaviors dynamically, and automated file-handling structures maintaining local data persistence—the Banking Management System is built to serve as a robust, production-quality academic testament to Java-driven Object-Oriented Software Design.

---

### 2. Technologies Used

To establish a resilient, responsive, and cross-platform desktop architecture, the following technological stacks were selectively integrated into the project:

- **Java (JDK 17+)**: The foundational backend programming language. Java was intentionally utilized for its rigorous static typing, superior architectural capabilities, memory management, and immaculate Object-Oriented abstractions.
- **JavaFX**: A modern GUI framework designated to replace Swing. JavaFX allowed the instantiation of high-performance components (like dynamic PieCharts and LineCharts), Node-based graphs, and fully customizable stylistic elements using cascading stylesheets without needing cumbersome FXML dependencies.
- **Apache Maven**: The overarching project management and comprehension tool. Maven orchestrates our dependencies (pulling the JavaFX controls gracefully), compiles the application smoothly bypassing complex classpath issues, and governs our custom `Launcher.java` build plugins.
- **Vanilla CSS3**: Leveraged within the JavaFX context to curate the breathtaking *#0f172a* Dark Navy aesthetic. Responsive scaling, hover-transitions, gradient shadows, and colorful alert toasts were meticulously drafted through centralized CSS classes.
- **Native Java I/O (File Handling)**: Eschewing heavyweight databases to maintain a lightweight, portable form factor, the system directly utilizes Java's native java.io framework. Data is persisted robustly using stream wrappers like `BufferedWriter`, `ObjectOutputStream`, and `PrintWriter`.

---

### 3. Object-Oriented Programming (OOP) Concepts Used

The architecture of the Banking Management System is deeply intertwined with core OOP principles. These design paradigms ensure the codebase is scalable, maintainable, and logically grouped.

#### 3.1. Classes & Objects
The fundamental pillars of the application. The system represents distinct entities as Java classes (`Customer`, `Transaction`, `Bank`, and `Account`), encapsulating attributes and behaviors directly indicative of their real-world counterparts. 
An object is an instance of a class. The `Bank` class acts as a central aggregator storing multiple objects of `Account` and `Customer`.

*Example from the project:*
```java
public class Customer implements Serializable {
    private String id;
    private String name;
    private String email;
    private String phone;
    
    // Constructor instantiating the objects
    public Customer(String name, String email, String phone) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
```

#### 3.2. Inheritance
Inheritance promotes code-reusability by allowing specialized sub-classes to absorb the fundamental architectures of a super-class. In the project, `Account` serves as an *abstract superclass* containing universally shared traits (Account ID, Balance, Owner, Transaction History). Specific account variants securely *extend* this foundation.

*Example from the project:*
```java
// The LoanAccount assumes all behaviors of the abstract Account class
public class LoanAccount extends Account {
    private static final double INTEREST_RATE = 0.08; 

    public LoanAccount(String customerId, double loanAmount) {
        // Calling the parent class constructor
        super(customerId, -loanAmount, "Loan Account");
    }
}
```

#### 3.3. Polymorphism
Polymorphism permits differing classes to be treated through universally identical interfaces, executing drastically distinct localized behaviors behind-the-scenes. The project harnesses both **Compile-Time Polymorphism (Method Overloading)** and **Run-Time Polymorphism (Method Overriding)**.

*Overriding Example (`calculateInterest()`):*
Each Account sub-class requires drastically diverse logic for interest distributions. `SavingsAccount` increases the balance, whereas `LoanAccount` penalizes the balance further into debt.
```java
    // In SavingsAccount (Overriding abstract method dynamically)
    @Override
    public void calculateInterest() {
        double interest = balance * 0.04; // 4% gain
        balance += interest;
    }
```

*Overloading Example (`search(...)` and `deposit(...)`):*
Differing parameter signatures allow methods of the same name to dynamically branch.
```java
    // In Bank.java - Overloading the search function gracefully
    public Account search(String accountId) { ... }
    public Account search(String customerId, String accountType) { ... }
    
    // In Account.java - Overloading deposits (Cash vs Cheque)
    public void deposit(double amount) { ... }
    public void deposit(double amount, String chequeNumber) { ... }
```

#### 3.4. File Handling & Data Persistence
To mimic database resilience without database footprints, serialized operations securely write byte-streams and literal strings to local text files. The system implements multi-layered handlers: `BufferedWriter` logs transactions dynamically, `ObjectOutputStream` streams object-binaries, and `PrintWriter` formulates structured spread-sheets.

*Example from the project:*
```java
    public String exportReport() {
        try {
            File exportFile = new File(System.getProperty("user.dir"), "report.csv");
            // Auto-closing try-with-resources statement enveloping a PrintWriter
            try (PrintWriter pw = new PrintWriter(exportFile)) {
                pw.println("Account ID,Customer ID,Type,Balance");
                for (Account acc : accounts) {
                    pw.println(acc.getAccountId() + "," + acc.getCustomerId() + "," + 
                               acc.getAccountType() + "," + acc.getBalance());
                }
                return exportFile.getAbsolutePath();
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
            return null;
        }
    }
```

---

### 4. Features List

The application encompasses an extensive dashboard outfitted with industry-leading UI patterns and sophisticated background logic:

1. **Animated Dashboard**: An instantaneous control center utilizing asynchronous toast-notifications, beautifully layered linear-gradients, scaling animations on cursor-hover, and dark-mode optimization.
2. **Dynamic Chart Visualizations**: Integrates JavaFX's innate `LineChart` to map historical system wealth distributions, alongside a `PieChart` breaking down exact ratios of active account archetypes.
3. **Four Discrete Account Operations**: A robust inheritance grid comprising variables and validations tailored seamlessly for `SavingsAccount`, `CurrentAccount`, `FixedDepositAccount`, and `LoanAccount`.
4. **Live Search Modality**: Sub-millisecond frontend text-filtering queries that sift iteratively through initialized account objects on screen by name or archetype natively.
5. **CSV Automated Export**: On-demand extraction of the bank's entire structural portfolio directly into universally applicable `.csv` spreadsheets.
6. **Transaction Simulation**: Randomized mathematical injection of testing funds, natively executing through overloaded polymorphic deposit methods mapping deeply back into transaction history tracking mechanisms.

---

### 5. Project Folder Structure

A standardized, highly modular Maven architectural tree has been implemented:

```text
banking-management-system/
├── run.bat                            # Double-click standalone executable wrapper
├── pom.xml                            # Maven Configuration & Plugins
├── accounts.txt                       # Persisted Account text-data
├── customers.dat                      # Persisted Serialized objects
├── transactions.log                   # Continually appended transaction log
├── report.csv                         # User-requested spreadsheet exports
├── .mvn/                              # Embedded Maven Wrapper infrastructure
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/bank/
│   │   │       ├── Launcher.java      # JavaFX Module-Restraint bypass layer
│   │   │       ├── Main.java          # Core Application threading sequence
│   │   │       ├── models/            # Entity Class directory (Inheritance tree)
│   │   │       ├── services/          # Bank Logic & File IO 
│   │   │       └── ui/                # Dashboard interface mechanisms
│   │   └── resources/
│   │       └── styles.css             # Vanilla CSS UI skinning protocols
```

---

### 6. How to Run the Project

Thanks to the integrated Maven Wrapper infrastructure, cross-platform compilation capabilities have been hardcoded silently onto the application. 
Running the project requires zero extensive global system configurations.

**To Run via Terminal:**
Ensure you have `Java 17` or higher properly mapped to your machine environment Variables.
1. Open the command terminal.
2. Navigate directly to the project's foundational root directory (`cd banking_management_system`).
3. Run the underlying execution wrapper utilizing the syntax: 
   ```bash
   .\mvnw.cmd clean compile javafx:run
   ```

**To Run Seamlessly (Windows):**
Simply double-click the customized `run.bat` file physically located in the project root folder. The batch file handles the complete execution process and isolates errors smoothly. (The very first interaction will asynchronously pull native Maven resources from the network safely!).

---

### 7. Conclusion

The conceptualization, coding, and realization of the **YourBank Banking Management System** has provided a paramount, practical canvas towards mastering pure Object-Oriented methodologies. Abstract structures have been tangibly materialized to bridge theoretical concepts against visible, interactive software applications. 

By strategically weaving abstraction with visual components natively available inside JavaFX GUI libraries, and preserving this sophisticated architecture with unyielding file parsers, a cohesive, professional-tier utility tool was fundamentally constructed. The system efficiently fulfills project prerogatives demonstrating profound fluidity across Inheritance grids, reliable polymorphic flexibility, and powerful state-survival frameworks validating foundational Java concepts.
