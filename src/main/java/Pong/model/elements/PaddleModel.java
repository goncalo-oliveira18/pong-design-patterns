package Pong.model.elements;

import Pong.Position;
import Pong.model.Model;
import com.googlecode.lanterna.graphics.TextGraphics;

public class PaddleModel extends ElementModel {
    private Model model;
    int speed=3;

    public PaddleModel(int x, int y, int paddleWidth, int paddleHeight){
        super(x, y, paddleWidth,paddleHeight );

    }

    public Position moveUp(){
        return new Position(position.getX(),position.getY()-speed);
    }
    public Position moveDown(){
        return new  Position(position.getX(),position.getY()+speed);
    }




}
