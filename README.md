# Ride Booking System using Java Collection Framework

A beginner-friendly, console-based Java mini project. It demonstrates how Java Collection Framework classes can be used to store and manage passengers and ride bookings.

## Features
- Add passenger details
- Book a ride with pickup, destination and fare
- View all rides
- Search a booking using booking ID
- Cancel a ride
- View all passengers

## Collection Framework concepts
| Collection | Use in this project |
|---|---|
| `ArrayList<Ride>` | Stores ride objects in insertion order |
| `HashMap<Integer, Passenger>` | Stores passengers using passenger ID as key |
| `HashSet<Integer>` | Keeps booking IDs unique |
| `Iterator<Ride>` | Traverses the ride list |

## Requirements
- JDK 8 or later
- Command Prompt / Terminal or an IDE such as IntelliJ IDEA, Eclipse or VS Code

## How to run

Open a terminal in the project folder and run:

```bash
javac -d out src/*.java
java -cp out RideBookingSystem
```

On Windows PowerShell, the same commands normally work. If your shell does not support `src/*.java`, compile the three source files explicitly:

```bash
javac -d out src/Passenger.java src/Ride.java src/RideBookingSystem.java
java -cp out RideBookingSystem
```

## Sample demonstration
1. Select `1` and add a passenger.
2. Select `2`, enter the passenger ID, pickup, destination and fare.
3. Select `3` to display all rides.
4. Select `4` and enter the booking ID to search.
5. Select `5` to cancel a booking.
6. Select `0` to exit.

The program uses in-memory collections, so data is cleared when the program exits. It is an academic demonstration and does not connect to a real map, payment gateway or driver service.

## Upload this project to GitHub
1. Sign in at https://github.com or create a free account.
2. Click the **+** icon (top-right) and choose **New repository**.
3. Repository name: `Ride-Booking-System-Java`.
4. Add a short description, such as `Ride Booking System using Java Collection Framework`.
5. Select **Public** if your faculty needs to open the link.
6. Click **Create repository**.
7. On the new repository page, choose **Add file → Upload files**.
8. Extract this ZIP on your computer. Open the extracted folder and upload `README.md` and the `src` folder (upload the files inside `src` if folder upload is unavailable).
9. Scroll down, enter commit message `Add Ride Booking System project`, and click **Commit changes**.
10. Copy the repository URL from the browser address bar. It will look like:
   `https://github.com/YOUR-USERNAME/Ride-Booking-System-Java`
11. Paste that URL into the GitHub / Source Code slide in your PPT.

**Important:** Replace `YOUR-USERNAME` with your actual GitHub username. Do not put a made-up link in the PPT.
