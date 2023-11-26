package Pong.model.elements;

import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public class PaddleTwoStrategy implements PaddleStrategy {
    public PaddleTwoStrategy(){
    }

    @Override
    public TextColor getColor() {
        return TextColor.ANSI.RED;
    }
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
        position.setY(position.getY() - speed);
        return position;
    }

    @Override
    public Position moveDownTwo(Position position) {
        position.setY(position.getY() + speed);
        return position;
    }
}