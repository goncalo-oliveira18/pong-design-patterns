package Pong.model.elements;

import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public class PaddleModel extends ElementModel {
    private PaddleStrategy paddleStrategy;
    private boolean invert;


    public PaddleModel(int x, int y, int paddleWidth, int paddleHeight, PaddleStrategy paddleStrategy){
        super(x, y, paddleWidth,paddleHeight);
        this.paddleStrategy = paddleStrategy;
        invert = false;
    }

    public void setInvert(boolean bool){
        invert = bool;
        TextColor color = paddleStrategy.getColor();
        color = TextColor.ANSI.MAGENTA;
    }
    public Position moveUpOne(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!invert)paddleStrategy.moveUpOne(aux_position);
        else paddleStrategy.moveDownOne(aux_position);
        return aux_position;
    }
    public Position moveUpTwo(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!invert)paddleStrategy.moveUpTwo(aux_position);
        else paddleStrategy.moveDownTwo(aux_position);
        return aux_position;
    }
    public Position moveDownOne(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!invert)paddleStrategy.moveDownOne(aux_position);
        else paddleStrategy.moveUpOne(aux_position);
        return aux_position;
    }
    public Position moveDownTwo(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!invert)paddleStrategy.moveDownTwo(aux_position);
        else paddleStrategy.moveUpTwo(aux_position);
        return aux_position;
    }

    public TextColor getColor(){
        return paddleStrategy.getColor();
    }


}
