# Entertainment Booking System

A Java object-oriented program for managing entertainment events, customers, bookings, tickets, and sorted reports.

## Features

- Adds movies, festivals, and concerts
- Adds customers
- Processes ticket purchases
- Checks event availability by date
- Generates booking invoices
- Applies discounts for eligible festival bookings
- Sorts movies by rating
- Sorts festivals by starting date
- Reads commands from an input file
- Writes formatted results to an output file

## Technologies Used

- Java
- Object-Oriented Programming
- Inheritance
- Abstract Classes
- ArrayLists
- File I/O
- Date Handling
- Sorting
- Command Parsing

## Files

- `EntertainmentBookingSystem.java` — main program
- `Event.java` — abstract parent class for events
- `Movie.java` — movie event class
- `Festival.java` — festival event class
- `Concert.java` — concert event class
- `Customer.java` — customer class
- `Booking.java` — booking and invoice class
- `Actor.java` — actor class used by movies
- `input.txt` — sample input commands
- `sample_output.txt` — sample output result

## How to Run

Compile the Java files:

```bash
javac *.java
```

Run the program:

```bash
java EntertainmentBookingSystem
```

The program reads from:

```text
input.txt
```

and creates:

```text
output.txt
```