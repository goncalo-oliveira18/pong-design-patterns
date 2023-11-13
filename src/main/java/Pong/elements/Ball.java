package Pong.elements;

import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Random;

public class Ball extends Element{
    Random random;
    int speed = 3;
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

    public void move(){
        position.setX(position.getX() + x_direction * speed);
        position.setY(position.getY() + y_direction * speed);
    }
    @Override
    public void draw(TextGraphics graphics) {
    }

}
