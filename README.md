# ticket-booking-system

A console-based Ticket Booking System developed using **Java, JDBC, and MySQL**. The application allows users to register, log in securely, book tickets, view booking history, and manage bookings through a simple command-line interface.

## Features

* User Registration
* Secure Login Authentication
* Password Hashing using jBCrypt
* Ticket Booking
* View Booking History
* MySQL Database Integration
* JDBC Connectivity
* Object-Oriented Design
* CRUD Operations

## Technologies Used

* Java
* JDBC
* MySQL
* jBCrypt
* OOP Principles

### Description

* **model** – Contains entity classes.
* **dao** – Handles database operations.
* **service** – Contains business logic.
* **util** – Database connection and utility classes.
* **main** – Application entry point.

## Database Setup

1. Install MySQL.
2. Create a database:

```sql
CREATE DATABASE ticket_booking;
```

3. Create required tables.
4. Update database credentials in the connection configuration file.

## How to Run
1. Clone the repository:

```bash
git clone https://github.com/Shaziya-Noorien09/ticket-booking-system.git
```

2. Open the project in your IDE.
3. Add MySQL JDBC Driver and jBCrypt library.
4. Configure database credentials.
5. Run the main class.

## Sample Functionalities

* Register a new user
* Login with credentials
* Book tickets
* View booked tickets
* Check booking history


