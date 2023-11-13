package Pong.elements;

import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Random;

public class Ball extends Element{
    Random random;
    int speed;
    int x_direction;
    int y_direction;

    public Ball(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    public void setXDirection(int x_direction){
        this.x_direction = x_direction;
    }

    public void setYDirection(int y_direction){
        this.y_direction = y_direction;
    }
    @Override
    public void draw(TextGraphics graphics) {
    }

}
