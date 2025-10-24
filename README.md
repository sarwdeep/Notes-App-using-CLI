## 📝 Java File I/O – Notes App

###  Project Overview

This is a simple **console-based Notes Manager** built using **Java File I/O** concepts.
The app allows users to create, read, and append text notes using the terminal.
It demonstrates how data can be **persisted in files**, read later, and updated — helping understand how Java interacts with the file system.



### ⚙️ Features

* Create a new note and save it as a text file
* View existing notes from files
* Append content to existing notes
* Graceful handling of missing files or input errors
* Demonstrates file writing, reading, and exception handling in Java

---

### 🛠️ Tools & Technologies Used

* **Language:** Java
* **IDE/Editor:** VS Code
* **Concepts:** FileWriter, FileReader, BufferedReader, Exception Handling, Try-with-Resources

---

### 🚀 How to Run

1. Open the project folder in **VS Code** or any Java IDE.
2. Open the terminal and compile the Java file:

   ```
   javac NotesApp.java
   ```
3. Run the program:

   ```
   java NotesApp
   ```
4. Follow the menu options to create, view, or append notes.

Each note is saved as a `.txt` file in the same directory.

---

### 📘 Learning Outcome

* Learned how to **write and read text files** in Java.
* Understood how to use **FileWriter** and **BufferedReader** effectively.
* Practiced **exception handling**, including checked exceptions like `IOException`.
* Understood **append vs overwrite modes** in file operations.
* Improved understanding of **try-with-resources** for automatic resource management.

---

## 💬 Interview Questions and Answers

**1. Difference between FileReader and BufferedReader**
FileReader is used to read characters directly from a file, one at a time. BufferedReader wraps around FileReader and reads data in larger chunks, making it faster and more efficient for reading text line by line.

**2. What is try-with-resources?**
Try-with-resources is a Java feature that automatically closes resources like files or streams after use. It ensures that no manual closing is needed, even if an exception occurs.

**3. How to handle IOException?**
IOException can be handled using a try-catch block. The code that might cause the exception is written inside try, and the catch block defines what to do if the exception occurs, such as printing an error message or logging it.

**4. What are checked and unchecked exceptions?**
Checked exceptions are those that must be handled during compile-time, like IOException. Unchecked exceptions occur at runtime, like NullPointerException or ArithmeticException, and are not checked by the compiler.

**5. How does file writing work in Java?**
File writing involves using classes like FileWriter to send character data from memory to a file on the disk. When you call the write method, the data gets stored in the file, either overwriting or appending depending on the mode used.

**6. What is the difference between append and overwrite mode?**
Overwrite mode replaces all existing content in a file with new data. Append mode adds new data to the end of the file without deleting the existing content.

**7. What is exception propagation?**
Exception propagation refers to how an exception moves up the call stack until it is caught by a matching catch block. If no method handles it, the program terminates with an error.

**8. How to log exceptions?**
Exceptions can be logged by writing their messages or stack traces to a log file or console. This helps in debugging and understanding the cause of errors without stopping the program abruptly.

**9. What is a stack trace?**
A stack trace is a detailed list showing the sequence of method calls that led to an exception. It helps developers identify the exact location and cause of the error in the code.

**10. When to use finally block?**
A finally block is used when you want certain code to execute whether an exception occurs or not, such as closing a file, releasing resources, or cleaning up connections.

