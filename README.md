# Campus Event Management System

CSE336s Software Design Patterns, Fall 2026
Assigned scenario: **Scenario B, Campus Event Management**

## Team

Team ID: **[TEAM ID]**

| Name | Student ID |
|------|------------|
| Omar Ahmed Hassan | 2300206 |
| Omar Ashraf Abdelhamid | 2301056 |
| Zeyad Osama Anwar | 2300678 |
| Omar Khaled Abdelaty | 2300366 |

## Requirements

- Java 21 or newer (the project targets Java 21 in `pom.xml`)
- Apache Maven (bundled with NetBeans)

## How to run

### NetBeans

1. Open NetBeans and choose File > Open Project.
2. Select the `Campus_Event_Managment_Project` folder.
3. Press F6 (Run Project). The main class is `Campus_Event_Managment_Project`.

### Command line

From the project root:

```
mvn compile exec:java
```

Or with the JDK only:

```
javac -d out src/main/java/com/mycompany/campus_event_managment_project/*.java
java -cp out com.mycompany.campus_event_managment_project.Campus_Event_Managment_Project
```

## Design patterns used

| Pattern | Problem it solves | Classes |
|---------|-------------------|---------|
| Observer | Notify participants and keep an audit log whenever an event changes, without the event knowing who listens | `Subject`, `Event`, `EventObserver`, `ParticipantsNotifier`, `AuditLogger`, `ChangeType` |
| Strategy | Choose who is promoted from the waiting list, and swap the rule per event | `RegistrationPolicy`, `FirstComeFirstServedPolicy`, `StaffPriorityPolicy` |
| State | Change how register and cancel behave when an event is open, full or closed | `EventState`, `OpenState`, `FullState`, `ClosedState` |
| Command | Treat each action as an object so it can be recorded and undone | `Command`, `RegisterCommand`, `CancelCommand`, `CommandInvoker` |
| Facade | Give one simple entry point to the whole event subsystem | `EventManagementFacade` |
| MVC | Separate user actions, business logic and display | `DashboardController` (controller), `DashboardView` (view), `EventManagementFacade` and the domain classes (model) |

Supporting classes: `Participant`, `Student`, `Staff`, `Registration`, and the exceptions `RegistrationException`, `DuplicateRegistrationException`, `EventFullException`, `InvalidCancellationException`, `RegistrationClosedException`.

## Demonstration sequence

`main` runs the following steps in order. Every step goes through `DashboardController`, which calls `EventManagementFacade`, which runs a `Command` on an `Event`.

1. **Setup.** Adds students Ali (S1), Sara (S2), Karim (S3) and staff member Dr. Hany (T1). Creates three events: E1 Java Workshop (2 seats, waiting list, first come first served), E2 AI Seminar (1 seat, waiting list, staff priority) and E3 Robotics Lab (1 seat, no waiting list). Prints the events table. *Shows: Facade, MVC.*
2. **Fill E1 and use the waiting list.** S1 and S2 register and E1 becomes full. S3 goes on the waiting list. Each change is sent to the notifier and the audit log. *Shows: Observer, State (Open to Full).*
3. **Cancel with first come first served promotion.** S1 cancels from E1 and S3 is promoted from the waiting list. *Shows: Strategy (`FirstComeFirstServedPolicy`).*
4. **Staff priority promotion.** S1 takes the only seat in E2. S3 and then T1 join the waiting list. S1 cancels and T1 is promoted ahead of S3, who was waiting longer. *Shows: Strategy (`StaffPriorityPolicy`).*
5. **Invalid operations.** A duplicate registration, a cancellation by someone not signed up, a registration to a full event with no waiting list (E3), and a registration to an unknown event (E9) are all rejected with a clear message. *Shows: State (`FullState`), exception handling.*
6. **Undo.** A rejected registration is not added to the history. S3 cancels from E1, then the last action is undone and S3 is registered again. *Shows: Command.*
7. **Close an event.** E3 is closed and a new registration to it is rejected. *Shows: State (`ClosedState`).*
8. **Final summary.** Prints the events table and the full audit log. *Shows: MVC view, Observer (`AuditLogger`).*
