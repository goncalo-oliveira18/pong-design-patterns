## LDTS_0602 - Pong Game

In this exciting multiplayer game, the goal is to defeat your opponent by collecting the most points. The game mainly features two paddles, one on each side, and a ball bouncing between those paddles.
Along the game, different Power Boxes spawn randomly within the court, influencing the ball. Each player gets a point once the opponent misses the ball.

This project was developed by [Pedro Oliveira] (up202208345@fe.up.pt), [Tomás Silva] (up202005846@fe.up.pt) and [Tomás Vinhas] (up202208437@fe.up.pt) for LDTS 2023⁄24.

### IMPLEMENTED FEATURES

- **Read from keyboard** - Each keyboard key pressed will be processed by the LanternaGUI class.
- **Collision detection between two objects** - The game analyzes if two objects collide. It will be important for allowing the ball to bounce.
- **Paddle Movement** - Each player will control a paddle, moving it up or down. Player One will use the keys 'W' or 'S', while Player Two will use 'Arrow Up' or 'Arrow Down'.
- **Random Ball and Spike direction** - The initial direction of the ball and of the spike is randomly chosen.
- **Ball movement** - The ball is able to move according to its direction and speed.
- **Bouncing Ball** - The ball should bounce and change its direction when it hits a paddle, a Power Box or the upper and lower walls.
- **Randomly Spawned Power Boxes** - Along the game, Power Boxes will spawn randomly within the court, with a random Power type, after a paddle touches the ball.
- **Random PowerBox Power** - When a PowerBox is created, a random PowerStrategy will be selected.
- **Applying power to the ball when it collides with a Power Box** - When the ball hits a Power Box, its characteristic will change, according to the type of the Power Box.
- **Spike moving vertically** -Along the game, a spike moves up and down in the middle of the court. If a ball touches it, the player who last touched it loses the point. 
- **Game Screen with a ScoreBoard** - After selecting the option to start the game in the Menu, there will be a Game Screen. During the game, each point will update the scoreboard, which will show the current score.
- **Menu** - When the game is initialized, a Menu is displayed.
- **Instructions** - The Instructions Menu option will show the controls for the game.
- **Game's length choice** - Before the game starts, the players have to choose between three game lengths (until one player reaches 3, 5, or 10 points).
- **Winner Menu** - After the game ends, a menu indicating which player won is displayed. It has the options to restart the game or return to the menu.

The following figure shows the **Menu** feature:

<p align="center" justify="center">
  <img src="image/Features/Menu.png"/>
</p>
<p align="center">
  <b><i>Image 1. Menu feature</i></b>
</p>
<br>
<br/>

The following figure shows the **Instructions** feature:

<p align="center" justify="center">
  <img src="image/Features/Instructions.png"/>
</p>
<p align="center">
  <b><i>Image 2. Instructions feature</i></b>
</p>
<br/>

The following figure shows the **Game's length choice** feature:

<p align="center" justify="center">
  <img src="image/Features/GameLength.png"/>
</p>
<p align="center">
  <b><i>Image 3. Game's length choice feature</i></b>
</p>
<br/>

The following figure shows the presence of the **Ball, Paddles, Spike and randomly spawned PowerBoxes** feature:

<p align="center" justify="center">
  <img src="image/Features/Court.gif"/>
</p>
<p align="center">
  <b><i>Image 4. Court's elements draw</i></b>
</p>
<br>


### DESIGN

#### State Pattern Design

**Problem in Context**

In the Pong Game project, there is the need for managing different screens and options based on the player's input, such as gameplay and menu navigation. We found the State Pattern to be the most suitable for the intended functionality, due to its ability to represent various states independently and enable the easy addition of new states without modifying existing code.

**The Pattern**

The **State** pattern was chosen to allow the navigation stated above. This pattern allows an object (Game) to alter its behavior when its internal state changes, encapsulating each state into a separate class.
The implemented states are the "MenuState", which corresponds to the initial environment of our game, "InstructionState", which is applied when a user opts for the instructions button in the menu, "GameLengthState", which is applied right before the game starts in order for the user to choose the game's length, "GameState", applied after the Pong Game starts, and "WinnerState", displayed after there is a winner.

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/State.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 6. State UML diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [Game](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/Game.java)
- [State](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/State.java)
- [MenuState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/menu/MenuState.java)
- [InstructionState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/menu/InstructionState.java)
- [GameLengthState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/menu/GameLengthState.java)
- [GameState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/game/GameState.java)
- [WinnerState](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/state/menu/WinnerState.java)

**Consequences**

The use of the State Pattern in the current design allows the following benefits:

