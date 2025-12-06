# Student Management System (Java)

A simple and clean **Java console application** to manage student records.  
This project demonstrates **OOP**, **File Handling**, and **Persistent Storage**, making it an excellent beginner-to-intermediate Java project.

---

## 📌 Project Overview

This is a Student Management System built using **Core Java** inside IntelliJ IDEA.  
It allows users to:

- Add new students  
- View all students  
- Search students  
- Store student data permanently in a file (`students.txt`)

---

## 📁 Project Structure

```
StudentManagement/
│
├── src/
│   ├── Main.java
│   ├── Student.java
│   └── StudentService.java
│
└── students.txt     (Auto-created when program runs)
```

---

## 🔧 Technologies Used

- Java (Core)
- IntelliJ IDEA
- File I/O
- OOP (Classes, Objects, Encapsulation)

---

## 🚀 How to Run the Project

1. Clone the repository.
   ```
   git clone <your-repository-url>
   ```

2. Open the project in **IntelliJ IDEA**.

3. Run `Main.java`.

4. Use the menu options in the console:
   - Add student  
   - View students  
   - Search student  
   - Exit  

Student data is saved to:

```
students.txt
```

Example saved data format:
```
1,Vikas,22
2,Rahul,20
```

---

## 🔍 Features

### 1. Add Student
- Accepts ID, Name, Age  
- Stores data permanently

### 2. View All Students
- Displays all student records from memory

### 3. Search Student
- Case-insensitive search by name

### 4. Persistent Storage
- Data is saved to `students.txt`
- Auto-created if missing

---

## 🧠 Concepts Demonstrated

| Concept | Usage |
|--------|-------|
| OOP | Student class, Service class |
| Encapsulation | Private fields + getters |
| Collections | List<Student> |
| File Handling | Reading & writing to file |
| Exception Handling | try-catch blocks |
| Layered Design | Main → Service → Model |

---

## 🚀 Future Enhancements

- Add GUI using JavaFX  
- Add CRUD: Update & Delete  
- Migrate file storage → MySQL DB  
- Add sorting & filtering  
- Convert into REST API (Spring Boot)

---

## 👨‍💻 Author

**Vikas**  
Student | Java Developer (learning backend)

---

## ⭐ Contributions

Feel free to fork, open issues, or submit pull requests.
