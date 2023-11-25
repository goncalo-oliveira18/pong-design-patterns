package Pong.model.elements;

import Pong.model.Position;

public class PaddleModel extends ElementModel {
    private PaddleStrategy paddleStrategy;
    private int speed=3;


    public PaddleModel(int x, int y, int paddleWidth, int paddleHeight, PaddleStrategy paddleStrategy){
        super(x, y, paddleWidth,paddleHeight);
        this.paddleStrategy = paddleStrategy;
    }

    public Position moveUpOne(){
        Position aux_position = position;
        paddleStrategy.moveUpOne(aux_position);
        return aux_position;
    }
    public Position moveUpTwo(){
        Position aux_position = position;
        paddleStrategy.moveUpTwo(aux_position);
        return aux_position;
    }
    public Position moveDownOne(){
        Position aux_position = position;
        paddleStrategy.moveDownOne(aux_position);
        return aux_position;
    }
    public Position moveDownTwo(){
        Position aux_position = position;
        paddleStrategy.moveDownTwo(aux_position);
        return aux_position;
    }




}
