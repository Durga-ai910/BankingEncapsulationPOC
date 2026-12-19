# 🏦 Banking Encapsulation System

A console-based banking application built using Java, showcasing **Encapsulation** through data hiding, controlled access, and transaction validation.

![Java](https://img.shields.io/badge/Java-OOP-orange?logo=openjdk)
![OOP](https://img.shields.io/badge/Concept-Encapsulation-blue)
![Status](https://img.shields.io/badge/Status-Completed-success)
![Platform](https://img.shields.io/badge/Platform-Console-lightgrey)

## 📌 Overview

The Banking Encapsulation System simulates essential banking operations through an interactive menu-driven interface.

The primary objective is to demonstrate how Java encapsulation protects sensitive account information and ensures that modifications happen only through authorized methods.

## ✨ Core Features

- **Account Creation** – Initialize an account with customer details and an opening balance.
- **Deposit Transactions** – Add money with input validation.
- **Withdrawal Transactions** – Prevent withdrawals exceeding the available balance.
- **Balance Inquiry** – Retrieve the current account balance.
- **Account Information** – Display account details.
- **Interactive Menu** – Perform multiple operations within a single session.

## 🧩 OOP Implementation

### Encapsulation

The `BankAccount` class encapsulates account information and the operations performed on it.

| Component | Implementation |
|---|---|
| Data Hiding | Private instance variables |
| Controlled Access | Public getter methods |
| State Modification | `deposit()` and `withdraw()` |
| Validation | Transaction-level conditions |

**Key Design Principle:** Account balance cannot be modified directly from external classes. All balance modifications pass through validated methods.

## 🏗️ Project Structure

```text
Banking Encapsulation System/
│
├── src/
│   ├── banking/
│   │   ├── BankAccount.java
│   │   ├── BankingOperations.java
│   │   └── Main.java
│   │
│   └── module-info.java
│
├── .classpath
├── .project
└── README.md
```

## ⚙️ Application Flow

```text
        Application Start
               |
        Create Bank Account
               |
         Display Menu
               |
       Select Operation
               |
       +-------+-------+
       |       |       |
     Deposit Withdraw Balance
       |       |       |
       +-------+-------+
               |
       Update / Retrieve
         Account Data
               |
        Continue or Exit
```

## 🛠️ Tech Stack

- **Programming Language:** Java
- **Development Environment:** Eclipse IDE
- **Version Control:** Git
- **Repository Hosting:** GitHub

## 🚀 Getting Started

**Prerequisites**
- Java Development Kit (JDK)
- Eclipse IDE or any Java-compatible IDE

**Clone the repository**

```bash
git clone https://github.com/Durga-ai910/BankingEncapsulationPOC.git
```

Import the cloned project into Eclipse, open `Main.java`, and run it as a Java Application.

## 🎯 Key Takeaways

- Practical implementation of encapsulation.
- Understanding private access modifiers.
- Controlled access to object state.
- Validation before modifying sensitive data.
- Interaction between multiple Java classes.

## 👩‍💻 Author

**Durga Bhavani Surepalli**

[GitHub](https://github.com/Durga-ai910)

---

*Part of a hands-on Java OOP series exploring the four fundamental pillars: Encapsulation, Inheritance, Polymorphism, and Abstraction.*
