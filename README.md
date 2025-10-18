# Refactoring GUI Application Using SOLID Principles (SRP & OCP)

## 📘 Overview
This project refactors a Java GUI application to demonstrate the application of **SOLID design principles**, focusing on **Single Responsibility (SRP)** and **Open/Closed (OCP)**.  
The program creates interactive buttons that open URLs or display mathematical plots (Sine and Cosine curves) through a clean, maintainable Swing-based architecture.

---

## ✨ Features
- **Inheritance-based design:** Each button class inherits from a parent class, enabling scalability.
- **Refactored ParentURLButton:** Moved non-UI logic (like `openBrowser()`) to a dedicated class for SRP compliance.
- **Dynamic extensibility:** New button types (e.g., URL buttons, Sine/Cosine plot buttons) can be added without modifying existing classes.
- **Error handling dialogs:** Added reusable error popups using `JDialog` or `JOptionPane` for invalid URLs.
- **Branch-based Git workflow:** Developed and merged feature branches (`_refactor_URL_code`, `_cosine_plotting_code`, `_add_sine_plotting_code`) following professional version control practices.

---


## 🧠 Learning Outcomes
- Understand and apply **SOLID principles** in object-oriented design.
- Practice **refactoring** legacy code for clarity and modularity.
- Learn **Git branching workflows** with intelligent commits.
- Build error-tolerant and maintainable GUI applications using **Java Swing**.

---


   git clone https://github.com/rtakanor/Refactoring-GUI-Application-Using-SOLID-Principles-SRP-OCP-.git
