## LDTS_0602 - Pong Game

# Table of Contents
- [**LDTS_0602 : Pong Game**](#ldts0602---pong-game)
- [Table of Contents](#table-of-contents)
- [Introduction](#introduction)
- [Authors](#authors)
- [How to Play](#how-to-play)
- [Implemented Features](#implemented-features)
- [Design](#design)
    - [State Pattern Design](#state-pattern-design)
    - [MVC Pattern Implementation Design](#mvc-pattern-implementation-design)
    - [Composite Design Pattern](#composite-design-pattern)
    - [Power-Up Strategy Design Pattern](#power-up-strategy-design-pattern)
    - [Keyboard Input Handling with Observer Design Pattern](#keyboard-input-handling-with-observer-design-pattern)
    - [PaddleModel Strategy Design Pattern](#paddlemodel-strategy-design-pattern)
    - [Dynamic Element Creation with Factory Method Pattern and Abstract Factory](#dynamic-element-creation-with-factory-method-pattern-and-abstract-factory)
    - [Command Design Pattern for Menus](#command-design-pattern-for-menus)
    - [Command Design Pattern for In_Game Actions](#command-design-pattern-for-in-game-actions)
- [Code Smells](#code-smells)
  - [Duplicate PowerBoxModel Classes](#duplicate-powerboxmodel-classes)
  - [Repeated Code in Command-Controlled Classes](#repeated-code-in-command-controlled-classes)
  - [Unnecessary Generic Template in ElementController Classes](#unnecessary-generic-template-in-elementcontroller-classes)
- [Testing](#testing)


### INTRODUCTION

In this exciting multiplayer game, the goal is to defeat your opponent by collecting the most points. The game mainly features two paddles, one on each side, and a ball bouncing between those paddles.
Along the game, different Power Boxes spawn randomly within the court, influencing the ball or the paddles. Each player gets a point once the opponent misses the ball. There's also a spike moving up and down in the middle of the court with the ability to destroy the ball when both collide.

### AUTHORS
This project was developed by [Pedro Gonçalo Oliveira] (up202208345@fe.up.pt) and [Tomás Vinhas] (up202208437@fe.up.pt) for LDTS 2023⁄24.

### HOW TO PLAY
- `Q`: Close Game Window

###### INSIDE THE MENU
- **KeyBoard Arrows**:
    - `ARROW UP` to return to the previous option
    - `ARROW DOWN` to go to the next option
    - `ENTER` to select the current option
###### INSIDE THE GAME
    
- `ENTER` to return to the menu


- **KeyBoard Arrows for Right Player**:
    - `ARROW UP` to move the paddle up
    - `ARROW DOWN` to move the paddle down


- **KeyBoard Keys for Left Player**:
    - `W` to move the paddle up
    - `S` to move the paddle down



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

<br>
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
  <b><i>Image 5. State UML diagram</i></b>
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
  <b><i>Image 6. MVC Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/Model.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 7. Model classes UML Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/Controller.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 8. Controller classes UML Diagram</i></b>
</p>
<br/>

<p align="center" justify="center">
  <img src="image/UML/View.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 9. View classes UML Diagram</i></b>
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
- [Model](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/Model.java)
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
- [AutoYMovableModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/AutoYMovableModel.java)
- [BallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/BallModel.java)
- [SpikeModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/SpikeModel.java)
- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxModel.java)
- [PowerBoxBallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxBallModel.java)
- [PowerBoxPaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxPaddleModel.java)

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

The Pong game involves multiple game elements such as balls, paddles, power boxes, and spikes. Each of these elements shares common characteristics like position, width, and height, being able to collide with each other. However, each element type also has its own specific behavior.

**The Pattern**

The **Composite Pattern** is employed to create a unified structure for game elements by introducing an abstract class, ElementModel, and its concrete inheritors (BallModel, PaddleModel, PowerBoxBallModel, PowerBoxPaddleModel, SpikeModel).
This pattern allows treating individual objects and compositions of objects uniformly, each with its own position, width and height, which in turn helps to simplify the collision detection process.

**Implementation**

The following figures show how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/Composite.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 10. Composite Pattern Diagram</i></b>
</p>
<br/>


These classes can be found in the following files:

Model classes:
- [ElementModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/ElementModel.java)
- [BallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/BallModel.java)
- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleModel.java)
- [SpikeModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/SpikeModel.java)
- [PowerBoxBallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxBallModel.java)
- [PowerBoxPaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxPaddleModel.java)


**Consequences**

The use of the Composite Pattern in the current design allows the following benefits:

- Uniform Interface: All concrete element classes share a common interface, allowing them to be treated uniformly.
- Code Reusability: Common functionality, such as collision detection, is implemented in the base class, promoting code reusability.
- Flexibility: New element types can be easily added by extending the ElementModel base class.
------

#### Power-Up Strategy Design Pattern

**Problem in Context**

In the Pong Game project, the implementation of various power-up effects for the power boxes introduced a challenge. Initially, the code for power-up effects was tightly coupled with the power box class, making it difficult to add new power-ups or modify existing ones without modifying the power box code.


**The Pattern**

The **Strategy** design pattern was selected to address the challenges associated with the power-up effects in the Pong Game. Each Strategy Class implements the PowerStrategy interface and defines a type of power-up, encapsulating each algorithm, and making them interchangeable. This allows the client, PowerBoxModel, to choose the appropriate algorithm at runtime. There exist two types of PowerStrategy: PowerStrategies that affect the ball (used by the PowerBoxBallModel) and PowerStrategies that affect a paddle (used by PowerBoxPaddleModel).

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/PowerStrategy.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 11. PowerStrategy classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [PowerBoxModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxModel.java)
- [PowerBoxBallModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxBallModel.java)
- [PowerBoxPaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerBoxPaddleModel.java)
- [PowerStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/PowerStrategy.java)
- [ReflectionPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/ReflectionPower.java)
- [SpeedPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/SpeedPower.java)
- [TeleportPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/TeleportPower.java)
- [EnlargePower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/EnlargePower.java)
- [InvertPower](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/power/InvertPower.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Flexibility: The Strategy pattern provides flexibility by encapsulating each power-up effect in a separate strategy class. This facilitates the addition of new power-ups without modifying existing code.
- Scalability: As new power-ups are introduced, they can be implemented as additional strategy classes, contributing to a more scalable and modular design.
- Code Reusability: Strategies can be reused in other parts of the codebase, promoting a more modular and maintainable system.

------

#### Keyboard Input Handling with Observer Design Pattern

**Problem in Context**

In the Pong game, handling keyboard input is crucial for controlling both the menu and the paddles.
Therefore, there was the need to design a responsive and modular system that allows different components (Menu and Paddles) to independently respond to keyboard input events without tight coupling.

**The Pattern**

The **Observer** design pattern was chosen to address the challenge of efficiently notifying multiple game components about keyboard input events.
The Observer pattern defines a one-to-many dependency between objects so that when one object changes state, all its dependents are notified and updated automatically.

**Implementation**

- **Subject-Observer Relationship**: The LanternaGUI class, implementing the GUI interface, acts as the subject that notifies its observers (KeyObserver instances) about keyboard input events.
- **Observer Interface**: The KeyObserver interface defines the keyPressed method, which is implemented by concrete observers. This method allows each observer to independently respond to keyboard input based on its specific responsibilities.
- **Dynamic Notification**: When there is a keyboard input event, the LanternaGUI notifies its observers by calling their keyPressed methods. Each observer then interprets the input and performs the necessary actions, such as controlling the menu or moving paddles.
- **Liskov Substitution Principle accordance**: Some observers don't depend on keyboard keys such as 'w' or 's'. Therefore, KeyObserver interface only declares functions regarding arrow keys input. Actually, the KeyObserverChar extends KeyObserver, declaring also functions regarding those keyboard keys inputs.
The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/Observer.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 12. Observer Pattern classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [GUI](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/GUI/GUI.java)
- [LanternaGUI](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/GUI/LanternaGUI.java)
- [KeyObserver](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/KeyObserver.java)
- [KeyObserverChar](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/KeyObserverChar.java)
- [MenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/MenuController.java)
- [MainMenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/MainMenuController.java)
- [InstructionController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/InstructionController.java)
- [GameLengthMenuController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/GameLengthMenuController.java)
- [WinnerController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/menu/WinnerController.java)
- [PaddleController](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/PaddleController.java)


**Consequences**

The use of the Observer Pattern in the current design allows the following benefits:

- Decoupling: The Observer pattern decouples the subject (keyboard input) from its observers (KeyObservers). This allows for a more modular and maintainable design, where changes in one part of the system do not necessitate changes in others.

- Scalability: New game components can easily be added as observers without modifying existing code, contributing to a scalable and extensible architecture.

- Reusability: The KeyObserver interface allows for the reuse of observer logic across different game components.

------
#### PaddleModel Strategy Design Pattern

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
  <b><i>Image 13. PaddleStrategy classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [PaddleModel](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleModel.java)
- [PaddleStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleStrategy.java)
- [PaddleOneStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleOneStrategy.java)
- [PaddleTwoStrategy](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/game/elements/PaddleTwoStrategy.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Scalability: The Strategy Pattern facilitates the addition of more paddles with diverse control strategies, making the game more dynamic and adaptable to future enhancements.
- Maintainability: The design promotes a modular structure, making it easier to maintain and extend the codebase. New paddle control strategies can be introduced without altering existing code.
- Consistent GUI Integration: The Observer pattern leverages the uniform PaddleStrategy interface to seamlessly integrate paddles into the GUI, enhancing consistency and reducing the complexity of GUI updates.

------

#### Dynamic Element Creation with Factory Method Pattern and Abstract Factory

**Problem in Context**

In the Pong game, there is a need to create various game elements such as paddles, balls, spikes, and power boxes at different timings. Each of these elements requires specific instantiation logic, and the game may evolve to introduce new types of elements with different creation processes.
Therefore, there was the need for flexibility, extensibility, and easy substitution of different types of elements.

**The Pattern**

The **Factory Method** design pattern The Factory Method Pattern is a creational design that provides a way of creating instances of a class while also allowing subclasses to alter the type of objects that will be created. It involves defining an abstract class for creating an object but leaves the choice of its type to the subclasses.

**Implementation**

- **Abstract Factory**: The Factory and RandomFactory abstract classes define a set of factory methods, responsible for creating specific types of game elements. 
- **Concrete Factories**: The PlayFactory and CourtFactory, which extend CourtFactory, and CourtRandomFactory, which extends RandomFactory, provide concrete implementations for the creation of elements. The PlayFactory is responsible for creating a PlayModel and a ScoreBoardModel, while the CourtFactory is responsible for creating the CourtModel and its initial elements. The RandomCourtFactory introduces a new PowerBoxCreator for random power box generation.
- **Element Creators**: Element creators (PaddleCreator, BallCreator, SpikeCreator, PowerBoxCreator) encapsulate the logic for creating instances of respective models. These creators are responsible for adding the created models to a list, enabling the dynamic addition of elements.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
<img src="image/UML/Creator.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 14. Creator classes UML Diagram</i></b>
</p>
<br/>
The classes related to Abstract Factory can be found in the following files:

- [Factory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/Factory.java)
- [PlayFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/PlayFactory.java)
- [CourtFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/CourtFactory.java)
- [RandomFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/RandomFactory.java)
- [CourtRandomFactory](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/factory/CourtRandomFactory.java)

The classes related to Factory Method can be found in the following files:
- [ElementCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/ElementCreator.java)
- [PaddleCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/PaddleCreator.java)
- [BallCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/BallCreator.java)
- [SpikeCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/SpikeCreator.java)
- [PowerBoxBallCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/power/PowerBoxBallCreator.java)
- [PowerBoxPaddleCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/power/PowerBoxPaddleCreator.java)
- [PowerStrategyCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/power/PowerStrategyCreator.java)
- [PowerStrategyBallCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/power/PowerStrategyBallCreator.java)
- [PowerStrategyPaddleCreator](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/creator/elements/power/PowerStrategyPaddleCreator.java)

**Consequences**

The use of the Factory Method Pattern in the current design allows the following benefits:

- Flexibility and Extensibility: The Factory Method pattern allows for easy extension of the game elements without modifying existing code. New factories can be added to create new types of elements.

- Separation of Concerns: The creation logic for each type of game element is encapsulated within its respective factory, promoting a clean separation of concerns.

------
#### Command Design Pattern for Menus

**Problem in Context**

In the Pong game, there are several menus such as MainMenuModel, InstructionModel, GameLengthMenuModel, and WinnerModel. Each menu offers different options like start, exit, play again, etc. Initially, the implementation used direct calls to perform actions associated with menu choices. This approach led to a lack of flexibility, making it challenging to introduce new menu options or modify existing ones without modifying the existing code extensively.

**The Pattern**

The **Command Design Pattern** was chosen to address the issues related to the inflexibility of the initial menu implementation. The Command Pattern encapsulates a request as an object, thereby allowing parameterization of clients with different requests, queuing of requests, and logging of the requests.

**Implementation**

- **Command class**: The Command abstract class has an execute method, representing a generic command.
- **MenuCommand class**: The MenuCommand abstract class extends Command, adding a getText method, in order to allow the command to be seen when displayed.
- **Concrete MenuCommand classes**: Each MenuCommand class represents a specific menu option, encapsulating its functionality.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/MenuCommand.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 15. MenuCommand classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [Command](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/Command.java)
- [MenuCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/MenuCommand.java)
- [StartCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/StartCommand.java)
- [InstructionsCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/InstructionsCommand.java)
- [ExitCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/ExitCommand.java)
- [ShortGameCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/ShortGameCommand.java)
- [MediumGameCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/MediumGameCommand.java)
- [LongGameCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/LongGameCommand.java)
- [WinnerCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/WinnerCommand.java)
- [PlayAgainCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/PlayAgainCommand.java)
- [ReturnMenuCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/ReturnMenuCommand.java)
- [NullCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/menu/NullCommand.java)



**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Flexibility: The Command Pattern allows for the decoupling of senders (menu items) and receivers (menu actions), providing flexibility to add or modify menu options without altering existing code extensively.
- Simplified Extension: The pattern makes it easier to introduce new menu items by extending the ConcreteMenuItem and ConcreteMenuCommand classes.

However, its implementation also came with a liability:
- Increased Number of Classes: The pattern introduces additional classes, potentially leading to a larger codebase.

------

#### Command Design Pattern for In-Game Actions

**Problem in Context**

In the Pong game, managing in-game actions and collisions required a flexible and extensible solution. The initial approach directly handled collisions within the BallController class, leading to a lack of flexibility and making it challenging to introduce new game actions or modify existing ones.

**The Pattern**

The **Command Design Pattern** was chosen to address the inflexibility and enhance the modularity of in-game actions. The Command Pattern encapsulates requests as objects, allowing the decoupling of senders (collision events) and receivers (game actions), facilitating the addition of new actions without altering existing code.

**Implementation**

- **Command class**: The Command abstract class has an execute method, representing a generic command.
- **CollisionHandler**: Class responsible for handling collisions and producing a list of commands.
- **CmdControlledInterface**: Interface implemented by controllers that can receive and execute commands, defining operations to execute and add commands. two abstract classes implement it: CmdControlledElement, for element controllers that rely on commands, and CmdControlled, for non element controllers.
- **Concrete Command classes**: Each command is responsible for in-game actions.

The following figure shows how the pattern’s roles were mapped to the application classes.

<p align="center" justify="center">
  <img src="image/UML/InGameActionsCommand.drawio.png"/>
</p>
<p align="center">
  <b><i>Image 16. In Game Actions Command classes UML Diagram</i></b>
</p>
<br/>

These classes can be found in the following files:

- [Command](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/Command.java)
- [CreatePowerBoxCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/CreatePowerBoxCommand.java)
- [InvertBallDirCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/InvertBallDirCommand.java)
- [LeftScoreCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/LeftScoreCommand.java)
- [RightScoreCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/RightScoreCommand.java)
- [PowerBoxBallHitCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/PowerBoxBallHitCommand.java)
- [PowerBoxPaddleHitCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/PowerBoxBallPaddleCommand.java)
- [RestartCourtCommand](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/model/command/game/RestartCourtCommand.java)


- [CmdControlledInterface](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/CmdControlledInterface.java)
- [CmdControlled](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/CmdControlled.java)
- [CmdControlledElement](https://github.com/FEUP-LDTS-2023/project-l06gr02/blob/master/src/main/java/Pong/controller/game/elements/CmdControlledElement.java)

**Consequences**

The use of the Strategy Pattern in the current design allows the following benefits:

- Flexibility: The Command Pattern decouples collision detection and in-game actions, providing flexibility to add or modify actions without altering existing code.
- Modularity: The pattern encapsulates individual actions in separate command classes, improving modularity and code organization.

However, its implementation also came with a liability:
- Complexity: The introduction of commands may add some complexity to the codebase.


------

## Code Smells

We have fixed all the errors reported by error-prone. However, some code smells were identified.

### Duplicate PowerBoxModel Classes

**Problem Description**

In the Pong game implementation, there exists a code smell related to the need for two distinct classes: PowerBoxPaddleModel and PowerBoxBallModel. This arises due to the specific nature of applying power to either a paddle or a ball. In fact, as each PowerBox has a PowerStrategy, knowing if a PowerBox should receive a Paddle or a Ball would defeat the purpose of the Strategy Design, hence the inability to merge the two. While the current design achieves its purpose, having separate classes for each type of PowerBox introduces duplication and may seem inelegant.

**Possible Issues**

- Duplication: Maintaining two nearly identical classes can lead to code duplication, making the codebase harder to manage.
- Maintenance Challenges: Any changes or additions to the PowerBox logic may require modifications in both PowerBoxPaddleModel and PowerBoxBallModel, leading to potential errors.

**Possible Solution Approach: Command Pattern** 
In the context of the PowerBox dilemma, the Command Pattern could be employed to encapsulate the application of power, making it more flexible and extensible.

**Steps for Implementation**

- Command Interface: Create a PowerCommand interface with an execute method that accepts the element to apply power to.
- Concrete Commands: Implement concrete commands such as PowerToPaddleCommand and PowerToBallCommand that implement the PowerCommand interface.
- PowerBoxModel Refactoring: Refactor PowerBoxModel to accept a PowerCommand and execute it when needed.

**Consequences**

By applying the Command Pattern, the code smell associated with having distinct classes for PowerBoxPaddleModel and PowerBoxBallModel can be mitigated. This approach provides a cleaner and more extensible solution, reducing duplication and promoting better code maintainability.

### Repeated Code in Command-Controlled Classes

**Problem Description**

In the Pong game implementation, there is a code smell related to the repetition of code in classes that receive in-game action commands (PlayController, ScoreboardController, BallController, and PowerBoxController). To address the need for a common interface (CmdControlledInterface), two abstract classes (CmdControlled and CmdControlledElement) were introduced. However, the code repetition remains a concern, and the current solution introduces unnecessary complexity.

**Possible Issues**

- Code Duplication: Repeating code in multiple classes increases the likelihood of errors and makes maintenance more challenging.
-  Complex Hierarchy: The introduction of two abstract classes for sharing code may result in a more complex class hierarchy.

**Possible Solution Approach: Composition over Inheritance**
The composition over inheritance principle suggests that classes should achieve code reuse by composing behavior using interfaces or helper classes instead of relying on a complex hierarchy. This approach often leads to more flexible and maintainable code.

**Steps for Implementation**

- Extract Common Functionality: Identify the common functionality in the classes (PlayController, ScoreboardController, BallController, and PowerBoxController).
- Create Helper Class or Interface: Create a separate helper class or interface to encapsulate the common functionality.
- Use Composition: Have each class use an instance of the helper class or implement the interface to leverage the shared behavior.

**Consequences**

By applying the composition over inheritance principle, the code smell related to code repetition in classes that implement the CmdControlledInterface would be effectively addressed. This solution would simplify the class hierarchy, promoting cleaner code, and adhering to SOLID principles.

### Unnecessary Generic Template in ElementController Classes

**Problem Description**

In the Pong game implementation, there is a code smell related to the unnecessary use of a generic template T in the ElementController classes (BallController, PowerBoxController, PaddleController, and SpikeController). These controllers are designed to control lists of element models within a CourtModel. However, due to the generic template requirement, they receive a CourtModel in their constructors, which adds unnecessary complexity.

**Possible Issues**

- Unnecessary Complexity: Requiring a generic template T (which extends Model) in ElementController classes, along with receiving a CourtModel, introduces unnecessary complexity.
- Misalignment with Responsibility: The controllers' primary responsibility is to control lists of element models, and the use of a generic template might not align with this core functionality.

**Possible Solution Approach: Simplify Controller Constructors**

- Remove Generic Template: Since the controllers are designed to handle lists of specific element models, there is no need for a generic template T.
- Directly Receive Lists: Instead of receiving a CourtModel, the controllers should directly receive lists of the respective element models.

**Consequences**

By simplifying the constructors of ElementController classes and removing the unnecessary generic template, the code becomes more straightforward and aligns better with the controllers' primary responsibilities. This solution adheres to the principle of keeping classes focused on their core functionality and reduces unnecessary complexity.

### TESTING

###### Link to Test Summary report [here](../htmlReports/tests/test/index.html)
- Screenshot of implemented Tests.<br>
<p align="center" justify="center">
  <img src="image/Testing/TestSummary.png"/>
</p>
<p align="center">
  <b><i>Image 17. Tests implemented</i></b>
</p>
<br/>

###### Link to Test Coverage report [here](../htmlReports/coverage/index.html)

- Screenshot of Tests coverage.
<p align="center" justify="center">
  <img src="image/Testing/TestCoverage.png"/>
</p>
<p align="center">
  <b><i>Image 18. Tests coverage</i></b>
</p>
<br/>

###### Link to Mutation Testing report [here](../htmlReports/pitest/index.html)

- Screenshot of mutation testing report.
<p align="center" justify="center">
  <img src="image/Testing/Pitest.png"/>
</p>
<p align="center">
  <b><i>Image 19. Mutation Testing</i></b>
</p>
<br/>