- Flexibility and Extensibility: The State pattern promotes a polymorphic behavior, allowing the addition of new states without modifying existing code.
- Maintainability and Cohesion: States are encapsulated in separate classes, enhancing code maintainability. Modifications or extensions to one state do not affect others.
- Construction Control: The State pattern enables controlled object construction. Developers can construct objects step-by-step or defer construction steps, providing fine-grained control over the instantiation process.
------

#### MVC Pattern Implementation Design

**Problem in Context**

The initial design of the Pong Game lacked a clear separation of concerns, leading to code entanglement and difficulty in maintaining and extending the application.
User interface logic, game state management, and rendering were interlaced, making it challenging to implement new features or modify existing ones.

**The Pattern**

The **Model-View-Controller (MVC)** pattern was chosen to address the design issues and improve the structure of the Pong Game.
The MVC pattern separates the application into three interconnected components: the Controller (user input and application flow), the Model (data and business logic), and the View (user interface and rendering).

**Implementation**

The following figures show how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/MVC.png"/>
</p>
<p align="center">
  <b><i>Image 7. MVC Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/Model.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 8. Model classes UML Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/Controller.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 9. Controller classes UML Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/View.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 10. View classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

Controller classes:
- [Controller](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/Controller.java)

- [MenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/MenuController.java)
- [MainMenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/MainMenuController.java)
- [InstructionController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/InstructionController.java)
- [GameLengthMenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/GameLengthMenuController.java)
- [WinnerController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/WinnerController.java)
- 
- [CmdControlled](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/CmdControlled.java)
- [PlayController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/PlayController.java)
- [CourtController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/CourtController.java)
- [ScoreBoardController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/ScoreBoardController.java)

- [ElementController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/ElementController.java)
- [PaddleController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/PaddleController.java)
- [SpikeController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/SpikeController.java)
- [CmdControlledElement](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/CmdControlledElement.java)
- [BallController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/BallController.java)
- [PowerBoxController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/PowerBoxController.java)

Model classes:
- [MenuModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/menu/MenuModel.java)
- [MainMenuModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/menu/MainMenuModel.java)
- [InstructionModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/menu/InstructionModel.java)
- [GameLengthMenuModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/menu/GameLengthMenuModel.java)
- [WinnerModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/menu/WinnerModel.java)

- [PlayModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/PlayModel.java)
- [CourtModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/CourtModel.java)
- [ScoreBoardModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/ScoreBoardModel.java)

- [ElementModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/ElementModel.java)
- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleModel.java)
- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PowerBoxModel.java)
- [PowerBoxBallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PowerBoxBallModel.java)
- [PowerBoxPaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PowerBoxPaddleModel.java)
- [AutoYMovableModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/AutoYMovableModel.java)
- [BallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/BallModel.java)
- [SpikeModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/SpikeModel.java)

View classes:
- [View](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/View.java)
- [MenuView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/menu/MenuView.java)
- [InstructionView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/menu/InstructionView.java)
- [WinnerView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/menu/WinnerView.java)
- [GameLengthView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/menu/GameLengthView.java)

- [PlayView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/PlayView.java)
- [CourtView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/CourtView.java)
- [ScoreBoardView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/ScoreBoardView.java)

- [ElementView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/ElementView.java)
- [BallView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/BallView.java)
- [PaddleView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/PaddleView.java)
- [SpikeView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/SpikeView.java)
- [PowerBoxBallView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/PowerBoxBallView.java)
- [PowerBoxPaddleView](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/view/game/elements/PowerBoxPaddleView.java)


**Consequences**

The use of the MVC Pattern in the current design allows the following benefits:

- Modularity: The MVC pattern promotes a modular design, enabling the independent development and testing of the Model, View, and Controller components.

- Maintainability: With a clear separation of concerns, modifications to one component do not necessitate changes in others, enhancing code maintainability.

- Extensibility: New features can be added more easily since each component has a well-defined responsibility, reducing the risk of unintended side effects.

However, its implementation also came with a liability:

- Potential Overhead: The introduction of MVC might introduce unnecessary complexity and potential performance issues, arisen from the interaction and communication between components.

------

#### Composite Design Pattern

**Problem in Context**

When we started developing the model for the Pong Game, the need arose to implement a robust collision detection mechanism to handle interactions between various game elements such as the ball, paddles, and power boxes.
The challenge was to design a flexible and scalable collision detection system, which would allow the ball to bounce.

**The Pattern**

