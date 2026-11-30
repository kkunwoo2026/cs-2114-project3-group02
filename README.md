
# HokieHold — CS 2114 Project 3

**Software Design & Data Structures | Fall 2026**

## Project Overview

HokieHold is a console-based study-room waiting-list system. Students can join a waiting list for study or meeting rooms, receive room offers based on group size and room capacity, accept or decline offers, and leave waiting lists.

The application uses a Model-View-Controller (MVC) design to separate data management, application logic, and console interaction.

## Features

- Join Study or Meeting room waiting lists.
- Prevent duplicate waiting-list entries.
- Match students with available rooms based on group size and capacity.
- Preserve queue order when finding the next eligible student.
- Accept or decline room offers.
- Leave a waiting list.
- Track room sessions and release rooms when sessions end.
- Search for available rooms.
- Handle invalid input without crashing.
- Save and restore waiting-list entries and outstanding room offers between program runs.
- GUI that shows the current room availability and waiting list queues. 

## Project Structure

| Class | Responsibility |
|---|---|
| `User.java` | Stores student information and identifies users by Hokie PID. |
| `Room.java` | Stores room information, capacity, availability, and room offers. |
| `WaitingList.java` | Implements the custom linked queue used to manage waiting students. |
| `ControllerMain.java` | Coordinates the model, manages application logic, and handles room matching, queues, and persistence. |
| `ViewMain.java` | Handles console menus, user input, and displaying information. |
| `HokieHoldStorage.java` | Handles reading and writing saved waiting-list data. |
| `DashBoardGUI.java` | Shows the GUI of the current room availability and waiting list queues. |

## Model-View-Controller Design

**Model:** `User`, `Room`, and `WaitingList` manage the application's data and core operations.

**View:** `ViewMain` handles console interaction. It collects input and displays information to students.

**Controller:** `ControllerMain` coordinates the model and view. It processes user actions, manages room offers, and communicates with the storage component.

**Persistence:** `HokieHoldStorage` handles file input and output. The controller coordinates saving and loading so that file operations do not need to be handled by the view.

## Persistent Data

The persistent-data feature saves waiting-list entries and students who currently have outstanding room offers. When the application starts again, the saved information is loaded so students can retain their place in the system.

The application stores this information in `hokiehold-data.txt`.

Active room sessions and their remaining time are not restored after restarting the application.

## How to Compile and Run

This project is organized as an Eclipse Java project.

1. Clone or download the public GitHub repository.
2. Open Eclipse and select **File → Import → Existing Projects into Workspace**.
3. Select the downloaded project folder.
4. Make sure the project builds without errors.
5. Locate `ControllerMain.java` in the `src` package.
6. Right-click `ControllerMain.java` and select **Run As → Java Application**.
7. Follow the instructions displayed in the console.

`ControllerMain` contains the application's `main` method and initializes the rooms, controller, view, and saved data.

## Running the Tests

The project includes JUnit tests for the controller, view, room, waiting list, and user classes.

To run the tests in Eclipse:

1. Make sure the project's JUnit and course-provided testing libraries are configured.
2. Locate the test classes in the `src` package.
3. Right-click a test class and select **Run As → JUnit Test**.
4. To run the complete test suite, select all test classes and run them together.

The test suite covers normal operations, invalid inputs, queue behavior, room offers, and application functionality.

## Work Attribution

The following table identifies each team member's contributions to the implementation and tests.

| Team Member | Class or Test File | Contribution |
|---|---|---|
| Zachary | `ControllerMain.java` | Implemented controller functionality, room matching, queue coordination, and session management. |
| Zachary | `ViewMain.java` | Implemented the console interface and user interaction. |
| Zachary | `HokieHoldStorage.java` | Implemented persistent storage for saving and loading application data. |
| Zachary | `ControllerMainTest.java` | Developed controller tests covering queue operations, room offers, sessions, and validation. |
| Zachary | `ViewMainTest.java` | Developed tests for view display methods and user handling. |
| Robert | `WaitingList.java` | Developed the custom linked queue and its core operations. |
| Robert | `WaitingListTest.java` | Developed JUnit tests for waiting-list operations. |
| Matthew | `Room.java` | Implemented room information, availability, and offer/reservation management. |
| Matthew | `RoomTest.java` | Developed JUnit tests for room functionality. |
| Kunwoo | `User.java` | Implemented student information and user identification. |
| Kunwoo | `UserTest.java` | Developed JUnit tests for user functionality. |
| Kunwoo | `DashboardGUI.java` | Developed GUI of the dashboard for user interface. |
| Entire Team | Integration | Collaborated on integrating components, reviewing functionality, and testing the complete application. |

## GenAI Usage

Generative AI was used as a development aid during the project. Team members reviewed and adapted suggestions rather than relying on generated code without understanding it.

| Team Member | GenAI Usage |
|---|---|
| Zachary |Did not use AI since D4 |
| Robert | Did not use GenAI during the creation of the build. |
| Matthew | Used GenAI to help with design planning and handling invalid inputs. |
| Kunwoo | Used GenAI to help design the initial structure for the GUI. |

All team members are responsible for understanding their contributions and being able to explain their implementation and design decisions during the final presentation.

## Final Demonstration

The final demonstration will show students joining waiting lists, receiving room offers, accepting and declining offers, and rooms becoming available again after sessions end. The team will also demonstrate persistent storage by saving the application state, restarting the program, and showing that waiting-list entries and outstanding offers are restored.

