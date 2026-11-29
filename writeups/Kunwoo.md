# HokieHold – Individual Reflection

## 1. What changed from our original specification and why?

Initially, we designed the queue around a simple FIFO structure. However, during implementation, we realized that users could request rooms for different group sizes, and not every available room could accommodate every group. Therefore, we added group-size tracking and modified the process of selecting the next person in line. Instead of always selecting the first person, the controller searches for the first eligible user while preserving the relative order of the remaining users.

We also developed the reservation process beyond our original design. We implemented room offers, acceptance and rejection of offers, session durations of 30 or 60 minutes, and automatic handling of expired reservations. Additionally, we introduced file storage to preserve information between program executions. These changes were necessary because the original specification described the basic structure of the system, but actual implementation required us to consider more realistic situations.

## 2. What does separation of concerns mean to me now compared to Week 10?

During our project, our team successfully addressed the concerns we had identified in Week 10. We had three major concerns: managing cancellations, preventing duplications, and managing queues with different room capacities. We used the `remove()` and `drainQueue()` methods to manage cancellations and queue processing. We addressed duplication by using HokiePID-based equality in the User class and checking for existing users in WaitingList before enqueueing them. At the system level, ControllerMain checks existing room reservations before allowing a user to make another request. Lastly, we implemented separate queues for different room capacities and assigned users to the appropriate queues based on their group sizes.

By separating concerns, we could identify the obstacles our team needed to address and plan how to solve them. This also helped us estimate the time and effort required for each part of the project. Compared to Week 10, I now have a better understanding of how to address these problems while designing a structure that makes debugging more manageable.

## 3. Where did MVC help, and where did it get in the way?

During our project, MVC helped us organize the project and establish clear responsibilities between the Model, View, and Controller. The Model handled the actual data and state changes, the View handled user interaction and output, and the Controller connected the two. This separation made the program easier to understand and allowed us to work on different classes independently.

However, MVC also introduced some challenges. ControllerMain became increasingly complicated as we added more features. It had to coordinate multiple waiting lists, room availability, group-size requirements, reservation offers, and session expiration. Some operations required coordinating several Model objects before updating the View. This made the Controller more difficult to maintain and debug.
