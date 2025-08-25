# Hostel Reservation System (Java + MySQL)

A simple Java console application to manage hostel room reservations.

## Features
- Add reservation
- View reservations
- Delete reservation
- Find person’s reservation

## Tech Stack
- Java
- MySQL
- JDBC

## Setup
1. Create MySQL database `hostel_db`.
2. Run this SQL:
   ```sql
   CREATE TABLE reservations (
       reservation_id INT AUTO_INCREMENT PRIMARY KEY,
       guest_name VARCHAR(100),
       room_no INT,
       contact VARCHAR(20),
       rs_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
   );

3.
Update Main.java with your DB credentials.

4.
Run:

javac Main.java
java Main


---

## 🔹 5. Next Steps (Optional)
- Add **Exception Handling** and validation (e.g., avoid duplicate room numbers).
- Add **PreparedStatement** instead of raw SQL (to prevent SQL injection).
- Convert console app → GUI app (Swing/JavaFX) or REST API (Spring Boot).
- Write **unit tests**.

---

The source code is present in src folder
