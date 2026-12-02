# Emergency Triage Management System

A console based Java project that manages patients in an emergency room.
The most critical patient is always treated first, using a **heap (priority queue)**.
Patient data is stored in a **MySQL** database using **JDBC**.

**Developed by:** <Your Name>
**Department:** Computer Science and Engineering
**Subject:** Object Oriented Programming

---

## About the Project

In an emergency room, patients are not treated in the order they arrive. A patient with a
heart attack must be treated before a patient with a small cut. This project solves that
problem by giving every patient a severity level and using a heap to always pick the most
urgent patient.

## Concept Used

**Data Structure:** Heap (Priority Queue), written from scratch using an `ArrayList`.

| Severity | Meaning |
|----------|---------|
| 1 | Critical |
| 2 | Emergency |
| 3 | Urgent |
| 4 | Semi-urgent |
| 5 | Non-urgent |

- The patient with the **smallest severity number** is treated first, so this is a **min heap**.
- If two patients have the same severity, the one who came first (smaller ID) is treated first.

## Technologies Used

- Java
- JDBC
- MySQL
- MySQL Connector/J

## Features

1. Add a new patient with a severity level
2. Treat the next most urgent patient
3. Show the waiting list in priority order
4. Change the severity of a waiting patient
5. Show all treated patients
6. Waiting patients are loaded from the database when the program starts, so nothing is lost

## Project Structure

```
TriageSystem/
├── Patient.java       - stores details of one patient
├── PatientHeap.java   - heap implementation (insert, extractMin, heapify)
├── DBHelper.java      - all JDBC / MySQL code
├── Main.java          - menu and program flow
├── triage_db.sql      - database and table creation script
└── README.md
```

## Database

Table: `patients`

| Column | Type | Description |
|--------|------|-------------|
| id | INT (auto increment) | Primary key |
| name | VARCHAR(50) | Patient name |
| age | INT | Patient age |
| symptoms | VARCHAR(100) | Short description of the problem |
| severity | INT | 1 (critical) to 5 (non-urgent) |
| arrival_time | TIMESTAMP | Time the patient was added |
| status | VARCHAR(20) | WAITING or TREATED |

## How to Run

1. **Install** Java (JDK) and MySQL.
2. **Create the database** by running `triage_db.sql` in MySQL:
   ```
   mysql -u root -p < triage_db.sql
   ```
3. **Set your MySQL password** in `DBHelper.java`:
   ```java
   private static final String PASSWORD = "your_password";
   ```
4. **Download MySQL Connector/J** (the `.jar` file) and keep it in the project folder.
5. **Compile:**
   ```
   javac -cp ".;mysql-connector-j-8.x.x.jar" *.java
   ```
6. **Run:**
   ```
   java -cp ".;mysql-connector-j-8.x.x.jar" Main
   ```

On Mac or Linux, use `:` instead of `;` in the classpath.

## Sample Output

```
4 waiting patient(s) loaded from database.

===== EMERGENCY TRIAGE SYSTEM =====
1. Add patient
2. Treat next patient
3. Show waiting list
4. Change severity
5. Show treated patients
6. Exit
Enter your choice: 3
ID    Name                 Age   Symptoms                       Severity
-------------------------------------------------------------------------
4     Priya                60    Unconscious                    1
1     Ravi                 45    Chest pain                     2
2     Meena                8     High fever                     3
3     Arun                 30    Minor cut on hand              5
```

## How the Heap Works

- **Insert:** the new patient is added at the end of the list and moved up (`heapifyUp`)
  while it is more urgent than its parent.
- **Treat next:** the patient at the top (index 0) is removed. The last patient is moved to
  the top and pushed down (`heapifyDown`) to the correct place.
- **Change severity:** the patient is found, the severity is changed, and the patient is
  moved up or down depending on whether they became more or less urgent.

For a heap stored in an array (index starting from 0):
- Parent of `i` = `(i - 1) / 2`
- Left child of `i` = `2i + 1`
- Right child of `i` = `2i + 2`

## Time Complexity

| Operation | Time |
|-----------|------|
| Add patient | O(log n) |
| See next patient | O(1) |
| Treat next patient | O(log n) |
| Change severity | O(n) to find, O(log n) to fix |
| Show waiting list | O(n log n) |

## Why Heap and Why MySQL?

- A sorted array or list needs O(n) time to insert a patient. A heap needs only O(log n).
- The heap lives in memory, so it is lost when the program closes. MySQL stores the data
  permanently, so the waiting list can be rebuilt next time.
- The database is always updated first, and the heap is changed only if the update worked,
  so both stay in sync.

## Limitations

- Console based, no graphical interface
- Only one user at a time
- Severity is entered manually, not calculated from symptoms

## Future Improvements

- Add doctor assignment
- Increase the priority of patients who have waited too long
- Add a GUI using Java Swing
- Add treatment history and waiting time reports
