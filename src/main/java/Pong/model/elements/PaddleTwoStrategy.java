package Pong.model.elements;

import Pong.model.Position;

public class PaddleTwoStrategy implements PaddleStrategy {
    public PaddleTwoStrategy(){}
    @Override
    public void moveUpOne(Position position) {
        //Do nothing
    }

    @Override
    public void moveDownOne(Position position) {
        //Do nothing
    }

    @Override
    public void moveUpTwo(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()-speed);
    }

    @Override
    public void moveDownTwo(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()+speed);
    }
}