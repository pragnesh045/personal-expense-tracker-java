# 💰 Personal Expense Tracker (Java Project)

## 📖 Overview

The **Personal Expense Tracker** is a Java-based application that helps users record and manage their daily incomes and expenses.
It follows the **MVC (Model-View-Controller) architecture** with a **DAO (Data Access Object) layer** for file handling.
The project runs in the console and can be easily extended to GUI or database versions.

---

## 🚀 Features

* Add Income and Expenses
* Categorize transactions (Food, Travel, Shopping, etc.)
* View all transactions
* Show balance (Income – Expense)
* Save and load data from a file (`data.txt`)
* Clean architecture using **MVC + DAO pattern**

---

## 📂 Project Structure

```
src/
 ┣ com/pragnesh/expensetracker/model/      
 ┣ com/pragnesh/expensetracker/view/      
 ┣ com/pragnesh/expensetracker/controller/ 
 ┣ com/pragnesh/expensetracker/dao/        
 ┣ com/pragnesh/expensetracker/main/       → ExpenseTrackerApp.java
data.txt (stores transactions)
README.md
```

---

## 🛠️ Technologies Used

* **Java (JDK 17 or above recommended)**
* **File I/O for data persistence**
* **Object-Oriented Programming (OOP)**
* **MVC + DAO Architecture**

---

## ▶️ How to Run

1. Clone this repository:

   ```bash
   git clone https://github.com/pragnesh/expense-tracker-java.git
   ```
2. Open project in your IDE (Eclipse, IntelliJ, or NetBeans) OR terminal.
3. Compile and run the main class:

   ```bash
   cd src
   javac com/pragnesh/expensetracker/main/ExpenseTrackerApp.java
   java com.pragnesh.expensetracker.main.ExpenseTrackerApp
   ```
4. Use the on-screen menu to add/view expenses and check balance.

---




## 👨‍💻 Author

* **Pragnesh** – [GitHub](https://github.com/pragnesh045)


