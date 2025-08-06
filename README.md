# Student Record Management System

## Description
A Command-Line Interface (CLI) based *CRUD application* in Java for managing student records. Users can *add, **view, **update, and **delete* student data using a menu-driven system.

---

## Tools & Technologies
- *Java* (JDK 8 or above)
- *Eclipse IDE* (or VS Code / IntelliJ CE)

---

##  Features
- Add a new student (ID, Name, Marks)
- View all student records
- Update student data by ID
- Delete a student by ID using for-each loop
- Exit the application

---

##  How to Run (In Eclipse)
1. Open Eclipse IDE.
2. Create a new Java Project: StudentRecordSystem
3. Create a new package: studentapp
4. Create a new class: StudentManagementSystem
5. Paste the source code from StudentManagementSystem.java
6. Right-click → Run As → Java Application

---

##  Sample Menu Output

--- Student Record Management ---
1. Add Student
2. View All Students
3. Update Student
4. Delete Student
5. Exit
Enter your choice:


---

## Student Class Fields
- int id
- String name
- double marks

---

## CRUD Operations
| Operation | Description               |
|----------|----------------------------|
| Create   | Add a new student          |
| Read     | View all student records   |
| Update   | Modify name and marks by ID|
| Delete   | Remove student by ID       |

---

## Note
- Uses ArrayList<Student> for in-memory storage
- Deletion uses a for-each loop with safe removal

---

## Author
Adithya Goud  
