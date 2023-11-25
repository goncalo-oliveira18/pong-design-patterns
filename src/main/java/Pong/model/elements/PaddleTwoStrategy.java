package Pong.model.elements;

import Pong.model.Position;

public class PaddleTwoStrategy implements PaddleStrategy {
    public PaddleTwoStrategy(){}
    @Override
    public Position moveUpOne(Position position) {
        //Do nothing
        return position;
    }

    @Override
    public Position moveDownOne(Position position) {
        //Do nothing
        return position;
    }

    @Override
    public Position moveUpTwo(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()-speed);
        return position;
    }

    @Override
    public Position moveDownTwo(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()+speed);
        return position;
    }
}