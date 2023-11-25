package Pong.model.elements;

import Pong.model.Position;

public interface PaddleStrategy {
    static int speed = 3;
    void moveUpOne(Position position); //For Key W
    void moveDownOne(Position position); // For Key S
    void moveUpTwo(Position position); // For Key Arrow Up
    void moveDownTwo(Position position); //For Key Arrow Down
}
