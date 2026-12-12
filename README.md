# Java Practical Programs (42)

This repository contains 42 beginner-friendly Java practical examples grouped by topic.

## Folders
- `01-Collections` — ArrayList, HashSet, HashMap, CRUD, Comparator.
- `02-Multithreading` — Thread, Runnable, sleep/join/interrupt, synchronization, wait/notify, executors, Callable/Future.
- `03-JDBC` — JDBC connection, SQL statements, PreparedStatement, CRUD, ResultSet and ArrayList.

## How to run a standalone example
1. Open the `.java` file.
2. Compile: `javac FileName.java`
3. Run: `java Main` (for files whose public class is `Main`).

For the first Collections file, the public class is also `Main`. Since many examples use the same class name, compile and run one file at a time in a separate folder or IDE project.

## JDBC setup
1. Install MySQL and start the MySQL server.
2. Create the database and table using `03-JDBC/schema.sql`.
3. Add MySQL Connector/J to the project's classpath/build path.
4. Replace `YOUR_PASSWORD` in JDBC examples with your local MySQL password.
5. Run the JDBC example from your IDE.

Do not upload real database passwords or API keys to GitHub.
