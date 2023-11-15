package Pong.elements;

import Pong.Position;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Random;

public class Ball extends Element{
    int speed = 3;
    int x_direction;
    int y_direction;

    public Ball(int x, int y, int diameter) {
        super(x, y, diameter, diameter);
        Random random = new Random();
        x_direction = random.nextBoolean() ? 1 : -1;
        y_direction = random.nextBoolean() ? 1 : -1;
    }

    public void setSpeed(int speed){this.speed = speed;}
    public int getSpeed(){return speed;}
    public void setXDirection(int x_direction){
        this.x_direction = x_direction;
    }
    public void setYDirection(int y_direction){
        this.y_direction = y_direction;
    }
    public int getXDirection(){return x_direction;}
    public int getYDirection(){return y_direction;}

    public Position move(){
        return new Position(position.getX() + x_direction * speed, position.getY() + y_direction * speed);
    }
    @Override
    public void draw(TextGraphics graphics) {
    }

}
