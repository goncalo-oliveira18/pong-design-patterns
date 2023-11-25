package Pong.model.elements;

import Pong.model.Position;

public class PaddleOneStrategy implements PaddleStrategy {
    public PaddleOneStrategy(){}
    @Override
    public Position moveUpOne(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()-speed);
        return position;
    }

    @Override
    public Position moveDownOne(Position position) {
        position.setX(position.getX());
        position.setY(position.getY()+speed);
        return position;
    }

    @Override
    public Position moveUpTwo(Position position) {
        //Do nothing
        return position;
    }

    @Override
    public Position moveDownTwo(Position position) {
        //Do nothing
        return position;
    }
}