The **Composite Pattern** is employed to create a unified structure for game elements by introducing an abstract class, ElementModel, and its concrete inheritors (BallModel, PaddleModel, PowerBoxModel).
This pattern allows treating individual objects and compositions of objects uniformly. It simplifies the collision detection process by providing a common interface for interacting with different types of game elements.

**Implementation**

The following figures show how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/Composite.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 11. Composite Pattern Diagram</i></b>
</p>
<br/>


These classes can be found in the following files:

Model classes:
- [ElementModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/ElementModel.java)
- [BallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/BallModel.java)
- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleModel.java)
- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PowerBoxModel.java)


**Consequences**

The use of the Composite Pattern in the current design allows the following benefits:

- Unified Collision Detection: The Composite Pattern provides a unified structure for collision detection, treating individual elements and compositions uniformly. This simplifies the overall collision handling process.

- Scalability: As new game elements are introduced, extending the system is straightforward. Concrete components encapsulate their collision detection logic, promoting a scalable and modular design.

- Flexibility: The pattern allows for handling complex collisions involving multiple elements, contributing to the adaptability and extensibility of the collision detection system.

------

#### Power-Up Strategy Design Pattern Implementation Design

**Problem in Context**

In the Pong Game project, the implementation of various power-up effects for the power boxes introduced a challenge. Initially, the code for power-up effects was tightly coupled with the power box class, making it difficult to add new power-ups or modify existing ones without modifying the power box code.


**The Pattern**

