package Pong.model.elements;

import Pong.model.Position;

public class PaddleOneStrategy implements PaddleStrategy {
    public PaddleOneStrategy(){}
    @Override
    public void moveUpOne(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()-speed);
    }

    @Override
    public void moveDownOne(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()+speed);
    }

    @Override
    public void moveUpTwo(Position position) {
        //Do nothing
    }

    @Override
    public void moveDownTwo(Position position) {
        //Do nothing
    }
}