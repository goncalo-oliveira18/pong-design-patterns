package Pong.elements;

import Pong.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Paddle extends Element{
    int speed=3;

    public Paddle(int x, int y, int paddleWidth,int paddleHeight){
        super(x, y, paddleWidth,paddleHeight );

    }
    public Position moveUp(){
        return new Position(position.getX(),position.getY()-speed);
    }
    public Position moveDown(){
        return new  Position(position.getX(),position.getY()+speed);
    }


    @Override
    public void draw(TextGraphics graphics) {

    }
}
