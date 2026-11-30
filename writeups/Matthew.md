# HokieHold – Individual Reflection - Matthew Abramson 

## 1. What changed from my spec, and why? 

I owned the room class, so most of what was on the spec didn't really change. A room can be free, offered, or reserved, and each of these methods will throw the proper exception if it is called in the wrong way by the user. The biggest change was creating a maximum reservation length, which originally we hadn't had confirmed. Finally, once the controller main was actually calling the room, we figured out that we needed to make the rules clearer about when the offer should officially end. The offers need to be canceled so that a room wouldn't be stuck while it was waiting for someone to confirm the room. 

## 2. Separation of concerns: Week 10 vs. now?

In week 10, I thought that separation of concerns just meant creating different classes so thing were more manageable. Classes would speak to each other differently and you would be able to test them in a simpler way. This would help you manage testing and bugs for your code. Now, I think that it means each class has its own kind of knowledge/purpose that makes it run more fluidly. Room is the only class that has the state of allowing and accepting reservations and ultimately decides the outcome. ControllerMain might need rules to look across multiple rooms and that is why it is the main class. But Room has its own purpose and functions in a specific way that makes the code more understandable to the user. 

## 3. Where did MVC help, and where did it get in the way?

MVC helps since room never needs to print anything and doesn't need to go through the UI to function. I was able to test it on its own and this allowed me to work independently from our other group members. We could build our own classes based on the spec's method signatures and didn't need to wait for each other. On the other side, controller ended up holding basically every rule that applied to more than one class, this means that it was very dense and difficult for whoever owned the class. It was a hard class to follow and since everything passed through it, it was a little more complex than maybe it needed to be. 
