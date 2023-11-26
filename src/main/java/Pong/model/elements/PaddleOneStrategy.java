package Pong.model.elements;

import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public class PaddleOneStrategy implements PaddleStrategy {
    public PaddleOneStrategy(){
    }

    @Override
    public TextColor getColor() {
        return TextColor.ANSI.BLUE;
    }

    @Override
    public Position moveUpOne(Position position) {
        position.setY(position.getY() - speed);
        return position;
    }

    @Override
    public Position moveDownOne(Position position) {
        position.setY(position.getY() + speed);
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