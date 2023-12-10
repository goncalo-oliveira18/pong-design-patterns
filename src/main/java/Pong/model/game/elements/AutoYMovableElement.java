package Pong.model.game.elements;

import java.util.Random;

public abstract class AutoYMovableElement extends ElementModel{
    int speed = 1;
    int y_direction;
    public AutoYMovableElement(int x, int y, int width, int height){
        super(x, y, width, height);
        Random random = new Random();
        y_direction = random.nextBoolean() ? 1 : -1;
    }

    public void setSpeed(int speed){this.speed = speed;}
    public int getSpeed(){return speed;}
    public void setYDirection(int y_direction){
        this.y_direction = y_direction;
    }
    public int getYDirection(){return y_direction;}

    public abstract Position move();

}
