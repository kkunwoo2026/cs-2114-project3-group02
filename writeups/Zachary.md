
# Individual Reflection
## CS 2114 — Project 3: HokieHold
**Fall 2026**

### 1. What Changed From the Original Specification, and Why?

Throughout Project 3, our original idea developed into a more complete system as we worked through the requirements and discovered what was practical to implement. One of the biggest changes was focusing on a live waiting-line system instead of a traditional reservation system. We wanted students who were physically present to join a queue and receive offers when rooms became available.

We also added persistent storage so waiting-list entries and outstanding room offers could be saved and restored when the program restarted. We made these changes because they better matched the purpose of the application and made it more useful.

### 2. What Does Separation of Concerns Mean to You Now?

After completing this project, I understand separation of concerns much better than I did in Week 10. I now see it as making sure each part of a program has a specific responsibility instead of having everything handled in one place.

For example, the view handles user input and displays information, the controller processes actions and coordinates the application, and the model manages the actual data. Keeping these responsibilities separate makes the code easier to understand, test, and maintain.

### 3. Where Did Keeping the Model and View Apart Pay Off?

Keeping the model and view separate helped most when we needed to change how the application worked. We could update controller logic without having to completely rewrite the console interface.

It also made testing easier because we could test controller behavior without relying on a user manually interacting with the program.

### 4. What Did Adding Your D4 Feature Reveal About Your Design?

Adding persistent storage revealed that our original design needed a way to preserve application state outside of the program itself. I had to make sure the controller could save students waiting in queues as well as students who already had room offers.

If I started over, I would plan for persistence earlier and design a clearer structure for saving and restoring different types of application state.

### 5. Where Did MVC Feel Like Overhead, and How Did You Handle It?

MVC sometimes felt like extra work because even a simple user action had to pass through multiple parts of the application.

However, I handled this by keeping the responsibilities consistent and making sure the view communicated through the controller instead of directly changing the model. Although this required more organization, it made the overall application easier to manage.

### 6. How Did Your Approach to Using GenAI Change Across All Three Projects?

My approach to GenAI throughout the three projects was to complete the work without using AI. I relied on my own understanding, debugging, and problem-solving to develop my contributions.

This helped me become more comfortable working through problems independently and understanding the code I was responsible for.

---

