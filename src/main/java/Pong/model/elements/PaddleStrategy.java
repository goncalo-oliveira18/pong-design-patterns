package Pong.model.elements;

import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public interface PaddleStrategy {
    public static int speed = 6;
    TextColor getColor();
    Position moveUpOne(Position position); //For Key W
    Position moveDownOne(Position position); // For Key S
    Position moveUpTwo(Position position); // For Key Arrow Up
    Position moveDownTwo(Position position); //For Key Arrow Down
}
