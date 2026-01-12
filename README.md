# 📚 Library Management System (Java Swing)

A simple **Library Management System** built using **Java** and **Swing GUI**.  
This project demonstrates core **Object-Oriented Programming (OOP)** concepts with a graphical interface.

---

## 🚀 Features

- ➕ Add new books
- 📖 View all books with availability status
- 👨‍🎓 Issue books to **Students** (Roll Number required)
- 👩‍🏫 Issue books to **Teachers** (Department required)
- 🔄 Return issued books
- 📋 View borrowing records
- 🖥️ Simple and interactive Swing GUI

---

## 🛠️ Technologies Used

- Java  
- Java Swing  
- Object-Oriented Programming (OOP)  
- ArrayList (in-memory storage)

---

## 📂 Project Structure

```
LibrarySystem.java
│
├── LibrarySystem        → Main class
├── Book                → Book model
├── Borrower            → Parent class
│   ├── Student         → Student borrower
│   └── Teacher         → Teacher borrower
├── BorrowRecord        → Issued book tracking
├── LibraryManagement   → Business logic
└── LibraryGUI          → Swing GUI
```

---

## 🧠 OOP Concepts Used

### Encapsulation
- Private data members with controlled access

### Inheritance
- `Student` and `Teacher` extend the `Borrower` class

### Polymorphism
- Method overriding using `toString()`

---

## ▶️ How to Run

1. Install **Java JDK 8 or above**
2. Clone the repository:
   ```bash
   git clone https://github.com/your-username/library-management-system.git
   ```
3. Open in any Java IDE (IntelliJ / Eclipse / NetBeans)
4. Run:
   ```java
   LibrarySystem.java
   ```

---

## 🖥️ GUI Buttons

- **View** → Display all books
- **Add** → Add a new book
- **Issue** → Issue a book
- **Return** → Return a book
- **Borrow Record** → View issued books

---

## ⚠️ Limitations

- No database (data stored in memory)
- No file saving
- No authentication system

---

## 🔮 Future Enhancements

- Database integration (MySQL / SQLite)
- File handling
- Search and filter functionality
- Improved UI
- Login system

---

## 👨‍💻 Author

**Your Name**  
📧 Email: your-email@example.com  
🌐 GitHub: https://github.com/your-username

---

## 📜 License

This project is created for **educational purposes only**.
