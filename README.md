# 📦 Task 12: Serialization & Deserialization – Object Persistence

## 📌 Project Overview

This project demonstrates **Object Persistence in Java** using **Serialization and Deserialization**. The application stores a student's object data into a file and retrieves it when needed, ensuring data durability beyond program execution.

Serialization converts an object into a byte stream, while deserialization reconstructs the object from the stored file.

---

## 🎯 Objectives

* Implement a `Student` class using the **Serializable interface**
* Serialize object data using **ObjectOutputStream**
* Deserialize object data using **ObjectInputStream**
* Understand the importance of **serialVersionUID**
* Protect sensitive data using the **transient** keyword
* Validate object data after deserialization
* Handle **ClassNotFoundException**
* Demonstrate real-world object persistence

---

## 🛠️ Tools & Technologies

* **Java**
* **IntelliJ IDEA** (Recommended)
* Java Serialization API
  *(Eclipse or VS Code can also be used)*

---

## 📂 Project Structure

```
SerializationProject
│
├── Student.java
├── SerializeStudent.java
├── DeserializeStudent.java
└── student.ser
```

---

## 💡 Key Concepts

### ✅ Serialization

Serialization is the process of converting an object's state into a byte stream so it can be saved to a file or transmitted over a network.

### ✅ Deserialization

Deserialization restores the object from the byte stream back into memory.

### ✅ serialVersionUID

`serialVersionUID` is a unique identifier for Serializable classes.

**Why it is important:**

* Ensures compatibility between serialized and deserialized objects.
* Prevents `InvalidClassException` if the class structure changes.
* Acts as a version control mechanism.

Example:

```java
private static final long serialVersionUID = 1L;
```

### ✅ Transient Fields

Sensitive information should not be serialized.

Example:

```java
transient String password;
```

The `password` field will not be saved in the file, improving security.

---

## ▶️ How to Run the Project

### Step 1: Compile the Files

```bash
javac Student.java SerializeStudent.java DeserializeStudent.java
```

### Step 2: Serialize the Object

```bash
java SerializeStudent
```

✅ This creates the file **student.ser** containing the object data.

### Step 3: Deserialize the Object

```bash
java DeserializeStudent
```

✅ The stored object is restored and displayed in the console.

---

## ✔️ Expected Output

**Serialization Output:**

```
Student object has been serialized successfully.
```

**Deserialization Output:**

```
Student object has been deserialized successfully.
Student ID: 101
Name: John Doe
Email: john@email.com
Course: Computer Science
Password: null
```

*(Password is null because it is marked transient.)*

---

## 🌍 Real-World Applications

* Saving user profiles in applications
* Banking systems storing customer data
* Session management
* Caching application state
* Gaming progress storage

---

## 🚨 Exception Handling

The program handles:

* `IOException`
* `ClassNotFoundException`

This ensures the application runs safely even if errors occur during file operations.

---

## ✅ Deliverables

* ✔️ Serialized object file (**student.ser**)
* ✔️ Java program demonstrating successful deserialization
* ✔️ Proper exception handling
* ✔️ Secure handling of sensitive fields

---

## 📊 Conclusion

This project highlights the importance of **Java Object Persistence** by enabling reliable storage and retrieval of object data. It strengthens understanding of serialization mechanisms, security practices, and exception handling — key skills for building robust Java applications.

---

⭐ *Developed as part of the Java Developer Internship Program.*
