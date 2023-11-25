package Pong.model.elements;

import Pong.model.Position;

public interface PaddleStrategy {
    static int speed = 3;
    Position moveUpOne(Position position); //For Key W
    Position moveDownOne(Position position); // For Key S
    Position moveUpTwo(Position position); // For Key Arrow Up
    Position moveDownTwo(Position position); //For Key Arrow Down
}