The **Strategy** design pattern was selected to address the challenges associated with the power-up effects in the Pong Game. Each Strategy Class implements the PowerStrategy interface and defines a type of power-up, encapsulating each algorithm, and making them interchangeable. This allows the client, PowerBoxModel, to choose the appropriate algorithm at runtime.

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/PowerStrategy.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 12. PowerStrategy classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PowerBoxModel.java)
- [PowerStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PowerStrategy.java)
- [ReflectionPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/ReflectionPower.java)
- [SpeedPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/SpeedPower.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Flexibility: The Strategy pattern provides flexibility by encapsulating each power-up effect in a separate strategy class. This facilitates the addition of new power-ups without modifying existing code.
- Scalability: As new power-ups are introduced, they can be implemented as additional strategy classes, contributing to a more scalable and modular design.
- Code Reusability: Strategies can be reused in other parts of the codebase, promoting a more modular and maintainable system.

------

#### Keyboard Input Handling with Observer Pattern

**Problem in Context**

In the Pong game, handling keyboard input is crucial for controlling both the menu and the paddles.
Therefore, there was the need to design a responsive and modular system that allows different components (Menu and Paddles) to independently respond to keyboard input events without tight coupling.

**The Pattern**

The **Observer** design pattern was chosen to address the challenge of efficiently notifying multiple game components about keyboard input events.
The Observer pattern defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

**Implementation**

- **Subject-Observer Relationship**: The LanternaGUI class, implementing the GUI interface, acts as the subject that notifies its observers (KeyObserver instances) about keyboard input events.
- **Observer Interface**: The KeyObserver interface defines the keyPressed method, which is implemented by concrete observers (MenuController and PaddleController). This method allows each observer to independently respond to keyboard input based on its specific responsibilities.
- **Dynamic Notification**: When there is a keyboard input event, the LanternaGUI notifies its observers by calling their keyPressed methods. Each observer then interprets the input and performs the necessary actions, such as controlling the menu or moving paddles.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/Observer.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 13. Observer Pattern classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [GUI](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/GUI/GUI.java)
- [LanternaGUI](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/GUI/LanternaGUI.java)
- [KeyObserver](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/KeyObserver.java)
- [MenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/MenuController.java)
- [PaddleController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/elements/PaddleController.java)

**Consequences**

The use of the Observer Pattern in the current design allows the following benefits:

- Decoupling: The Observer pattern decouples the subject (keyboard input) from its observers (KeyObservers). This allows for a more modular and maintainable design, where changes in one part of the system do not necessitate changes in others.

- Scalability: New game components can easily be added as observers without modifying existing code, contributing to a scalable and extensible architecture.

- Reusability: The KeyObserver interface allows for the reuse of observer logic across different game components.

------
#### PaddleModel Strategy Design Pattern Implementation Design

**Problem in Context**

As the Pong game evolved, the need arose to enhance the design to support multiple paddles with distinct control strategies.
The goal was to allow for the addition of more paddles in the future without significant modifications to the existing codebase.
Not only that, but there was also the necessity of creating a uniform interface for all paddles to facilitate GUI updates through the Observer pattern.

**The Pattern**

The **Strategy Pattern** was employed to address the dynamic behavior of paddles.
Each strategy encapsulates the control logic, allowing paddles to behave differently based on their assigned strategy.

**Implementation**

- **PaddleModel Enhancement**: The PaddleModel class was extended to include a PaddleStrategy interface, with concrete implementations such as PaddleStrategyOne (PaddleModel only moves according to keyboard keys 'w' and 's') and PaddleStrategyTwo (PaddleModel only moves according to keyboard arrow keys up and down).
- **GUI Observer Pattern**: The uniform interface provided by the PaddleStrategy allows GUI components to observe paddles uniformly. This design decision enhances maintainability and extensibility by promoting a consistent interface for observing and updating paddle behavior.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/PaddleStrategy.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 14. PaddleStrategy classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleModel.java)
- [PaddleStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleStrategy.java)
- [PaddleOneStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleOneStrategy.java)
- [PaddleTwoStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/elements/PaddleTwoStrategy.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Scalability: The Strategy Pattern facilitates the addition of more paddles with diverse control strategies, making the game more dynamic and adaptable to future enhancements.
- Maintainability: The design promotes a modular structure, making it easier to maintain and extend the codebase. New paddle control strategies can be introduced without altering existing code.
- Consistent GUI Integration: The Observer pattern leverages the uniform PaddleStrategy interface to seamlessly integrate paddles into the GUI, enhancing consistency and reducing the complexity of GUI updates.

------

#### Dynamic Element Creation with Factory Method Pattern and Abstract Factory

**Problem in Context**

In the Pong game, there is a need to create various game elements such as paddles, balls, and power boxes at different timings. Each of these elements requires specific instantiation logic, and the game may evolve to introduce new types of elements with different creation processes.
Therefore, there was the need for flexibility, extensibility, and easy substitution of different types of elements.

**The Pattern**

The **Factory Method** design pattern The Factory Method Pattern is a creational design that provides a way of creating instances of a class while also allowing subclasses to alter the type of objects that will be created. It involves defining an abstract class for creating an object but leaves the choice of its type to the subclasses.

**Implementation**

- **Abstract Factory**: The CourtFactory abstract class defines a set of factory methods, each responsible for creating a specific type of game element (createPaddle, createBall, createPowerBox, etc.).
- **Concrete Factories**: The DefaultCourtFactory and RandomCourtFactory classes extend CourtFactory and provide concrete implementations for the creation of elements. The RandomCourtFactory introduces a new PowerBoxCreator for random power box generation.
- **Element Creators**: Element creators (PaddleCreator, BallCreator, PowerBoxCreator) encapsulate the logic for creating instances of respective models. These creators are responsible for adding the created models to a list, enabling the dynamic addition of elements.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
<img src="image/UML/Creator.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 15. Creator classes UML Diagram</i></b>
</p>
<br/>
The classes related to Abstract Factory can be found in the following files:

- [CourtFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/CourtFactory.java)
- [DefaultCourtFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/DefaultCourtFactory.java)
- [RandomCourtFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/RandomCourtFactory.java)

The classes related to Factory Method can be found in the following files:
- [ElementCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/ElementCreator.java)
- [PaddleCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/PaddleCreator.java)
- [PowerBoxCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/PowerBoxCreator.java)
- [PowerStrategyCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/PowerStrategyCreator.java)

**Consequences**

The use of the Factory Method Pattern in the current design allows the following benefits:

- Flexibility and Extensibility: The Factory Method pattern allows for easy extension of the game elements without modifying existing code. New factories can be added to create new types of elements.

- Separation of Concerns: The creation logic for each type of game element is encapsulated within its respective factory, promoting a clean separation of concerns.

>**Note**: At the moment, we are considering a change regarding the Abstract Factory classes: a CourtFactory, could possibly also create a CourtModel. The only problem is that, currently, RandomCourtFactory isn't a usual Factory Class, as it only adds PowerBoxes randomly throughout the game. In fact, it doesn't create the initial state of it.
Not only that, but we are also studying the possibility of implementing Creator classes for View and Controller classes, in order to allow a separation of concerns, scalability and extensibility. It hasn't yet been implemented due to concerns regarding its complexity, which is a big liability, and a tight deadline.


------

### TESTING

- Screenshot of implemented Tests.<br>
<p align="center" justify="center">
  <img src="image/Testing/Tests.png"/>
</p>
<p align="center">
  <b><i>Image 15. Tests implemented</i></b>
</p>
<br/>

- Screenshot of Tests coverage.
<p align="center" justify="center">
  <img src="image/Testing/TestCoverage.png"/>
</p>
<p align="center">
  <b><i>Image 16. Tests coverage</i></b>
</p>
<br/>
