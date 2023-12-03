package Pong.model.elements;

import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public class PaddleModel extends ElementModel {
    private PaddleStrategy paddleStrategy;
    private boolean inversion;


    public PaddleModel(int x, int y, int paddleWidth, int paddleHeight, PaddleStrategy paddleStrategy){
        super(x, y, paddleWidth,paddleHeight);
        this.paddleStrategy = paddleStrategy;
        inversion = false;
    }
    public boolean getInversion(){return inversion;}
    public void invert(){
        inversion = !inversion;
    }
    public Position moveUpOne(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!inversion)paddleStrategy.moveUpOne(aux_position);
        else paddleStrategy.moveDownOne(aux_position);
        return aux_position;
    }
    public Position moveUpTwo(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!inversion)paddleStrategy.moveUpTwo(aux_position);
        else paddleStrategy.moveDownTwo(aux_position);
        return aux_position;
    }
    public Position moveDownOne(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!inversion)paddleStrategy.moveDownOne(aux_position);
        else paddleStrategy.moveUpOne(aux_position);
        return aux_position;
    }
    public Position moveDownTwo(){
        Position aux_position = new Position(position.getX(), position.getY());
        if(!inversion)paddleStrategy.moveDownTwo(aux_position);
        else paddleStrategy.moveUpTwo(aux_position);
        return aux_position;
    }

    public TextColor getColor(){
        return paddleStrategy.getColor();
    }


}
