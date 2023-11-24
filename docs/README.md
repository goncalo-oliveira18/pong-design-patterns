## LDTS_0602 - Pong Game

In this exciting multiplayer game, the goal is to defeat your opponent by collecting the most points. The game mainly features two paddles, one on each side, and a ball bouncing between those paddles.
Along the game, different Power Boxes spawn randomly within the court, influencing the ball. Each player gets a point once the opponent misses the ball.

This project was developed by [Pedro Oliveira] (up202208345@fe.up.pt), [Tomás Silva] (up202005846@fe.up.pt) and [Tomás Vinhas] (up202208437@fe.up.pt) for LDTS 2023⁄24.

### IMPLEMENTED FEATURES

> This section should contain a list of implemented features and their descriptions. In the end of the section, include two or three screenshots that illustrate the most important features.

- **Read from keyboard** - Each keyboard key pressed will be processed by the LanternaGUI class.
- **Collision detection between two objects** - The game analyzes if two objects collide. It will be important for allowing the ball to bounce.
- **Applying power to the ball when it collides with a Power Box** - When the ball hits a Power Box, its characteristic will change, according to the type of the Power Box.
- **Random Ball direction** - The initial direction of the ball is randomly chosen.
- **Ball movement** - The ball is able to move according to its direction and speed.

The following figure shows a Mockup of how the Menu feature will be displayed:

![img](image/Features/Collision.png)

### PLANNED FEATURES

- **Menu** - When the game is initialized, a Menu is displayed.
- **Game Screen** After selecting the option to start the game in the Menu, there will be a Game Screen.
- **Instructions** - The Instructions Menu option will show the controls for the game.
- **Bouncing Ball** - The ball should bounce and change its direction when it hits a paddle, a Power Box or the upper and lower walls.
- **Randomly Spawned Power Boxes** - Along the game, Power Boxes will spawn randomly within the court, with a random Power type.
- **Scoreboard** - During the game, with each point, there will be a scoreboard showing the current score.

The following figure shows a Mockup of how the Menu feature will be displayed:

![img](image/Mockups/MenuMockup.png)

The following figure shows a Mockup of how the Game Screen feature will be displayed:

![img](image/Mockups/GameScreenMockup.png)

### DESIGN

- **Problem in Context.** The description of the design context and the concrete problem that motivated the instantiation of the pattern. Someone else other than the original developer should be able to read and understand all the motivations for the decisions made. When refering to the implementation before the pattern was applied, don’t forget to [link to the relevant lines of code](https://help.github.com/en/articles/creating-a-permanent-link-to-a-code-snippet) in the appropriate version.
- **The Pattern.** Identify the design pattern to be applied, why it was selected and how it is a good fit considering the existing design context and the problem at hand.
- **Implementation.** Show how the pattern roles, operations and associations were mapped to the concrete design classes. Illustrate it with a UML class diagram, and refer to the corresponding source code with links to the relevant lines (these should be [relative links](https://help.github.com/en/articles/about-readmes#relative-links-and-image-paths-in-readme-files). When doing this, always point to the latest version of the code.
- **Consequences.** Benefits and liabilities of the design after the pattern instantiation, eventually comparing these consequences with those of alternative solutions.

**Example of one of such subsections**:

------

#### GameState and MenuState (State Pattern) Design

**Problem in Context**

In the Pong Game project, there is a need for managing different screens and options based on the player's input, such as gameplay and menu navigation. We found the State Pattern to be the most suitable for the intended functionality, due to its ability to represent various states independently and enable the easy addition of new states without modifying existing code

**The Pattern**

The **State** pattern was chosen to allow the navigation stated above. This pattern allows an object (Game) to alter its behavior when its internal state changes, encapsulating each state into a separate class.
The implemented states are the "MenuState", which corresponds to the initial environment of our game, and the "GameState", applied after the Pong Game starts.

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img](image/UML/State.drawio.png)

These classes can be found in the following files:

- [Game](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/Game.java)
- [State](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/State.java)
- [MenuState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/MenuState.java)
- [GameState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/GameState.java)

**Consequences**

The use of the State Pattern in the current design allows the following benefits:

- Flexibility and Extensibility: The State pattern promotes a polymorphic behavior, allowing the addition of new states without modifying existing code.
- Maintainability and Cohesion: States are encapsulated in separate classes, enhancing code maintainability. Modifications or extensions to one state do not affect others.
- Construction Control: The State pattern enables controlled object construction. Developers can construct objects step-by-step or defer construction steps, providing fine-grained control over the instantiation process.


#### MVC Pattern Implementation Design

**Problem in Context**

The initial design of the Pong Game lacked a clear separation of concerns, leading to code entanglement and difficulty in maintaining and extending the application.
User interface logic, game state management, and rendering were interlaced, making it challenging to implement new features or modify existing ones.

**The Pattern**

The **Model-View-Controller (MVC)** pattern was chosen to address the design issues and improve the structure of the Pong Game.
The MVC pattern separates the application into three interconnected components: the Controller (user input and application flow), the Model (data and business logic), and the View (user interface and rendering).

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img](https://www.fe.up.pt/~arestivo/page/img/examples/lpoo/state.svg)

These classes can be found in the following files:

Controller classes:
- [Controller](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/Controller.java)
- [MenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/MenuController.java)
- [CourtController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/CourtController.java)
- [ScoreBoardController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/ScoreBoardController.java)
- [ElementController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/elements/ElementController.java)
- [BallController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/elements/BallController.java)
- [PaddleController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/elements/PaddleController.java)
- [PowerBoxController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/elements/PowerBoxController.java)

Model classes:
- [MenuModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/MenuModel.java)
- [CourtModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/CourtModel.java)
- [ScoreBoardModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/ScoreBoardModel.java)
- [ElementModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/ElementModel.java)
- [BallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/BallModel.java)
- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleModel.java)
- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PowerBoxModel.java)

