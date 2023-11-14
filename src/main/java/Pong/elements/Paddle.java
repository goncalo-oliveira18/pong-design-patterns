package Pong.elements;

import Pong.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Paddle extends Element{

    public Paddle(Position position, int paddleWidth,int paddleHeight){
        super(position.getX(), position.getY(), paddleWidth,paddleHeight );

    }



    @Override
    public void draw(TextGraphics graphics) {

    }
}
