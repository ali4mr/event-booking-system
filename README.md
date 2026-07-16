# Event Booking System

A full desktop application for event management and booking built with Java and JavaFX. Supports three user roles — Admin, Organizer, and Attendee — each with their own dashboard and set of operations.

Built as part of the Advanced Software Engineering course — Computer & AI Engineering, Ain Shams University.

## What It Does

### Attendee
- Browse and view all available events
- Book tickets for events using an in-app wallet
- Filter events by category and interests
- Sign up and log in with personal profile

### Organizer
- Create new events with name, date, location, category, and ticket price
- Rent venue rooms by selecting available time slots
- View and manage their created events

### Admin
- View all registered attendees, organizers, and events
- Manage event categories (add/remove)
- Manage venue rooms (add/remove, set capacity)
- Full system oversight

## Screenshots

> Run the application and add screenshots here

## How to Run

### Requirements
- Java 17+
- JavaFX SDK 17+
- Maven (included via Maven Wrapper)
- IntelliJ IDEA (recommended) or any IDE with JavaFX support

### Steps
1. Clone or download the repository
2. Open the `FinalProject` folder in IntelliJ IDEA
3. Let Maven download dependencies automatically (`pom.xml` handles this)
4. Run `Main.java` inside `src/main/java/com/example/finalproject/`

### Login Credentials

**Organizer Accounts**
| Username | Password |
|---|---|
| Ahmed Tamer Goat | Juffair123 |
| Ali Amr | Ali123 |
| Aley Derbala | Derbala123 |

**Admin Accounts**
| Username | Password |
|---|---|
| Aley Abdelkader | Aley123 |
| Marwan Khattab | Marwan123 |

**Attendee Accounts**
| Username | Password |
|---|---|
| Mohamed | password123 |
| Mariam | password456 |
| Ahmed | password789 |

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   ├── Eventsys/
│   │   │   ├── Person.java           — Abstract base class for all users
│   │   │   ├── Attendee.java         — Attendee model (extends Person)
│   │   │   ├── Organizer.java        — Organizer model (extends Person)
│   │   │   ├── Admin.java            — Admin model (extends Person)
│   │   │   ├── Event.java            — Event model
│   │   │   ├── Room.java             — Venue room model with time slots
│   │   │   ├── Wallet.java           — In-app wallet model
│   │   │   ├── Category.java         — Event category model
│   │   │   ├── Database.java         — Central in-memory data store
│   │   │   ├── LogIn.java            — Login controller
│   │   │   ├── SignUp.java           — Sign up controller
│   │   │   ├── AdminControl.java     — Admin dashboard controller
│   │   │   ├── OrganizerControl.java — Organizer dashboard controller
│   │   │   ├── AttendeeControl.java  — Attendee dashboard controller
│   │   │   └── viewRooms.java        — Room view controller
│   │   └── com/example/finalproject/
│   │       └── Main.java             — App entry point and scene manager
│   └── resources/
│       └── com/example/finalproject/
│           ├── hello-view.fxml       — Login screen
│           ├── SignUp.fxml           — Registration screen
│           ├── Admin.fxml            — Admin dashboard
│           ├── Organizer.fxml        — Organizer dashboard
│           ├── Attendee.fxml         — Attendee dashboard
│           ├── createEvent.fxml      — Event creation form
│           ├── rentRoom.fxml         — Room rental form
│           └── ...                   — Additional view screens
```

## Architecture

The project follows MVC (Model-View-Controller) architecture:

- **Model** — `Event`, `Room`, `Wallet`, `Attendee`, `Organizer`, `Admin`, `Category`
- **View** — FXML files defining the UI layout for each screen
- **Controller** — Java controller classes handling user interactions and updating the UI

Inheritance hierarchy:
```
Person (abstract)
├── Attendee
├── Organizer
└── Admin
```

## Built With
- Java 17
- JavaFX 17 (GUI framework)
- Maven (dependency management)
- IntelliJ IDEA

## Authors
Computer & AI Engineering — Ain Shams University, 2025