View classes:
- [View](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/View.java)
- [MenuView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/MenuView.java)
- [CourtView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/CourtView.java)
- [ScoreBoardView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/ScoreBoardView.java)
- [ElementView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/elements/ElementView.java)
- [BallView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/elements/BallView.java)
- [PaddleView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/elements/PaddleView.java)
- [PowerBoxView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/elements/PowerBoxView.java)


**Consequences**

The use of the MVC Pattern in the current design allows the following benefits:

- Modularity: The MVC pattern promotes a modular design, enabling the independent development and testing of the Model, View, and Controller components.

- Maintainability: With a clear separation of concerns, modifications to one component do not necessitate changes in others, enhancing code maintainability.

- Extensibility: New features can be added more easily since each component has a well-defined responsibility, reducing the risk of unintended side effects.

However, its implementation also came with a liability:

- Potential Overhead: The introduction of MVC might introduce unnecessary complexity and potential performance issues, arisen from the interaction and communication between components.

#### Strategy Design Pattern Implementation Design

**Problem in Context**

In the Pong Game project, the implementation of various power-up effects for the power boxes introduced a challenge. Initially, the code for power-up effects was tightly coupled with the power box class, making it difficult to add new power-ups or modify existing ones without modifying the power box code.

**The Pattern**

The **Strategy** design pattern was selected to address the challenges associated with the power-up effects in the Pong Game. Each Strategy Class implements the PowerStrategy interface and defines a type of power-up, encapsulating each algorithm, and making them interchangeable. This allows the client, PowerBoxModel, to choose the appropriate algorithm at runtime.

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img](https://www.fe.up.pt/~arestivo/page/img/examples/lpoo/state.svg)

These classes can be found in the following files:

- [PowerBoxModel](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/Character.java)
- [PowerStrategy](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/JumpAbilityState.java)
- [ReflectionPower](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)
- [SpeedPower](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Flexibility: The Strategy pattern provides flexibility by encapsulating each power-up effect in a separate strategy class. This facilitates the addition of new power-ups without modifying existing code.
- Scalability: As new power-ups are introduced, they can be implemented as additional strategy classes, contributing to a more scalable and modular design.
- Code Reusability: Strategies can be reused in other parts of the codebase, promoting a more modular and maintainable system.

#### Observer Design Pattern Implementation Design

**Problem in Context**

In the Pong Game project, there was a need to efficiently handle and notify different game components about keyboard input events. The initial implementation lacked a systematic way to notify various entities (observers) when keyboard input occurred. This led to code duplication and a lack of a clear structure for handling input events across multiple game elements.

**The Pattern**

The **Observer** design pattern was chosen to address the challenge of efficiently notifying multiple game components about keyboard input events.
The Observer pattern defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img](https://www.fe.up.pt/~arestivo/page/img/examples/lpoo/state.svg)

These classes can be found in the following files:

- [LanternaGUI](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/Character.java)
- [KeyObserver](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)
- [MenuController](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/JumpAbilityState.java)
- [PaddleController](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)

**Consequences**

The use of the Observer Pattern in the current design allows the following benefits:

- Decoupling: The Observer pattern decouples the subject (keyboard input) from its observers (KeyObservers). This allows for a more modular and maintainable design, where changes in one part of the system do not necessitate changes in others.

- Scalability: New game components can easily be added as observers without modifying existing code, contributing to a scalable and extensible architecture.

- Reusability: The KeyObserver interface allows for the reuse of observer logic across different game components.

#### KNOWN CODE SMELLS

> This section should describe 3 to 5 different code smells that you have identified in your current implementation.

### TESTING

- Screenshot of coverage report.
- Link to mutation testing report.
